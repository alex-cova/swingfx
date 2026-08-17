package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving "interesting" mouse events (press, release, click, enter, exit).
 */
public interface MouseListener extends EventListener {
    void mouseClicked(MouseEvent e);
    void mousePressed(MouseEvent e);
    void mouseReleased(MouseEvent e);
    void mouseEntered(MouseEvent e);
    void mouseExited(MouseEvent e);
}
