package swingfx.swing.event;

import java.util.EventListener;

/**
 * ListDataListener is the listener interface for receiving ListDataEvents.
 */
public interface ListDataListener extends EventListener {
    void intervalAdded(ListDataEvent e);
    void intervalRemoved(ListDataEvent e);
    void contentsChanged(ListDataEvent e);
}
