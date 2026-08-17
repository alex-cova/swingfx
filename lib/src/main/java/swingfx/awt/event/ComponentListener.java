package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving component events.
 */
public interface ComponentListener extends EventListener {
    void componentResized(ComponentEvent e);
    void componentMoved(ComponentEvent e);
    void componentShown(ComponentEvent e);
    void componentHidden(ComponentEvent e);
}
