package swingfx.swing;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.awt.Dimension;
import swingfx.awt.Font;
import swingfx.swing.Icon;
import swingfx.swing.ImageIcon;
import swingfx.awt.Point;
import swingfx.awt.Rectangle;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.TableModelEvent;
import swingfx.swing.event.TableModelListener;
import swingfx.swing.table.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The JTable is used to display and edit regular two-dimensional tables of cells.
 */
public class JTable extends JComponent implements TableModelListener {

    public static final int AUTO_RESIZE_OFF = 0;
    public static final int AUTO_RESIZE_NEXT_COLUMN = 1;
    public static final int AUTO_RESIZE_SUBSEQUENT_COLUMNS = 2;
    public static final int AUTO_RESIZE_LAST_COLUMN = 3;
    public static final int AUTO_RESIZE_ALL_COLUMNS = 4;

    protected TableModel dataModel;
    protected TableColumnModel columnModel;
    protected ListSelectionModel selectionModel;
    protected JTableHeader tableHeader;
    protected int autoResizeMode = AUTO_RESIZE_SUBSEQUENT_COLUMNS;
    protected int rowHeight = 22;
    protected boolean showGrid = true;
    protected boolean showHorizontalLines = true;
    protected boolean showVerticalLines = true;
    protected Color gridColor = new Color(220, 220, 220);
    protected Color selectionBackground = new Color(0, 120, 215);
    protected Color selectionForeground = Color.WHITE;
    protected boolean rowSelectionAllowed = true;
    protected boolean columnSelectionAllowed = false;
    protected boolean fillsViewportHeight = false;
    protected RowSorter<? extends TableModel> rowSorter;

    protected TableCellRenderer defaultRenderer = new DefaultTableCellRenderer.UIResource();
    protected final Map<Class<?>, TableCellRenderer> defaultRenderersByColumnClass = new HashMap<>();

    private final ObservableList<ObservableList<Object>> fxTableData = FXCollections.observableArrayList();

    public JTable() {
        this(new DefaultTableModel());
    }

    public JTable(TableModel dm) {
        this(dm, null, null);
    }

    public JTable(TableModel dm, TableColumnModel cm) {
        this(dm, cm, null);
    }

    public JTable(int numRows, int numColumns) {
        this(new DefaultTableModel(numRows, numColumns));
    }

    public JTable(Object[][] rowData, Object[] columnNames) {
        this(new DefaultTableModel(rowData, columnNames));
    }

    public JTable(TableModel dm, TableColumnModel cm, ListSelectionModel sm) {
        super();
        createDefaultRenderers();
        this.selectionModel = (sm != null) ? sm : new DefaultListSelectionModel();
        this.columnModel = (cm != null) ? cm : new DefaultTableColumnModel();
        setTableHeader(new JTableHeader(this.columnModel));
        setModel(dm != null ? dm : new DefaultTableModel());
    }

    protected void createDefaultRenderers() {
        defaultRenderersByColumnClass.put(Object.class, new DefaultTableCellRenderer.UIResource());
        defaultRenderersByColumnClass.put(Number.class, new DefaultTableCellRenderer.NumberRenderer());
        defaultRenderersByColumnClass.put(Float.class, new DefaultTableCellRenderer.DoubleRenderer());
        defaultRenderersByColumnClass.put(Double.class, new DefaultTableCellRenderer.DoubleRenderer());
        defaultRenderersByColumnClass.put(Byte.class, new DefaultTableCellRenderer.NumberRenderer());
        defaultRenderersByColumnClass.put(Short.class, new DefaultTableCellRenderer.NumberRenderer());
        defaultRenderersByColumnClass.put(Integer.class, new DefaultTableCellRenderer.NumberRenderer());
        defaultRenderersByColumnClass.put(Long.class, new DefaultTableCellRenderer.NumberRenderer());
        defaultRenderersByColumnClass.put(java.math.BigDecimal.class, new DefaultTableCellRenderer.NumberRenderer());
        defaultRenderersByColumnClass.put(java.math.BigInteger.class, new DefaultTableCellRenderer.NumberRenderer());
        defaultRenderersByColumnClass.put(java.util.Date.class, new DefaultTableCellRenderer.DateRenderer());
        defaultRenderersByColumnClass.put(java.sql.Date.class, new DefaultTableCellRenderer.DateRenderer());
        defaultRenderersByColumnClass.put(java.time.LocalDate.class, new DefaultTableCellRenderer.DateRenderer());
        defaultRenderersByColumnClass.put(java.time.LocalDateTime.class, new DefaultTableCellRenderer.DateRenderer());
        defaultRenderersByColumnClass.put(Icon.class, new DefaultTableCellRenderer.IconRenderer());
        defaultRenderersByColumnClass.put(ImageIcon.class, new DefaultTableCellRenderer.IconRenderer());
        defaultRenderersByColumnClass.put(Boolean.class, new DefaultTableCellRenderer.BooleanRenderer());
        defaultRenderersByColumnClass.put(boolean.class, new DefaultTableCellRenderer.BooleanRenderer());
    }

    @Override
    protected Node createFxNode() {
        TableView<ObservableList<Object>> tv = new TableView<>(fxTableData);
        tv.setFixedCellSize(rowHeight);
        tv.getSelectionModel().selectedIndexProperty().addListener((obs, oldV, newV) -> {
            int row = newV.intValue();
            if (selectionModel != null) {
                if (row >= 0) selectionModel.setSelectionInterval(row, row);
                else selectionModel.clearSelection();
            }
        });
        return tv;
    }

    public TableModel getModel() {
        return dataModel;
    }

    public void setModel(TableModel dataModel) {
        if (dataModel == null) throw new IllegalArgumentException("Cannot set a null TableModel");
        if (this.dataModel != null) {
            this.dataModel.removeTableModelListener(this);
        }
        this.dataModel = dataModel;
        this.dataModel.addTableModelListener(this);
        createDefaultColumnsFromModel();
        syncFxTable();
    }

    public TableColumnModel getColumnModel() {
        return columnModel;
    }

    public void setColumnModel(TableColumnModel columnModel) {
        if (columnModel == null) throw new IllegalArgumentException("Cannot set a null TableColumnModel");
        this.columnModel = columnModel;
        if (tableHeader != null) {
            tableHeader.setColumnModel(columnModel);
        }
        syncFxTable();
    }

    public JTableHeader getTableHeader() {
        return tableHeader;
    }

    public void setTableHeader(JTableHeader tableHeader) {
        this.tableHeader = tableHeader;
        if (tableHeader != null) {
            tableHeader.setTable(this);
            if (columnModel != null) {
                tableHeader.setColumnModel(columnModel);
            }
        }
    }

    public ListSelectionModel getSelectionModel() {
        return selectionModel;
    }

    public void setSelectionModel(ListSelectionModel selectionModel) {
        this.selectionModel = selectionModel;
    }

    public int getRowCount() {
        return dataModel != null ? dataModel.getRowCount() : 0;
    }

    public int getColumnCount() {
        return columnModel != null ? columnModel.getColumnCount() : (dataModel != null ? dataModel.getColumnCount() : 0);
    }

    public String getColumnName(int column) {
        if (columnModel != null && column >= 0 && column < columnModel.getColumnCount()) {
            Object val = columnModel.getColumn(column).getHeaderValue();
            if (val != null) return val.toString();
        }
        return dataModel != null ? dataModel.getColumnName(column) : super.getName();
    }

    public Class<?> getColumnClass(int column) {
        int modelCol = convertColumnIndexToModel(column);
        return dataModel != null ? dataModel.getColumnClass(modelCol) : Object.class;
    }

    public Object getValueAt(int row, int column) {
        int modelCol = convertColumnIndexToModel(column);
        return dataModel != null ? dataModel.getValueAt(row, modelCol) : null;
    }

    public void setValueAt(Object aValue, int row, int column) {
        if (dataModel != null) {
            int modelCol = convertColumnIndexToModel(column);
            dataModel.setValueAt(aValue, row, modelCol);
        }
    }

    public boolean isCellEditable(int row, int column) {
        int modelCol = convertColumnIndexToModel(column);
        return dataModel != null && dataModel.isCellEditable(row, modelCol);
    }

    public RowSorter<? extends TableModel> getRowSorter() {
        return rowSorter;
    }

    public void setRowSorter(RowSorter<? extends TableModel> sorter) {
        this.rowSorter = sorter;
    }

    public int getSelectedRow() {
        return selectionModel != null ? selectionModel.getMinSelectionIndex() : -1;
    }

    public int getSelectedColumn() {
        if (columnModel != null && columnModel.getSelectionModel() != null) {
            return columnModel.getSelectionModel().getMinSelectionIndex();
        }
        return -1;
    }

    public int[] getSelectedRows() {
        if (selectionModel == null) return new int[0];
        List<Integer> list = new ArrayList<>();
        int count = getRowCount();
        for (int i = 0; i < count; i++) {
            if (selectionModel.isSelectedIndex(i)) list.add(i);
        }
        int[] res = new int[list.size()];
        for (int i = 0; i < res.length; i++) res[i] = list.get(i);
        return res;
    }

    public int[] getSelectedColumns() {
        if (columnModel != null) {
            return columnModel.getSelectedColumns();
        }
        return new int[0];
    }

    public int getSelectedRowCount() {
        return getSelectedRows().length;
    }

    public int getSelectedColumnCount() {
        return getSelectedColumns().length;
    }

    public boolean isRowSelected(int row) {
        return selectionModel != null && selectionModel.isSelectedIndex(row);
    }

    public boolean isColumnSelected(int column) {
        return columnModel != null && columnModel.getSelectionModel() != null
                && columnModel.getSelectionModel().isSelectedIndex(column);
    }

    public boolean isCellSelected(int row, int column) {
        if (!getRowSelectionAllowed() && !getColumnSelectionAllowed()) {
            return false;
        }
        boolean rowSelected = !getRowSelectionAllowed() || isRowSelected(row);
        boolean colSelected = !getColumnSelectionAllowed() || isColumnSelected(column);
        return rowSelected && colSelected;
    }

    public void setRowSelectionInterval(int index0, int index1) {
        if (selectionModel != null) {
            selectionModel.setSelectionInterval(index0, index1);
        }
        if (fxNode instanceof TableView<?> tv) {
            SwingFxToolkit.runOnFxThread(() -> tv.getSelectionModel().select(index0));
        }
    }

    public void setColumnSelectionInterval(int index0, int index1) {
        if (columnModel != null && columnModel.getSelectionModel() != null) {
            columnModel.getSelectionModel().setSelectionInterval(index0, index1);
        }
    }

    public void clearSelection() {
        if (selectionModel != null) selectionModel.clearSelection();
        if (fxNode instanceof TableView<?> tv) {
            SwingFxToolkit.runOnFxThread(() -> tv.getSelectionModel().clearSelection());
        }
    }

    public void setSelectionMode(int selectionMode) {
        clearSelection();
        if (selectionModel != null) {
            selectionModel.setSelectionMode(selectionMode);
        }
        if (columnModel != null && columnModel.getSelectionModel() != null) {
            columnModel.getSelectionModel().setSelectionMode(selectionMode);
        }
    }

    public void selectAll() {
        if (getRowCount() > 0) {
            setRowSelectionInterval(0, getRowCount() - 1);
        }
    }

    public int getRowHeight() { return rowHeight; }
    public int getRowHeight(int row) { return rowHeight; }

    public int rowAtPoint(Point point) {
        if (point == null) return -1;
        int y = point.y;
        if (y < 0) return -1;
        int row = y / rowHeight;
        return (row < getRowCount()) ? row : -1;
    }

    public int columnAtPoint(Point point) {
        if (point == null || columnModel == null) return -1;
        int x = point.x;
        int cumWidth = 0;
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            cumWidth += columnModel.getColumn(i).getWidth();
            if (x < cumWidth) return i;
        }
        return -1;
    }

    public Rectangle getCellRect(int row, int column, boolean includeSpacing) {
        int y = row * rowHeight;
        int x = 0;
        int cellWidth = 100;
        if (columnModel != null && column >= 0 && column < columnModel.getColumnCount()) {
            for (int i = 0; i < column; i++) {
                x += columnModel.getColumn(i).getWidth();
            }
            cellWidth = columnModel.getColumn(column).getWidth();
        }
        return new Rectangle(x, y, cellWidth, rowHeight);
    }
    public void setRowHeight(int rowHeight) {
        this.rowHeight = rowHeight;
        if (fxNode instanceof TableView<?> tv) {
            SwingFxToolkit.runOnFxThread(() -> tv.setFixedCellSize(rowHeight));
        }
    }

    public void setRowHeight(int row, int rowHeight) {
        setRowHeight(rowHeight);
    }

    public void setFillsViewportHeight(boolean fillsViewportHeight) {
        this.fillsViewportHeight = fillsViewportHeight;
    }

    public boolean getFillsViewportHeight() {
        return fillsViewportHeight;
    }

    public boolean getShowGrid() { return showGrid; }
    public void setShowGrid(boolean showGrid) {
        this.showGrid = showGrid;
        this.showHorizontalLines = showGrid;
        this.showVerticalLines = showGrid;
        repaint();
    }

    public boolean getShowHorizontalLines() { return showHorizontalLines; }
    public void setShowHorizontalLines(boolean showHorizontalLines) {
        this.showHorizontalLines = showHorizontalLines;
        repaint();
    }

    public boolean getShowVerticalLines() { return showVerticalLines; }
    public void setShowVerticalLines(boolean showVerticalLines) {
        this.showVerticalLines = showVerticalLines;
        repaint();
    }

    public Color getGridColor() { return gridColor; }
    public void setGridColor(Color gridColor) {
        this.gridColor = gridColor;
        repaint();
    }

    public Color getSelectionBackground() { return selectionBackground; }
    public void setSelectionBackground(Color selectionBackground) {
        this.selectionBackground = selectionBackground;
        repaint();
    }

    public Color getSelectionForeground() { return selectionForeground; }
    public void setSelectionForeground(Color selectionForeground) {
        this.selectionForeground = selectionForeground;
        repaint();
    }

    public boolean getRowSelectionAllowed() { return rowSelectionAllowed; }
    public void setRowSelectionAllowed(boolean rowSelectionAllowed) {
        this.rowSelectionAllowed = rowSelectionAllowed;
    }

    public boolean getColumnSelectionAllowed() { return columnSelectionAllowed; }
    public void setColumnSelectionAllowed(boolean columnSelectionAllowed) {
        this.columnSelectionAllowed = columnSelectionAllowed;
        if (columnModel != null) {
            columnModel.setColumnSelectionAllowed(columnSelectionAllowed);
        }
    }

    public void setCellSelectionEnabled(boolean cellSelectionEnabled) {
        setRowSelectionAllowed(cellSelectionEnabled);
        setColumnSelectionAllowed(cellSelectionEnabled);
    }

    public boolean getCellSelectionEnabled() {
        return getRowSelectionAllowed() && getColumnSelectionAllowed();
    }

    public int getAutoResizeMode() { return autoResizeMode; }
    public void setAutoResizeMode(int mode) { this.autoResizeMode = mode; }

    public void setRowSorter(TableRowSorter<?> sorter) {}

    // Renderer Methods

    public TableCellRenderer getDefaultRenderer(Class<?> columnClass) {
        if (columnClass == null) {
            return defaultRenderersByColumnClass.get(Object.class);
        }
        TableCellRenderer renderer = defaultRenderersByColumnClass.get(columnClass);
        if (renderer != null) {
            return renderer;
        }
        for (Class<?> iface : columnClass.getInterfaces()) {
            renderer = defaultRenderersByColumnClass.get(iface);
            if (renderer != null) return renderer;
        }
        Class<?> superClass = columnClass.getSuperclass();
        if (superClass != null) {
            return getDefaultRenderer(superClass);
        }
        return defaultRenderersByColumnClass.get(Object.class);
    }

    public void setDefaultRenderer(Class<?> columnClass, TableCellRenderer renderer) {
        if (renderer != null) {
            defaultRenderersByColumnClass.put(columnClass, renderer);
        } else {
            defaultRenderersByColumnClass.remove(columnClass);
        }
        repaint();
    }

    public TableCellRenderer getCellRenderer(int row, int column) {
        swingfx.swing.table.TableColumn tableColumn = null;
        if (columnModel != null && column >= 0 && column < columnModel.getColumnCount()) {
            tableColumn = columnModel.getColumn(column);
        }
        TableCellRenderer renderer = (tableColumn != null) ? tableColumn.getCellRenderer() : null;
        if (renderer == null) {
            Class<?> colClass = getColumnClass(column);
            renderer = getDefaultRenderer(colClass);
        }
        if (renderer == null) {
            renderer = defaultRenderer;
        }
        return renderer;
    }

    public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
        Object value = getValueAt(row, column);
        boolean isSelected = isCellSelected(row, column);
        boolean hasFocus = hasFocus() && (getSelectedRow() == row) && (getSelectedColumn() == column);
        return renderer.getTableCellRendererComponent(this, value, isSelected, hasFocus, row, column);
    }

    public Component prepareEditor(TableCellEditor editor, int row, int column) {
        Object value = getValueAt(row, column);
        boolean isSelected = isCellSelected(row, column);
        Component comp = editor.getTableCellEditorComponent(this, value, isSelected, row, column);
        return comp;
    }

    // Column Mapping

    public int convertColumnIndexToModel(int viewColumnIndex) {
        if (viewColumnIndex < 0) return viewColumnIndex;
        if (columnModel != null && viewColumnIndex < columnModel.getColumnCount()) {
            return columnModel.getColumn(viewColumnIndex).getModelIndex();
        }
        return viewColumnIndex;
    }

    public int convertColumnIndexToView(int modelColumnIndex) {
        if (modelColumnIndex < 0) return modelColumnIndex;
        if (columnModel != null) {
            for (int i = 0; i < columnModel.getColumnCount(); i++) {
                if (columnModel.getColumn(i).getModelIndex() == modelColumnIndex) {
                    return i;
                }
            }
        }
        return -1;
    }

    public int convertRowIndexToModel(int viewRowIndex) {
        return viewRowIndex;
    }

    public int convertRowIndexToView(int modelRowIndex) {
        return modelRowIndex;
    }

    public swingfx.swing.table.TableColumn getColumn(Object identifier) {
        if (columnModel != null) {
            int index = columnModel.getColumnIndex(identifier);
            return columnModel.getColumn(index);
        }
        return null;
    }

    public void addColumn(swingfx.swing.table.TableColumn aColumn) {
        if (columnModel != null) {
            columnModel.addColumn(aColumn);
            syncFxTable();
        }
    }

    public void removeColumn(swingfx.swing.table.TableColumn aColumn) {
        if (columnModel != null) {
            columnModel.removeColumn(aColumn);
            syncFxTable();
        }
    }

    public void moveColumn(int column, int targetColumn) {
        if (columnModel != null) {
            columnModel.moveColumn(column, targetColumn);
            syncFxTable();
        }
    }

    protected TableCellEditor cellEditor;
    protected int editingRow = -1;
    protected int editingColumn = -1;

    public boolean isEditing() {
        return cellEditor != null;
    }

    public int getEditingRow() {
        return editingRow;
    }

    public int getEditingColumn() {
        return editingColumn;
    }

    public TableCellEditor getCellEditor() {
        return cellEditor;
    }

    public void setCellEditor(TableCellEditor editor) {
        this.cellEditor = editor;
    }

    public TableCellEditor getCellEditor(int row, int column) {
        swingfx.swing.table.TableColumn tc = getColumnModel().getColumn(column);
        TableCellEditor editor = tc.getCellEditor();
        if (editor == null) {
            editor = getDefaultEditor(getColumnClass(column));
        }
        return editor;
    }

    public TableCellEditor getDefaultEditor(Class<?> columnClass) {
        return new DefaultCellEditor(new JTextField());
    }

    public void createDefaultColumnsFromModel() {
        if (dataModel != null && columnModel != null) {
            while (columnModel.getColumnCount() > 0) {
                columnModel.removeColumn(columnModel.getColumn(0));
            }
            for (int i = 0; i < dataModel.getColumnCount(); i++) {
                swingfx.swing.table.TableColumn tc = new swingfx.swing.table.TableColumn(i);
                tc.setHeaderValue(dataModel.getColumnName(i));
                columnModel.addColumn(tc);
            }
        }
    }

    @Override
    public void tableChanged(TableModelEvent e) {
        syncFxTable();
        revalidate();
        repaint();
    }

    private void syncFxTable() {
        if (fxNode instanceof TableView<?> tv && dataModel != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                @SuppressWarnings("unchecked")
                TableView<ObservableList<Object>> typedTv = (TableView<ObservableList<Object>>) tv;

                int colCount = (columnModel != null) ? columnModel.getColumnCount() : dataModel.getColumnCount();

                typedTv.getColumns().clear();
                for (int viewColIdx = 0; viewColIdx < colCount; viewColIdx++) {
                    final int colIdx = viewColIdx;
                    swingfx.swing.table.TableColumn swingCol = (columnModel != null && viewColIdx < columnModel.getColumnCount())
                            ? columnModel.getColumn(viewColIdx) : null;
                    final int modelColIdx = swingCol != null ? swingCol.getModelIndex() : viewColIdx;
                    String colName = swingCol != null && swingCol.getHeaderValue() != null
                            ? swingCol.getHeaderValue().toString() : dataModel.getColumnName(modelColIdx);

                    TableColumn<ObservableList<Object>, Object> fxCol = new TableColumn<>(colName);

                    if (swingCol != null) {
                        if (swingCol.getPreferredWidth() > 0) fxCol.setPrefWidth(swingCol.getPreferredWidth());
                        if (swingCol.getMinWidth() > 0) fxCol.setMinWidth(swingCol.getMinWidth());
                        if (swingCol.getMaxWidth() < Integer.MAX_VALUE) fxCol.setMaxWidth(swingCol.getMaxWidth());
                        fxCol.setResizable(swingCol.getResizable());
                    }

                    fxCol.setCellValueFactory(param -> {
                        ObservableList<Object> row = param.getValue();
                        if (row != null && modelColIdx < row.size()) {
                            return new SimpleObjectProperty<>(row.get(modelColIdx));
                        }
                        return new SimpleObjectProperty<>(null);
                    });

                    fxCol.setCellFactory(col -> new SwingTableCell(this, colIdx));
                    typedTv.getColumns().add(fxCol);
                }

                fxTableData.clear();
                for (int r = 0; r < dataModel.getRowCount(); r++) {
                    ObservableList<Object> row = FXCollections.observableArrayList();
                    for (int c = 0; c < dataModel.getColumnCount(); c++) {
                        row.add(dataModel.getValueAt(r, c));
                    }
                    fxTableData.add(row);
                }

                typedTv.refresh();
            });
        }
    }

    @Override
    public void repaint() {
        super.repaint();
        if (fxNode instanceof TableView<?> tv) {
            SwingFxToolkit.runOnFxThread(tv::refresh);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        int cols = getColumnCount();
        int rows = Math.min(10, Math.max(3, getRowCount()));
        return new Dimension(cols * 100, rows * rowHeight + 30);
    }

    @Override
    public void updateUI() {
        super.updateUI();
        syncFxTable();
    }

    @Override
    public String getUIClassID() {
        return "TableUI";
    }

    protected DropLocation dropLocation;

    public DropLocation getDropLocation() {
        return dropLocation;
    }

    public static final class DropLocation extends TransferHandler.DropLocation {
        private final int row;
        private final int col;
        private final boolean isInsert;

        public DropLocation(Point p, int row, int col, boolean isInsert) {
            super(p);
            this.row = row;
            this.col = col;
            this.isInsert = isInsert;
        }

        public int getRow() { return row; }
        public int getColumn() { return col; }
        public boolean isInsertRow() { return isInsert; }
        public boolean isInsertColumn() { return isInsert; }
    }
}
