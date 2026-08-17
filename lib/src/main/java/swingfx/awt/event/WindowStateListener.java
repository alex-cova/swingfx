package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving window state events.
 */
public interface WindowStateListener extends EventListener {
    void windowStateChanged(WindowEvent e);
}
