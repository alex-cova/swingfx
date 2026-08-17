package swingfx.swing.event;

import swingfx.swing.tree.TreePath;
import java.util.EventObject;

/**
 * An event that characterizes a change in the current selection of a tree.
 */
public class TreeSelectionEvent extends EventObject {
    protected TreePath[] paths;
    protected boolean[] areNew;
    protected TreePath oldLeadSelectionPath;
    protected TreePath newLeadSelectionPath;

    public TreeSelectionEvent(Object source, TreePath[] paths, boolean[] areNew,
                              TreePath oldLeadSelectionPath, TreePath newLeadSelectionPath) {
        super(source);
        this.paths = paths;
        this.areNew = areNew;
        this.oldLeadSelectionPath = oldLeadSelectionPath;
        this.newLeadSelectionPath = newLeadSelectionPath;
    }

    public TreeSelectionEvent(Object source, TreePath[] paths, boolean isNew,
                              TreePath oldLeadSelectionPath, TreePath newLeadSelectionPath) {
        super(source);
        this.paths = paths;
        this.areNew = new boolean[paths != null ? paths.length : 0];
        if (this.areNew.length > 0) {
            java.util.Arrays.fill(this.areNew, isNew);
        }
        this.oldLeadSelectionPath = oldLeadSelectionPath;
        this.newLeadSelectionPath = newLeadSelectionPath;
    }

    public TreeSelectionEvent(Object source, TreePath path, boolean isNew,
                              TreePath oldLeadSelectionPath, TreePath newLeadSelectionPath) {
        super(source);
        this.paths = new TreePath[]{path};
        this.areNew = new boolean[]{isNew};
        this.oldLeadSelectionPath = oldLeadSelectionPath;
        this.newLeadSelectionPath = newLeadSelectionPath;
    }

    public TreePath[] getPaths() { return paths != null ? paths.clone() : null; }
    public TreePath getPath() { return (paths != null && paths.length > 0) ? paths[0] : null; }
    public boolean isAddedPath() { return (areNew != null && areNew.length > 0) && areNew[0]; }
    public boolean isAddedPath(TreePath path) {
        if (paths != null) {
            for (int i = 0; i < paths.length; i++) {
                if (paths[i].equals(path)) return areNew[i];
            }
        }
        return false;
    }
    public TreePath getOldLeadSelectionPath() { return oldLeadSelectionPath; }
    public TreePath getNewLeadSelectionPath() { return newLeadSelectionPath; }
}
