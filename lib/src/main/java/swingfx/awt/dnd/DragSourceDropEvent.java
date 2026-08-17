package swingfx.awt.dnd;

public class DragSourceDropEvent extends DragSourceEvent {
    private final boolean dropSuccess;
    private final int dropAction;

    public DragSourceDropEvent(DragSource source, int action, boolean success) {
        super(source);
        this.dropAction = action;
        this.dropSuccess = success;
    }

    public boolean getDropSuccess() {
        return dropSuccess;
    }

    public int getDropAction() {
        return dropAction;
    }
}
