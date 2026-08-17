package swingfx.awt.event;

import swingfx.awt.Component;
import swingfx.awt.Container;

/**
 * An event which indicates a change to the Component hierarchy to which Component belongs.
 */
public class HierarchyEvent extends AWTEvent {
    public static final int HIERARCHY_FIRST = 1400;
    public static final int HIERARCHY_CHANGED = 1400;
    public static final int ANCESTOR_MOVED = 1401;
    public static final int ANCESTOR_RESIZED = 1402;
    public static final int HIERARCHY_LAST = 1402;

    public static final int PARENT_CHANGED = 1;
    public static final int DISPLAYABILITY_CHANGED = 2;
    public static final int SHOWING_CHANGED = 4;

    private final Component changed;
    private final Container changedParent;
    private final long changeFlags;

    public HierarchyEvent(Component source, int id, Component changed, Container changedParent, long changeFlags) {
        super(source, id);
        this.changed = changed;
        this.changedParent = changedParent;
        this.changeFlags = changeFlags;
    }

    public Component getComponent() {
        return (source instanceof Component) ? (Component) source : null;
    }

    public Component getChanged() { return changed; }
    public Container getChangedParent() { return changedParent; }
    public long getChangeFlags() { return changeFlags; }
}
