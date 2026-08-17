package swingfx.awt.event;

import swingfx.awt.Component;

/**
 * A low-level event which indicates that a Component has gained or lost the input focus.
 */
public class FocusEvent extends ComponentEvent {
    public static final int FOCUS_FIRST = 1004;
    public static final int FOCUS_LAST = 1005;
    public static final int FOCUS_GAINED = 1004;
    public static final int FOCUS_LOST = 1005;

    private final boolean temporary;
    private final Component opposite;

    public FocusEvent(Component source, int id, boolean temporary, Component opposite) {
        super(source, id);
        this.temporary = temporary;
        this.opposite = opposite;
    }

    public FocusEvent(Component source, int id, boolean temporary) {
        this(source, id, temporary, null);
    }

    public FocusEvent(Component source, int id) {
        this(source, id, false, null);
    }

    public boolean isTemporary() { return temporary; }
    public Component getOppositeComponent() { return opposite; }
}
