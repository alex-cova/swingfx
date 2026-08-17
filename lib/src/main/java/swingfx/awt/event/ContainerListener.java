package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving container events.
 */
public interface ContainerListener extends EventListener {
    void componentAdded(ContainerEvent e);
    void componentRemoved(ContainerEvent e);
}
