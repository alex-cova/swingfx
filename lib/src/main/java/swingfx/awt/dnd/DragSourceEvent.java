package swingfx.awt.dnd;

import java.util.EventObject;

public class DragSourceEvent extends EventObject {
    private final int x;
    private final int y;

    public DragSourceEvent(DragSource source) {
        this(source, 0, 0);
    }

    public DragSourceEvent(DragSource source, int x, int y) {
        super(source);
        this.x = x;
        this.y = y;
    }

    public DragSource getDragSource() {
        return (DragSource) getSource();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
