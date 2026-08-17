package swingfx.awt.dnd;

public class DragSourceDragEvent extends DragSourceEvent {
    private final int dropAction;
    private final int targetActions;
    private final int gestureModifiers;

    public DragSourceDragEvent(DragSource source, int dropAction, int action, int modifiers) {
        super(source);
        this.dropAction = dropAction;
        this.targetActions = action;
        this.gestureModifiers = modifiers;
    }

    public int getTargetActions() {
        return targetActions;
    }

    public int getGestureModifiers() {
        return gestureModifiers;
    }

    public int getUserAction() {
        return dropAction;
    }

    public int getDropAction() {
        return dropAction;
    }
}
