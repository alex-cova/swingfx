package swingfx.awt.event;

import java.util.EventObject;

/**
 * The root event class for all AWT/Swing events.
 */
public class AWTEvent extends EventObject {
    public static final int RESERVED_ID_MAX = 1999;
    public static final int ACTION_EVENT = 1001;
    public static final int ITEM_EVENT = 701;
    public static final int MOUSE_EVENT = 500;
    public static final int KEY_EVENT = 400;
    public static final int FOCUS_EVENT = 1004;
    public static final int WINDOW_EVENT = 200;
    public static final int COMPONENT_EVENT = 100;
    public static final int CONTAINER_EVENT = 300;
    public static final int ADJUSTMENT_EVENT = 601;

    protected int id;
    protected boolean consumed = false;

    public AWTEvent(Object source, int id) {
        super(source);
        this.id = id;
    }

    public int getID() {
        return id;
    }

    public boolean isConsumed() {
        return consumed;
    }

    public void consume() {
        this.consumed = true;
    }

    @Override
    public String toString() {
        return getClass().getName() + "[id=" + id + "] on " + source;
    }
}
