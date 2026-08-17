package swingfx.awt.dnd;

import swingfx.awt.Component;
import java.io.Serializable;

public class DropTarget implements DropTargetListener, Serializable {
    private Component component;
    private int actions = DnDConstants.ACTION_COPY_OR_MOVE;
    private DropTargetListener dtl;
    private boolean active = true;

    public DropTarget() {}

    public DropTarget(Component c, DropTargetListener dtl) {
        this(c, DnDConstants.ACTION_COPY_OR_MOVE, dtl, true);
    }

    public DropTarget(Component c, int ops, DropTargetListener dtl) {
        this(c, ops, dtl, true);
    }

    public DropTarget(Component c, int ops, DropTargetListener dtl, boolean act) {
        this.component = c;
        this.actions = ops;
        this.dtl = dtl;
        this.active = act;
        if (c != null) {
            c.setDropTarget(this);
        }
    }

    public synchronized void setComponent(Component c) {
        this.component = c;
    }

    public synchronized Component getComponent() {
        return component;
    }

    public synchronized void setDefaultActions(int ops) {
        this.actions = ops;
    }

    public synchronized int getDefaultActions() {
        return actions;
    }

    public synchronized void setActive(boolean isActive) {
        this.active = isActive;
    }

    public synchronized boolean isActive() {
        return active;
    }

    public synchronized void addDropTargetListener(DropTargetListener dtl) {
        this.dtl = dtl;
    }

    public synchronized void removeDropTargetListener(DropTargetListener dtl) {
        if (this.dtl == dtl) this.dtl = null;
    }

    @Override
    public synchronized void dragEnter(DropTargetDragEvent dtde) {
        if (active && dtl != null) dtl.dragEnter(dtde);
    }

    @Override
    public synchronized void dragOver(DropTargetDragEvent dtde) {
        if (active && dtl != null) dtl.dragOver(dtde);
    }

    @Override
    public synchronized void dropActionChanged(DropTargetDragEvent dtde) {
        if (active && dtl != null) dtl.dropActionChanged(dtde);
    }

    @Override
    public synchronized void dragExit(DropTargetEvent dte) {
        if (active && dtl != null) dtl.dragExit(dte);
    }

    @Override
    public synchronized void drop(DropTargetDropEvent dtde) {
        if (active && dtl != null) dtl.drop(dtde);
    }
}
