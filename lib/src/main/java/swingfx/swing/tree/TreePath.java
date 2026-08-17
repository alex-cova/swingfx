package swingfx.swing.tree;

import java.io.Serializable;
import java.util.Arrays;

/**
 * Represents a path to a node in a tree.
 * Extends javax.swing.tree.TreePath for interoperability with javax-based tree APIs.
 */
public class TreePath extends javax.swing.tree.TreePath implements Serializable {

    public TreePath(Object singlePath) {
        super(singlePath);
    }

    public TreePath(Object[] path) {
        super(path);
    }

    protected TreePath(TreePath parent, Object lastPathComponent) {
        super(parent != null ? appendToPath(parent.getPath(), lastPathComponent) : new Object[]{lastPathComponent});
    }

    private static Object[] appendToPath(Object[] parentPath, Object child) {
        Object[] newPath = new Object[parentPath.length + 1];
        System.arraycopy(parentPath, 0, newPath, 0, parentPath.length);
        newPath[parentPath.length] = child;
        return newPath;
    }

    @Override
    public TreePath getParentPath() {
        Object[] path = getPath();
        if (path.length <= 1) return null;
        Object[] parentPath = new Object[path.length - 1];
        System.arraycopy(path, 0, parentPath, 0, path.length - 1);
        return new TreePath(parentPath);
    }

    public boolean isDescendant(TreePath aTreePath) {
        if (aTreePath == this) return true;
        if (aTreePath != null) {
            int pathLength = getPathCount();
            int oPathLength = aTreePath.getPathCount();
            if (oPathLength < pathLength) return false;
            TreePath tp = aTreePath;
            while (tp != null && tp.getPathCount() > pathLength) {
                tp = tp.getParentPath();
            }
            return equals(tp);
        }
        return false;
    }
}
