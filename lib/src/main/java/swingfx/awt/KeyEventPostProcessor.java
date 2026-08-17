package swingfx.awt;

import swingfx.awt.event.KeyEvent;

/**
 * A KeyEventPostProcessor cooperates with the current KeyboardFocusManager in the final resolution of all unconsumed KeyEvents.
 */
@FunctionalInterface
public interface KeyEventPostProcessor {
    boolean postProcessKeyEvent(KeyEvent e);
}
