package swingfx.awt.dnd;

import swingfx.awt.Component;
import java.io.Serializable;

public class DropTargetContext implements Serializable {
    private final DropTarget dropTarget;

    public DropTargetContext(DropTarget dt) {
        this.dropTarget = dt;
    }

    public DropTarget getDropTarget() {
        return dropTarget;
    }

    public Component getComponent() {
        return dropTarget.getComponent();
    }

    public void dropComplete(boolean success) {
        // Drop completion is handled by the platform transfer handler.
    }
}
