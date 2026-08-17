package org.jdesktop.swingx.treetable;

import javax.swing.event.TreeModelListener;
import javax.swing.tree.TreePath;
import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for TreeTableModel implementations.
 */
public abstract class AbstractTreeTableModel implements TreeTableModel {

    protected Object root;
    protected TreeModelSupport modelSupport;
    private final List<TreeModelListener> listeners = new ArrayList<>();

    protected AbstractTreeTableModel() {
        this(null);
    }

    protected AbstractTreeTableModel(Object root) {
        this.root = root;
        this.modelSupport = new TreeModelSupport(this);
    }

    @Override
    public Object getRoot() {
        return root;
    }

    @Override
    public boolean isLeaf(Object node) {
        return getChildCount(node) == 0;
    }

    @Override
    public void valueForPathChanged(TreePath path, Object newValue) {
        // default no-op
    }

    @Override
    public int getColumnCount() {
        return 1;
    }

    @Override
    public String getColumnName(int column) {
        return "Column " + column;
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return Object.class;
    }

    @Override
    public boolean isCellEditable(Object node, int column) {
        return false;
    }

    @Override
    public void setValueAt(Object value, Object node, int column) {
        // default no-op
    }

    @Override
    public void addTreeModelListener(TreeModelListener l) {
        if (l != null) listeners.add(l);
    }

    @Override
    public void removeTreeModelListener(TreeModelListener l) {
        listeners.remove(l);
    }

    public static class TreeModelSupport {
        private final AbstractTreeTableModel model;

        public TreeModelSupport(AbstractTreeTableModel model) {
            this.model = model;
        }

        public void fireChildAdded(TreePath path, int index, Object child) {
            // stub
        }

        public void fireChildRemoved(TreePath path, int index, Object child) {
            // stub
        }

        public void fireTreeStructureChanged(TreePath path) {
            // stub
        }
    }
}
