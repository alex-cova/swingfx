package org.jdesktop.swingx;

import org.jdesktop.swingx.treetable.TreeTableModel;
import swingfx.swing.JTable;
import swingfx.swing.table.TableCellEditor;
import swingfx.awt.Component;
import swingfx.awt.event.MouseEvent;

/**
 * JXTreeTable provides a component that combines JTree and JTable functionality.
 */
public class JXTreeTable extends JTable {

    private TreeTableModel treeTableModel;

    public JXTreeTable() {
        super();
    }

    public JXTreeTable(TreeTableModel treeModel) {
        super();
        this.treeTableModel = treeModel;
    }

    public TreeTableModel getTreeTableModel() {
        return treeTableModel;
    }

    public void setTreeTableModel(TreeTableModel treeTableModel) {
        this.treeTableModel = treeTableModel;
    }

    protected void processMouseEvent(MouseEvent e) {
        // stub
    }

    public Component prepareEditor(TableCellEditor editor, int row, int column) {
        return null;
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return true;
    }

    public void expandAll() {
        // stub
    }

    public void collapseAll() {
        // stub
    }
}
