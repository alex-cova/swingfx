package swingfx.swing.table;

import swingfx.swing.DefaultListSelectionModel;
import swingfx.swing.ListSelectionModel;
import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ListSelectionEvent;
import swingfx.swing.event.ListSelectionListener;
import swingfx.swing.event.TableColumnModelEvent;
import swingfx.swing.event.TableColumnModelListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

/**
 * The standard column-handler for a JTable.
 */
public class DefaultTableColumnModel implements TableColumnModel, ListSelectionListener, Serializable {

    protected List<TableColumn> tableColumns = new ArrayList<>();
    protected ListSelectionModel selectionModel;
    protected int columnMargin = 1;
    protected boolean columnSelectionAllowed = false;
    protected final List<TableColumnModelListener> listenerList = new ArrayList<>();

    public DefaultTableColumnModel() {
        setSelectionModel(new DefaultListSelectionModel());
    }

    @Override
    public void addColumn(TableColumn aColumn) {
        if (aColumn == null) throw new IllegalArgumentException("column is null");
        tableColumns.add(aColumn);
        fireColumnAdded(new TableColumnModelEvent(this, 0, tableColumns.size() - 1));
    }

    @Override
    public void removeColumn(TableColumn column) {
        int columnIndex = tableColumns.indexOf(column);
        if (columnIndex >= 0) {
            tableColumns.remove(columnIndex);
            fireColumnRemoved(new TableColumnModelEvent(this, columnIndex, 0));
        }
    }

    @Override
    public void moveColumn(int columnIndex, int newIndex) {
        if (columnIndex >= 0 && columnIndex < tableColumns.size() && newIndex >= 0 && newIndex < tableColumns.size()) {
            if (columnIndex != newIndex) {
                TableColumn c = tableColumns.remove(columnIndex);
                tableColumns.add(newIndex, c);
                fireColumnMoved(new TableColumnModelEvent(this, columnIndex, newIndex));
            }
        }
    }

    @Override
    public void setColumnMargin(int newMargin) {
        if (newMargin != this.columnMargin) {
            this.columnMargin = newMargin;
            fireColumnMarginChanged();
        }
    }

    @Override
    public int getColumnCount() {
        return tableColumns.size();
    }

    @Override
    public Enumeration<TableColumn> getColumns() {
        return Collections.enumeration(tableColumns);
    }

    @Override
    public int getColumnIndex(Object identifier) {
        if (identifier == null) throw new IllegalArgumentException("identifier is null");
        for (int i = 0; i < tableColumns.size(); i++) {
            if (identifier.equals(tableColumns.get(i).getIdentifier())) {
                return i;
            }
        }
        throw new IllegalArgumentException("identifier not found: " + identifier);
    }

    @Override
    public TableColumn getColumn(int columnIndex) {
        return tableColumns.get(columnIndex);
    }

    @Override
    public int getColumnMargin() {
        return columnMargin;
    }

    @Override
    public int getColumnIndexAtX(int xPosition) {
        int curX = 0;
        for (int i = 0; i < tableColumns.size(); i++) {
            curX += tableColumns.get(i).getWidth() + columnMargin;
            if (xPosition < curX) return i;
        }
        return -1;
    }

    @Override
    public int getTotalColumnWidth() {
        int total = 0;
        for (TableColumn c : tableColumns) {
            total += c.getWidth() + columnMargin;
        }
        return total;
    }

    @Override
    public void setSelectionModel(ListSelectionModel newModel) {
        if (this.selectionModel != null) {
            this.selectionModel.removeListSelectionListener(this);
        }
        this.selectionModel = newModel;
        if (this.selectionModel != null) {
            this.selectionModel.addListSelectionListener(this);
        }
    }

    @Override
    public ListSelectionModel getSelectionModel() {
        return selectionModel;
    }

    @Override
    public void setColumnSelectionAllowed(boolean flag) {
        this.columnSelectionAllowed = flag;
    }

    @Override
    public boolean getColumnSelectionAllowed() {
        return columnSelectionAllowed;
    }

    @Override
    public int[] getSelectedColumns() {
        if (selectionModel == null) return new int[0];
        List<Integer> list = new ArrayList<>();
        int count = getColumnCount();
        for (int i = 0; i < count; i++) {
            if (selectionModel.isSelectedIndex(i)) {
                list.add(i);
            }
        }
        int[] res = new int[list.size()];
        for (int i = 0; i < res.length; i++) res[i] = list.get(i);
        return res;
    }

    @Override
    public int getSelectedColumnCount() {
        return getSelectedColumns().length;
    }

    @Override
    public void addColumnModelListener(TableColumnModelListener x) {
        if (x != null && !listenerList.contains(x)) {
            listenerList.add(x);
        }
    }

    @Override
    public void removeColumnModelListener(TableColumnModelListener x) {
        listenerList.remove(x);
    }

    @Override
    public TableColumnModelListener[] getColumnModelListeners() {
        return listenerList.toArray(new TableColumnModelListener[0]);
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        fireColumnSelectionChanged(e);
    }

    protected void fireColumnAdded(TableColumnModelEvent e) {
        for (TableColumnModelListener l : new ArrayList<>(listenerList)) {
            l.columnAdded(e);
        }
    }

    protected void fireColumnRemoved(TableColumnModelEvent e) {
        for (TableColumnModelListener l : new ArrayList<>(listenerList)) {
            l.columnRemoved(e);
        }
    }

    protected void fireColumnMoved(TableColumnModelEvent e) {
        for (TableColumnModelListener l : new ArrayList<>(listenerList)) {
            l.columnMoved(e);
        }
    }

    protected void fireColumnMarginChanged() {
        ChangeEvent e = new ChangeEvent(this);
        for (TableColumnModelListener l : new ArrayList<>(listenerList)) {
            l.columnMarginChanged(e);
        }
    }

    protected void fireColumnSelectionChanged(ListSelectionEvent e) {
        for (TableColumnModelListener l : new ArrayList<>(listenerList)) {
            l.columnSelectionChanged(e);
        }
    }
}
