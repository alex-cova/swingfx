package swingfx.awt.dnd;

import swingfx.awt.Point;
import swingfx.awt.datatransfer.DataFlavor;
import swingfx.awt.datatransfer.Transferable;

public class DropTargetDragEvent extends DropTargetEvent {
    private final Point location;
    private final int actions;
    private final int dropAction;

    public DropTargetDragEvent(DropTargetContext dtc, Point cursorLocn, int dropAction, int srcActions) {
        super(dtc);
        this.location = cursorLocn;
        this.actions = srcActions;
        this.dropAction = dropAction;
    }

    public Point getLocation() {
        return location;
    }

    public DataFlavor[] getCurrentDataFlavors() {
        return new DataFlavor[]{DataFlavor.stringFlavor};
    }

    public boolean isDataFlavorSupported(DataFlavor df) {
        return DataFlavor.stringFlavor.equals(df);
    }

    public int getSourceActions() {
        return actions;
    }

    public int getDropAction() {
        return dropAction;
    }

    public void acceptDrag(int dragOperation) {}
    public void rejectDrag() {}
}
