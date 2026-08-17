package swingfx.swing.event;

import swingfx.swing.tree.TreePath;
import java.util.EventObject;

/**
 * An event used to identify a single path in a tree.
 */
public class TreeExpansionEvent extends EventObject {
    protected TreePath path;

    public TreeExpansionEvent(Object source, TreePath path) {
        super(source);
        this.path = path;
    }

    public TreePath getPath() { return path; }
}
