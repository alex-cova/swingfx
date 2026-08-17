package swingfx.swing.event;

import swingfx.awt.event.MouseEvent;

/**
 * An empty implementation of the MouseInputListener interface.
 */
public abstract class MouseInputAdapter implements MouseInputListener {
    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseDragged(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {}
}
