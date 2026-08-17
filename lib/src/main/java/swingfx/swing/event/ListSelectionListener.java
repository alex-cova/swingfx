package swingfx.swing.event;

import java.util.EventListener;

/**
 * The listener that's notified when a list selection value changes.
 */
@FunctionalInterface
public interface ListSelectionListener extends EventListener {
    void valueChanged(ListSelectionEvent e);
}
