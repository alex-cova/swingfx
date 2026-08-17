package swingfx.swing;

import javafx.application.Platform;
import swingfx.awt.BorderLayout;
import swingfx.awt.Component;
import swingfx.awt.Container;
import swingfx.awt.Dimension;
import swingfx.awt.Frame;
import swingfx.core.SwingFxToolkit;

/**
 * An extended version of java.awt.Frame that adds support for the JFC/Swing component architecture.
 */
public class JFrame extends Frame implements WindowConstants, RootPaneContainer {

    protected JRootPane rootPane;
    private int defaultCloseOperation = HIDE_ON_CLOSE;

    public JFrame() {
        this("");
    }

    public JFrame(String title) {
        super(title);
        frameInit();
    }

    protected void frameInit() {
        setLayout(new BorderLayout());
        setRootPane(createRootPane());
        setDefaultCloseOperation(HIDE_ON_CLOSE);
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

    public JMenuBar getJMenuBar() {
        return getRootPane().getJMenuBar();
    }

    public void setJMenuBar(JMenuBar menubar) {
        getRootPane().setJMenuBar(menubar);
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

    public int getDefaultCloseOperation() {
        return defaultCloseOperation;
    }

    public void setDefaultCloseOperation(int operation) {
        this.defaultCloseOperation = operation;
    }

    @Override
    protected void setupWindowEvents() {
        super.setupWindowEvents();
        if (stage != null) {
            stage.setOnCloseRequest(e -> {
                switch (defaultCloseOperation) {
                    case DO_NOTHING_ON_CLOSE -> e.consume();
                    case HIDE_ON_CLOSE -> setVisible(false);
                    case DISPOSE_ON_CLOSE -> dispose();
                    case EXIT_ON_CLOSE -> {
                        dispose();
                        Platform.exit();
                        System.exit(0);
                    }
                }
            });
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return rootPane != null ? rootPane.getPreferredSize() : super.getPreferredSize();
    }
}
