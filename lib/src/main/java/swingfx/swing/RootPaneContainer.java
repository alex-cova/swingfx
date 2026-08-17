package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.Container;

/**
 * This interface is implemented by components that have a single JRootPane child:
 * JDialog, JFrame, JWindow, JApplet, JInternalFrame.
 */
public interface RootPaneContainer {

    JRootPane getRootPane();

    void setContentPane(Container contentPane);

    Container getContentPane();

    void setLayeredPane(JLayeredPane layeredPane);

    JLayeredPane getLayeredPane();

    void setGlassPane(Component glassPane);

    Component getGlassPane();
}
