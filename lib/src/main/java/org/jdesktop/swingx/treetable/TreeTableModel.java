package org.jdesktop.swingx.treetable;

/**
 * TreeTableModel is the model used by JXTreeTable.
 */
public interface TreeTableModel extends javax.swing.tree.TreeModel {
    int getColumnCount();
    String getColumnName(int column);
    Object getValueAt(Object node, int column);
    boolean isCellEditable(Object node, int column);
    void setValueAt(Object value, Object node, int column);
    Class<?> getColumnClass(int columnIndex);
}
