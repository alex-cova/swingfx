package swingfx.swing;

import swingfx.awt.BorderLayout;
import swingfx.awt.Component;
import swingfx.awt.Container;

/**
 * A lightweight container used behind the scenes by JFrame, JDialog, JWindow, JApplet, and JInternalFrame.
 */
public class JRootPane extends JComponent {
    public static final int NONE = 0;
    public static final int FRAME = 1;
    public static final int PLAIN_DIALOG = 2;
    public static final int INFORMATION_DIALOG = 3;
    public static final int ERROR_DIALOG = 4;
    public static final int COLOR_CHOOSER_DIALOG = 5;
    public static final int FILE_CHOOSER_DIALOG = 6;
    public static final int QUESTION_DIALOG = 7;
    public static final int WARNING_DIALOG = 8;

    protected JMenuBar menuBar;
    protected Container contentPane;
    protected JLayeredPane layeredPane;
    protected Component glassPane;
    protected JButton defaultButton;
    private final JPanel mainPanel;

    public JRootPane() {
        super();
        setLayout(new BorderLayout());

        layeredPane = new JLayeredPane();
        mainPanel = new JPanel(new BorderLayout());
        contentPane = new JPanel(new BorderLayout());
        mainPanel.add(contentPane, BorderLayout.CENTER);

        super.add(mainPanel, BorderLayout.CENTER);
    }

    public Container getContentPane() {
        return contentPane;
    }

    public void setContentPane(Container content) {
        if (content == null) throw new IllegalArgumentException("contentPane cannot be null");
        if (contentPane != null) {
            mainPanel.remove(contentPane);
        }
        this.contentPane = content;
        mainPanel.add(content, BorderLayout.CENTER);
        revalidate();
    }

    public JMenuBar getJMenuBar() {
        return menuBar;
    }

    public void setJMenuBar(JMenuBar menu) {
        if (menuBar != null) {
            mainPanel.remove(menuBar);
        }
        this.menuBar = menu;
        if (menu != null) {
            mainPanel.add(menu, BorderLayout.NORTH);
        }
        revalidate();
    }

    public JLayeredPane getLayeredPane() {
        return layeredPane;
    }

    public void setLayeredPane(JLayeredPane layered) {
        this.layeredPane = layered;
    }

    public Component getGlassPane() {
        return glassPane;
    }

    public void setGlassPane(Component glass) {
        this.glassPane = glass;
    }

    public JButton getDefaultButton() {
        return defaultButton;
    }

    public void setDefaultButton(JButton defaultButton) {
        JButton old = this.defaultButton;
        if (old != defaultButton) {
            this.defaultButton = defaultButton;
            if (old != null) old.repaint();
            if (defaultButton != null) defaultButton.repaint();
        }
    }

    @Override
    public boolean isValidateRoot() {
        return true;
    }

    @Override
    public String getUIClassID() {
        return "RootPaneUI";
    }
}
