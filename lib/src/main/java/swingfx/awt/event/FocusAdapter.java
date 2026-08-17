package swingfx.awt.event;

/**
 * An abstract adapter class for receiving keyboard focus events.
 */
public abstract class FocusAdapter implements FocusListener {
    @Override public void focusGained(FocusEvent e) {}
    @Override public void focusLost(FocusEvent e) {}
}
