package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving keyboard focus events on a component.
 */
public interface FocusListener extends EventListener {
    void focusGained(FocusEvent e);
    void focusLost(FocusEvent e);
}
