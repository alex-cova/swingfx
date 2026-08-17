package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving WindowFocus events.
 */
public interface WindowFocusListener extends EventListener {
    void windowGainedFocus(WindowEvent e);
    void windowLostFocus(WindowEvent e);
}
