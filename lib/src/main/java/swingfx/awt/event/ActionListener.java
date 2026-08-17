package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving action events.
 */
@FunctionalInterface
public interface ActionListener extends EventListener {
    void actionPerformed(ActionEvent e);
}
