package swingfx.swing;

import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.Separator;
import javafx.scene.control.ToolBar;
import swingfx.awt.Component;
import swingfx.core.SwingFxToolkit;

/**
 * JToolBar provides a component that is useful for displaying commonly used Actions or controls.
 */
public class JToolBar extends JComponent implements SwingConstants {

    private int orientation = HORIZONTAL;
    private boolean floatable = false;
    private boolean rollover = true;
    private String name;

    public JToolBar() {
        this(HORIZONTAL);
    }

    public JToolBar(int orientation) {
        this(null, orientation);
    }

    public JToolBar(String name) {
        this(name, HORIZONTAL);
    }

    public JToolBar(String name, int orientation) {
        this.name = name;
        setOrientation(orientation);
    }

    @Override
    protected Node createFxNode() {
        ToolBar tb = new ToolBar();
        tb.setOrientation(orientation == VERTICAL ? Orientation.VERTICAL : Orientation.HORIZONTAL);
        return tb;
    }

    public JButton add(Action a) {
        JButton b = new JButton(a);
        add(b);
        return b;
    }

    @Override
    public Component add(Component comp) {
        super.add(comp);
        if (fxNode instanceof ToolBar tb && comp != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (!tb.getItems().contains(comp.getFxNode())) {
                    tb.getItems().add(comp.getFxNode());
                }
            });
        }
        return comp;
    }

    public void addSeparator() {
        if (fxNode instanceof ToolBar tb) {
            SwingFxToolkit.runOnFxThread(() -> tb.getItems().add(new Separator()));
        }
    }

    public int getOrientation() { return orientation; }
    public void setOrientation(int o) {
        this.orientation = o;
        if (fxNode instanceof ToolBar tb) {
            SwingFxToolkit.runOnFxThread(() ->
                    tb.setOrientation(o == VERTICAL ? Orientation.VERTICAL : Orientation.HORIZONTAL));
        }
        revalidate();
    }

    public boolean isFloatable() { return floatable; }
    public void setFloatable(boolean b) { this.floatable = b; }

    public boolean isRollover() { return rollover; }
    public void setRollover(boolean rollover) { this.rollover = rollover; }

    private boolean borderPainted = true;

    public boolean isBorderPainted() { return borderPainted; }
    public void setBorderPainted(boolean b) { this.borderPainted = b; }
}
