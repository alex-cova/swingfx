package swingfx.awt.dnd;

import java.util.EventObject;

public class DropTargetEvent extends EventObject {
    protected DropTargetContext context;

    public DropTargetEvent(DropTargetContext dtc) {
        super(dtc.getDropTarget());
        this.context = dtc;
    }

    public DropTargetContext getDropTargetContext() {
        return context;
    }
}
