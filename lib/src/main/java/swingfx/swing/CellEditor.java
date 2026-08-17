package swingfx.swing;

import swingfx.swing.event.CellEditorListener;
import java.util.EventListener;

/**
 * This interface defines the methods any general editor should be able to implement.
 */
public interface CellEditor {
    Object getCellEditorValue();
    boolean isCellEditable(Object anEvent);
    boolean shouldSelectCell(Object anEvent);
    boolean stopCellEditing();
    void cancelCellEditing();
    void addCellEditorListener(CellEditorListener l);
    void removeCellEditorListener(CellEditorListener l);
}
