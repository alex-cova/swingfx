package swingfx.swing.event;

import java.util.EventListener;

/**
 * Defines an object which listens for ChangeEvents.
 */
@FunctionalInterface
public interface ChangeListener extends EventListener {
    void stateChanged(ChangeEvent e);
}
