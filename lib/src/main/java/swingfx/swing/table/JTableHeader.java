package swingfx.swing.table;

import swingfx.awt.Color;
import swingfx.awt.Dimension;
import swingfx.awt.Font;
import swingfx.awt.Point;
import swingfx.awt.Rectangle;
import swingfx.swing.BorderFactory;
import swingfx.swing.JComponent;
import swingfx.swing.JTable;
import swingfx.swing.SwingConstants;
import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ListSelectionEvent;
import swingfx.swing.event.TableColumnModelEvent;
import swingfx.swing.event.TableColumnModelListener;
import java.io.Serializable;

/**
 * This is the object which manages the header of the JTable.
 */
public class JTableHeader extends JComponent implements TableColumnModelListener, Serializable {

    protected JTable table;
    protected TableColumnModel columnModel;
    protected boolean reorderingAllowed = true;
    protected boolean resizingAllowed = true;
    protected TableCellRenderer defaultRenderer;

    public JTableHeader() {
        this(null);
    }

    public JTableHeader(TableColumnModel cm) {
        setColumnModel(cm != null ? cm : new DefaultTableColumnModel());
        initialize();
    }

    private void initialize() {
        DefaultTableCellRenderer hr = new DefaultTableCellRenderer();
        hr.setHorizontalAlignment(SwingConstants.LEADING);
        hr.setFont(new Font("Dialog", Font.BOLD, 12));
        hr.setBackground(new Color(238, 238, 238));
        hr.setForeground(Color.BLACK);
        hr.setBorder(BorderFactory.createBevelBorder(0));
        this.defaultRenderer = hr;
    }

    public void setTable(JTable table) {
        this.table = table;
    }

    public JTable getTable() {
        return table;
    }

    public void setColumnModel(TableColumnModel columnModel) {
        if (this.columnModel != null) {
            this.columnModel.removeColumnModelListener(this);
        }
        this.columnModel = columnModel;
        if (this.columnModel != null) {
            this.columnModel.addColumnModelListener(this);
        }
        revalidate();
        repaint();
    }

    public TableColumnModel getColumnModel() {
        return columnModel;
    }

    public void setDefaultRenderer(TableCellRenderer defaultRenderer) {
        this.defaultRenderer = defaultRenderer;
        if (table != null) {
            table.repaint();
        }
    }

    public TableCellRenderer getDefaultRenderer() {
        return defaultRenderer;
    }

    public void setReorderingAllowed(boolean reorderingAllowed) {
        this.reorderingAllowed = reorderingAllowed;
    }

    public boolean getReorderingAllowed() {
        return reorderingAllowed;
    }

    public void setResizingAllowed(boolean resizingAllowed) {
        this.resizingAllowed = resizingAllowed;
    }

    public boolean getResizingAllowed() {
        return resizingAllowed;
    }

    public TableColumn getResizingColumn() {
        return null;
    }

    public TableColumn getDraggedColumn() {
        return null;
    }

    public int getDraggedDistance() {
        return 0;
    }

    public int columnAtPoint(Point point) {
        int x = point != null ? point.x : 0;
        return columnModel != null ? columnModel.getColumnIndexAtX(x) : -1;
    }

    public Rectangle getHeaderRect(int columnIndex) {
        Rectangle r = new Rectangle();
        if (columnModel != null && columnIndex >= 0 && columnIndex < columnModel.getColumnCount()) {
            r.height = getHeight() > 0 ? getHeight() : 25;
            for (int i = 0; i < columnIndex; i++) {
                r.x += columnModel.getColumn(i).getWidth() + columnModel.getColumnMargin();
            }
            r.width = columnModel.getColumn(columnIndex).getWidth();
        }
        return r;
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        int width = (columnModel != null) ? columnModel.getTotalColumnWidth() : 0;
        return new Dimension(width, 25);
    }

    @Override
    public void columnAdded(TableColumnModelEvent e) {
        revalidate();
        repaint();
    }

    @Override
    public void columnRemoved(TableColumnModelEvent e) {
        revalidate();
        repaint();
    }

    @Override
    public void columnMoved(TableColumnModelEvent e) {
        repaint();
    }

    @Override
    public void columnMarginChanged(ChangeEvent e) {
        revalidate();
        repaint();
    }

    @Override
    public void columnSelectionChanged(ListSelectionEvent e) {
        repaint();
    }

    @Override
    public String getUIClassID() {
        return "TableHeaderUI";
    }
}
