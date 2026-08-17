package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving mouse motion events on a component.
 */
public interface MouseMotionListener extends EventListener {
    void mouseDragged(MouseEvent e);
    void mouseMoved(MouseEvent e);
}
