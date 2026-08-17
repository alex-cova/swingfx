package swingfx.swing.event;

import java.util.EventListener;

/**
 * A popup menu listener to be notified before a popup menu becomes visible, invisible, or canceled.
 */
public interface PopupMenuListener extends EventListener {
    void popupMenuWillBecomeVisible(PopupMenuEvent e);
    void popupMenuWillBecomeInvisible(PopupMenuEvent e);
    void popupMenuCanceled(PopupMenuEvent e);
}
