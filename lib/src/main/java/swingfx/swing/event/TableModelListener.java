package swingfx.swing.event;

import java.util.EventListener;

/**
 * Defines the interface for an object that listens to changes in a TableModel.
 */
@FunctionalInterface
public interface TableModelListener extends EventListener {
    void tableChanged(TableModelEvent e);
}
