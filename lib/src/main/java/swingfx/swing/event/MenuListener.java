package swingfx.swing.event;

import java.util.EventListener;

/**
 * MenuListener is the listener interface for receiving MenuEvents.
 */
public interface MenuListener extends EventListener {
    void menuSelected(MenuEvent e);
    void menuDeselected(MenuEvent e);
    void menuCanceled(MenuEvent e);
}
