package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.event.KeyEvent;
import swingfx.awt.event.MouseEvent;

/**
 * Any component that can be placed into a menu should implement this interface.
 */
public interface MenuElement {
    void processMouseEvent(MouseEvent event, MenuElement[] path, Object manager);
    void processKeyEvent(KeyEvent event, MenuElement[] path, Object manager);
    void menuSelectionChanged(boolean isIncluded);
    MenuElement[] getSubElements();
    Component getComponent();
}
