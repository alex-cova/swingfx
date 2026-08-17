package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving item events.
 */
@FunctionalInterface
public interface ItemListener extends EventListener {
    void itemStateChanged(ItemEvent e);
}
