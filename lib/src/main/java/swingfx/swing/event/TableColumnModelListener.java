package swingfx.swing.event;

import java.util.EventListener;

/**
 * TableColumnModelListener defines the interface for an object that listens
 * to changes in a TableColumnModel.
 */
public interface TableColumnModelListener extends EventListener {
    void columnAdded(TableColumnModelEvent e);
    void columnRemoved(TableColumnModelEvent e);
    void columnMoved(TableColumnModelEvent e);
    void columnMarginChanged(ChangeEvent e);
    void columnSelectionChanged(ListSelectionEvent e);
}
