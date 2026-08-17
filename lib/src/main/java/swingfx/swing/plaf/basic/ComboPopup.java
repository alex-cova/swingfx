package swingfx.swing.plaf.basic;

import swingfx.awt.event.KeyListener;
import swingfx.awt.event.MouseListener;
import swingfx.awt.event.MouseMotionListener;
import swingfx.swing.JList;

/**
 * The interface which defines the methods required for the implementation of the popup
 * portion of a combo box.
 */
public interface ComboPopup {
    void show();
    void hide();
    boolean isVisible();
    JList<?> getList();
    MouseListener getMouseListener();
    MouseMotionListener getMouseMotionListener();
    KeyListener getKeyListener();
    void uninstallingUI();
}
