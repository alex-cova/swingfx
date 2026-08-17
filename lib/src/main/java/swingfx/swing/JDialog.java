package swingfx.swing;

import swingfx.awt.*;
import swingfx.core.SwingFxToolkit;

/**
 * The main class for creating a dialog window.
 */
public class JDialog extends Dialog implements WindowConstants, RootPaneContainer {

    protected JRootPane rootPane;
    private int defaultCloseOperation = HIDE_ON_CLOSE;

    public JDialog() {
        this((Frame) null, false);
    }

    public JDialog(Window owner) {
        this(owner, "", ModalityType.MODELESS);
    }

    public JDialog(Window owner, String title) {
        this(owner, title, ModalityType.MODELESS);
    }

    public JDialog(Window owner, ModalityType modalityType) {
        this(owner, "", modalityType);
    }

    public JDialog(Window owner, String title, ModalityType modalityType) {
        super(owner, title, modalityType);
        dialogInit();
    }

    public JDialog(Frame owner) {
        this(owner, false);
    }

    public JDialog(Frame owner, boolean modal) {
        this(owner, "", modal);
    }

    public JDialog(Frame owner, String title) {
        this(owner, title, false);
    }

    public JDialog(Frame owner, String title, boolean modal) {
        super(owner, title, modal);
        dialogInit();
    }

    public JDialog(Dialog owner, String title, boolean modal) {
        super(owner, title, modal);
        dialogInit();
    }

    protected void dialogInit() {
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
                }
            });
        }
    }
}
