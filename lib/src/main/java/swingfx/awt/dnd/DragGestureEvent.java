package swingfx.awt.dnd;

import swingfx.awt.Component;
import swingfx.awt.Cursor;
import swingfx.awt.Point;
import swingfx.awt.datatransfer.Transferable;
import java.util.EventObject;

public class DragGestureEvent extends EventObject {
    private final DragSource dragSource;
    private final Component component;
    private final Point origin;
    private final int action;

    public DragGestureEvent(DragSource ds, Component c, Point origin, int act) {
        super(ds);
        this.dragSource = ds;
        this.component = c;
        this.origin = origin;
        this.action = act;
    }

    public DragSource getDragSource() {
        return dragSource;
    }

    public Component getComponent() {
        return component;
    }

    public Point getDragOrigin() {
        return origin;
    }

    public int getDragAction() {
        return action;
    }

    public void startDrag(Cursor dragCursor, Transferable transferable, DragSourceListener dsl) throws InvalidDnDOperationException {
        dragSource.startDrag(this, dragCursor, transferable, dsl);
    }
}
