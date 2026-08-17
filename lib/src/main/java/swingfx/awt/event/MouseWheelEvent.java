package swingfx.awt.event;

import swingfx.awt.Component;

/**
 * An event which indicates that the mouse wheel was rotated in a component.
 */
public class MouseWheelEvent extends MouseEvent {
    public static final int WHEEL_UNIT_SCROLL = 0;
    public static final int WHEEL_BLOCK_SCROLL = 1;

    private int scrollType;
    private int scrollAmount;
    private int wheelRotation;
    private double preciseWheelRotation;

    public MouseWheelEvent(Component source, int id, long when, int modifiers,
                           int x, int y, int clickCount, boolean popupTrigger,
                           int scrollType, int scrollAmount, int wheelRotation) {
        this(source, id, when, modifiers, x, y, 0, 0, clickCount, popupTrigger,
                scrollType, scrollAmount, wheelRotation, wheelRotation);
    }

    public MouseWheelEvent(Component source, int id, long when, int modifiers,
                           int x, int y, int xAbs, int yAbs, int clickCount, boolean popupTrigger,
                           int scrollType, int scrollAmount, int wheelRotation, double preciseWheelRotation) {
        super(source, id, when, modifiers, x, y, xAbs, yAbs, clickCount, popupTrigger, NOBUTTON);
        this.scrollType = scrollType;
        this.scrollAmount = scrollAmount;
        this.wheelRotation = wheelRotation;
        this.preciseWheelRotation = preciseWheelRotation;
    }

    public int getScrollType() { return scrollType; }
    public int getScrollAmount() { return scrollAmount; }
    public int getWheelRotation() { return wheelRotation; }
    public double getPreciseWheelRotation() { return preciseWheelRotation; }
    public int getUnitsToScroll() { return wheelRotation * scrollAmount; }
}
