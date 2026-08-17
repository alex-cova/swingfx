package swingfx.swing.tree;

import swingfx.swing.event.TreeSelectionEvent;
import swingfx.swing.event.TreeSelectionListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Default implementation of TreeSelectionModel.
 */
public class DefaultTreeSelectionModel implements TreeSelectionModel, Cloneable, Serializable {
    protected int selectionMode = DISCONTIGUOUS_TREE_SELECTION;
    protected List<TreePath> selection = new ArrayList<>();
    protected List<TreeSelectionListener> listenerList = new ArrayList<>();

    @Override public void setSelectionMode(int mode) { this.selectionMode = mode; }
    @Override public int getSelectionMode() { return selectionMode; }

    @Override
    public void setSelectionPath(TreePath path) {
        if (path == null) clearSelection();
        else setSelectionPaths(new TreePath[]{path});
    }

    @Override
    public void setSelectionPaths(TreePath[] paths) {
        TreePath oldLead = getSelectionPath();
        selection.clear();
        if (paths != null) {
            selection.addAll(Arrays.asList(paths));
        }
        TreePath newLead = getSelectionPath();
        fireValueChanged(new TreeSelectionEvent(this, paths != null ? paths : new TreePath[0],
                true, oldLead, newLead));
    }

    @Override
    public void addSelectionPath(TreePath path) {
        if (path != null && !selection.contains(path)) {
            selection.add(path);
            fireValueChanged(new TreeSelectionEvent(this, path, true, null, path));
        }
    }

    @Override
    public void addSelectionPaths(TreePath[] paths) {
        if (paths != null) {
            for (TreePath p : paths) addSelectionPath(p);
        }
    }

    @Override
    public void removeSelectionPath(TreePath path) {
        if (path != null && selection.remove(path)) {
            fireValueChanged(new TreeSelectionEvent(this, path, false, path, null));
        }
    }

    @Override
    public void removeSelectionPaths(TreePath[] paths) {
        if (paths != null) {
            for (TreePath p : paths) removeSelectionPath(p);
        }
    }

    @Override public TreePath getSelectionPath() { return selection.isEmpty() ? null : selection.get(0); }
    @Override public TreePath[] getSelectionPaths() { return selection.toArray(new TreePath[0]); }
    @Override public int getSelectionCount() { return selection.size(); }
    @Override public boolean isPathSelected(TreePath path) { return selection.contains(path); }
    @Override public boolean isSelectionEmpty() { return selection.isEmpty(); }

    @Override
    public void clearSelection() {
        if (!selection.isEmpty()) {
            TreePath oldLead = getSelectionPath();
            selection.clear();
            fireValueChanged(new TreeSelectionEvent(this, new TreePath[0], false, oldLead, null));
        }
    }

    @Override public void addTreeSelectionListener(TreeSelectionListener l) { if (l != null && !listenerList.contains(l)) listenerList.add(l); }
    @Override public void removeTreeSelectionListener(TreeSelectionListener l) { listenerList.remove(l); }

    protected void fireValueChanged(TreeSelectionEvent e) {
        for (TreeSelectionListener l : new ArrayList<>(listenerList)) l.valueChanged(e);
    }
}
