package swingfx.swing.event;

import java.util.EventListener;

/**
 * The listener that's notified when the selection in a TreeSelectionModel changes.
 */
@FunctionalInterface
public interface TreeSelectionListener extends EventListener {
    void valueChanged(TreeSelectionEvent e);
}
