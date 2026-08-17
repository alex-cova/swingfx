package swingfx.swing.event;

import swingfx.awt.AWTEvent;
import swingfx.awt.Container;
import swingfx.swing.JComponent;

/**
 * An event reported to a child component that originated from an ancestor in the component hierarchy.
 */
public class AncestorEvent extends AWTEvent {

    public static final int ANCESTOR_ADDED = 1;
    public static final int ANCESTOR_REMOVED = 2;
    public static final int ANCESTOR_MOVED = 3;

    private final Container ancestor;
    private final Container ancestorParent;

    public AncestorEvent(JComponent source, int id, Container ancestor, Container ancestorParent) {
        super(source, id);
        this.ancestor = ancestor;
        this.ancestorParent = ancestorParent;
    }

    public Container getAncestor() {
        return ancestor;
    }

    public Container getAncestorParent() {
        return ancestorParent;
    }

    public JComponent getComponent() {
        return (JComponent) getSource();
    }
}
