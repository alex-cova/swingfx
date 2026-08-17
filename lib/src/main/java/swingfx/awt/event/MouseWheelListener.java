package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving mouse wheel events on a component.
 */
public interface MouseWheelListener extends EventListener {
    void mouseWheelMoved(MouseWheelEvent e);
}
