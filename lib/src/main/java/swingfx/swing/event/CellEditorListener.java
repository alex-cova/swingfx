package swingfx.swing.event;

import java.util.EventListener;

/**
 * CellEditorListener defines the interface for an object that listens to changes in a CellEditor.
 */
public interface CellEditorListener extends EventListener {
    void editingStopped(ChangeEvent e);
    void editingCanceled(ChangeEvent e);
}
