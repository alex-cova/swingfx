package swingfx.swing.event;

import swingfx.swing.tree.TreePath;
import java.util.EventObject;

/**
 * Encapsulates information describing changes to a tree model.
 */
public class TreeModelEvent extends EventObject {
    protected TreePath path;
    protected int[] childIndices;
    protected Object[] children;

    public TreeModelEvent(Object source, Object[] path, int[] childIndices, Object[] children) {
        this(source, (path == null) ? null : new TreePath(path), childIndices, children);
    }

    public TreeModelEvent(Object source, TreePath path, int[] childIndices, Object[] children) {
        super(source);
        this.path = path;
        this.childIndices = childIndices;
        this.children = children;
    }

    public TreeModelEvent(Object source, Object[] path) {
        this(source, (path == null) ? null : new TreePath(path));
    }

    public TreeModelEvent(Object source, TreePath path) {
        super(source);
        this.path = path;
        this.childIndices = new int[0];
    }

    public TreePath getTreePath() { return path; }
    public Object[] getPath() { return (path != null) ? path.getPath() : null; }
    public Object[] getChildren() { return (children != null) ? children.clone() : null; }
    public int[] getChildIndices() { return (childIndices != null) ? childIndices.clone() : null; }
}
