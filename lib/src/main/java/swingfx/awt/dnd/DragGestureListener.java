package swingfx.awt.dnd;

import java.util.EventListener;

@FunctionalInterface
public interface DragGestureListener extends EventListener {
    void dragGestureRecognized(DragGestureEvent dge);
}
