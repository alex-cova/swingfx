package swingfx.swing;

import javafx.stage.StageStyle;
import swingfx.awt.BorderLayout;
import swingfx.awt.Component;
import swingfx.awt.Container;
import swingfx.awt.Frame;
import swingfx.awt.Window;
import swingfx.core.SwingFxToolkit;

/**
 * A JWindow is a container that can be displayed anywhere on the user's desktop with no window border/title.
 */
public class JWindow extends Window {

    protected JRootPane rootPane;

    public JWindow() {
        this((Frame) null);
    }

    public JWindow(Frame owner) {
        super(owner);
        windowInit();
    }

    public JWindow(Window owner) {
        super(owner);
        windowInit();
    }

    protected void windowInit() {
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> stage.initStyle(StageStyle.UNDECORATED));
        }
        setLayout(new BorderLayout());
        setRootPane(createRootPane());
    }

    protected JRootPane createRootPane() {
        return new JRootPane();
    }

    public JRootPane getRootPane() {
        return rootPane;
    }

    public void setRootPane(JRootPane root) {
        if (rootPane != null) {
            remove(rootPane);
        }
        this.rootPane = root;
        if (rootPane != null) {
            add(rootPane, BorderLayout.CENTER);
        }
    }

    public Container getContentPane() {
        return getRootPane().getContentPane();
    }

    public void setContentPane(Container contentPane) {
        getRootPane().setContentPane(contentPane);
    }

    public JLayeredPane getLayeredPane() {
        return getRootPane().getLayeredPane();
    }

    public void setLayeredPane(JLayeredPane layeredPane) {
        getRootPane().setLayeredPane(layeredPane);
    }

    public Component getGlassPane() {
        return getRootPane().getGlassPane();
    }

    public void setGlassPane(Component glassPane) {
        getRootPane().setGlassPane(glassPane);
    }
}
