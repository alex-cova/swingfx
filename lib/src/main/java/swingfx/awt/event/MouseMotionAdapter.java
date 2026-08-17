package swingfx.awt.event;

/**
 * An abstract adapter class for receiving mouse motion events.
 */
public abstract class MouseMotionAdapter implements MouseMotionListener {
    @Override public void mouseDragged(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {}
}
