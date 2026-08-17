package swingfx.awt.event;

/**
 * An abstract adapter class for receiving window events.
 */
public abstract class WindowAdapter implements WindowListener, WindowStateListener {
    @Override public void windowOpened(WindowEvent e) {}
    @Override public void windowClosing(WindowEvent e) {}
    @Override public void windowClosed(WindowEvent e) {}
    @Override public void windowIconified(WindowEvent e) {}
    @Override public void windowDeiconified(WindowEvent e) {}
    @Override public void windowActivated(WindowEvent e) {}
    @Override public void windowDeactivated(WindowEvent e) {}
    @Override public void windowStateChanged(WindowEvent e) {}
}
