package swingfx.awt;

/**
 * The root event class for all AWT events in standard java.awt.
 */
public class AWTEvent extends swingfx.awt.event.AWTEvent {

    public static final long COMPONENT_EVENT_MASK = 0x01L;
    public static final long CONTAINER_EVENT_MASK = 0x02L;
    public static final long FOCUS_EVENT_MASK = 0x04L;
    public static final long KEY_EVENT_MASK = 0x08L;
    public static final long MOUSE_EVENT_MASK = 0x10L;
    public static final long MOUSE_MOTION_EVENT_MASK = 0x20L;
    public static final long WINDOW_EVENT_MASK = 0x40L;
    public static final long ACTION_EVENT_MASK = 0x80L;
    public static final long ADJUSTMENT_EVENT_MASK = 0x100L;
    public static final long ITEM_EVENT_MASK = 0x200L;
    public static final long TEXT_EVENT_MASK = 0x400L;
    public static final long INPUT_METHOD_EVENT_MASK = 0x800L;
    public static final long PAINT_EVENT_MASK = 0x2000L;
    public static final long MOUSE_WHEEL_EVENT_MASK = 0x20000L;
    public static final long WINDOW_STATE_EVENT_MASK = 0x40000L;
    public static final long WINDOW_FOCUS_EVENT_MASK = 0x80000L;
    public static final long HIERARCHY_EVENT_MASK = 0x800000L;
    public static final long HIERARCHY_BOUNDS_EVENT_MASK = 0x1000000L;

    public AWTEvent(Object source, int id) {
        super(source, id);
    }
}
