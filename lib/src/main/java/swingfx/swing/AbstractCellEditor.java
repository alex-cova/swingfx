package swingfx.swing;

import swingfx.swing.event.CellEditorListener;
import swingfx.swing.event.ChangeEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.EventObject;
import java.util.List;

/**
 * A base class for CellEditors, providing default implementations of the methods in the CellEditor interface.
 */
public abstract class AbstractCellEditor implements CellEditor, Serializable {

    protected final List<CellEditorListener> listenerList = new ArrayList<>();
    protected transient ChangeEvent changeEvent = null;

    @Override
    public boolean isCellEditable(Object e) {
        return true;
    }

    @Override
    public boolean shouldSelectCell(Object anEvent) {
        return true;
    }

    @Override
    public boolean stopCellEditing() {
        fireEditingStopped();
        return true;
    }

    @Override
    public void cancelCellEditing() {
        fireEditingCanceled();
    }

    @Override
    public synchronized void addCellEditorListener(CellEditorListener l) {
        if (l != null && !listenerList.contains(l)) {
            listenerList.add(l);
        }
    }

    @Override
    public synchronized void removeCellEditorListener(CellEditorListener l) {
        listenerList.remove(l);
    }

    public synchronized CellEditorListener[] getCellEditorListeners() {
        return listenerList.toArray(new CellEditorListener[0]);
    }

    protected void fireEditingStopped() {
        if (changeEvent == null) {
            changeEvent = new ChangeEvent(this);
        }
        for (CellEditorListener l : new ArrayList<>(listenerList)) {
            l.editingStopped(changeEvent);
        }
    }

    protected void fireEditingCanceled() {
        if (changeEvent == null) {
            changeEvent = new ChangeEvent(this);
        }
        for (CellEditorListener l : new ArrayList<>(listenerList)) {
            l.editingCanceled(changeEvent);
        }
    }
}
