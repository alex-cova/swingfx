package swingfx.awt.dnd;

import swingfx.awt.Component;
import swingfx.awt.Cursor;
import swingfx.awt.datatransfer.Transferable;
import java.io.Serializable;

public class DragSource implements Serializable {

    public static final Cursor DefaultCopyDrop = Cursor.getDefaultCursor();
    public static final Cursor DefaultMoveDrop = Cursor.getDefaultCursor();
    public static final Cursor DefaultLinkDrop = Cursor.getDefaultCursor();
    public static final Cursor DefaultCopyNoDrop = Cursor.getDefaultCursor();
    public static final Cursor DefaultMoveNoDrop = Cursor.getDefaultCursor();
    public static final Cursor DefaultLinkNoDrop = Cursor.getDefaultCursor();

    private static final DragSource dflt = new DragSource();

    public static DragSource getDefaultDragSource() {
        return dflt;
    }

    public static boolean isDragImageSupported() {
        return true;
    }

    public void startDrag(DragGestureEvent trigger, Cursor dragCursor, Transferable transferable, DragSourceListener dsl)
            throws InvalidDnDOperationException {
        // Implementation notifies listener if necessary
        if (dsl != null) {
            dsl.dragDropEnd(new DragSourceDropEvent(this, trigger.getDragAction(), true));
        }
    }

    public void createDefaultDragGestureRecognizer(Component c, int actions, DragGestureListener dgl) {
        if (c != null && dgl != null) {
            // Can be triggered by mouse motion
        }
    }
}
