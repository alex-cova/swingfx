package swingfx.swing;

import swingfx.awt.FlowLayout;
import swingfx.awt.LayoutManager;
import swingfx.swing.plaf.PanelUI;

/**
 * JPanel is a generic lightweight container.
 */
public class JPanel extends JComponent {

    public JPanel(LayoutManager layout, boolean isDoubleBuffered) {
        setLayout(layout);
        setDoubleBuffered(isDoubleBuffered);
        setOpaque(true);
    }

    public JPanel(LayoutManager layout) {
        this(layout, true);
    }

    public JPanel(boolean isDoubleBuffered) {
        this(new FlowLayout(), isDoubleBuffered);
    }

    public JPanel() {
        this(true);
    }

    @Override
    public PanelUI getUI() {
        return (PanelUI) ui;
    }

    public void setUI(PanelUI ui) {
        super.setUI(ui);
    }

    @Override
    public String getUIClassID() {
        return "PanelUI";
    }
}
