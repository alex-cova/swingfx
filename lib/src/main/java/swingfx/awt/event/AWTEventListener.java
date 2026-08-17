package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving notification of events dispatched to objects
 * that are instances of Component or MenuComponent or their subclasses.
 */
public interface AWTEventListener extends EventListener {
    void eventDispatched(AWTEvent event);
}
