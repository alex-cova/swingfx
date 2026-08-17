package swingfx.swing.event;

import java.util.EventListener;

/**
 * Listener for changes in the caret position of a text component.
 */
@FunctionalInterface
public interface CaretListener extends EventListener {
    void caretUpdate(CaretEvent e);
}
