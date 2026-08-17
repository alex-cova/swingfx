package swingfx.awt;

import swingfx.awt.event.KeyEvent;

/**
 * A KeyEventDispatcher cooperates with the current KeyboardFocusManager in the targeting and dispatching of all KeyEvents.
 */
@FunctionalInterface
public interface KeyEventDispatcher {
    boolean dispatchKeyEvent(KeyEvent e);
}
