package swingfx.swing.table;

import swingfx.swing.ListSelectionModel;
import swingfx.swing.event.TableColumnModelListener;
import java.util.Enumeration;

/**
 * Defines the requirements for a table column model object suitable for use with JTable.
 */
public interface TableColumnModel {
    void addColumn(TableColumn aColumn);
    void removeColumn(TableColumn column);
    void moveColumn(int columnIndex, int newIndex);
    void setColumnMargin(int newMargin);
    int getColumnCount();
    Enumeration<TableColumn> getColumns();
    int getColumnIndex(Object columnIdentifier);
    TableColumn getColumn(int columnIndex);
    int getColumnMargin();
    int getColumnIndexAtX(int xPosition);
    int getTotalColumnWidth();
    void setSelectionModel(ListSelectionModel newModel);
    ListSelectionModel getSelectionModel();
    void setColumnSelectionAllowed(boolean flag);
    boolean getColumnSelectionAllowed();
    int[] getSelectedColumns();
    int getSelectedColumnCount();
    void addColumnModelListener(TableColumnModelListener x);
    void removeColumnModelListener(TableColumnModelListener x);
    TableColumnModelListener[] getColumnModelListeners();
}
