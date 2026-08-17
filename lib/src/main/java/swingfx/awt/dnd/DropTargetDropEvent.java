package swingfx.awt.dnd;

import swingfx.awt.Point;
import swingfx.awt.datatransfer.DataFlavor;
import swingfx.awt.datatransfer.Transferable;

public class DropTargetDropEvent extends DropTargetEvent {
    private final Point location;
    private final int actions;
    private final int dropAction;
    private final Transferable transferable;
    private boolean isLocal;

    public DropTargetDropEvent(DropTargetContext dtc, Point cursorLocn, int dropAction, int srcActions, Transferable t) {
        super(dtc);
        this.location = cursorLocn;
        this.actions = srcActions;
        this.dropAction = dropAction;
        this.transferable = t;
    }

    public Point getLocation() {
        return location;
    }

    public DataFlavor[] getCurrentDataFlavors() {
        return (transferable != null) ? transferable.getTransferDataFlavors() : new DataFlavor[0];
    }

    public boolean isDataFlavorSupported(DataFlavor df) {
        return transferable != null && transferable.isDataFlavorSupported(df);
    }

    public int getSourceActions() {
        return actions;
    }

    public int getDropAction() {
        return dropAction;
    }

    public Transferable getTransferable() {
        return transferable;
    }

    public void acceptDrop(int dropAction) {}
    public void rejectDrop() {}
    public void dropComplete(boolean success) {}
    public boolean isLocalTransfer() { return isLocal; }
}
