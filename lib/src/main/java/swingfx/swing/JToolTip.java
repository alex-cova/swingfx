package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.Label;
import swingfx.core.SwingFxToolkit;

/**
 * Used to display a 'Tip' for a Component.
 */
public class JToolTip extends JComponent {
    private String tipText;
    private JComponent component;

    public JToolTip() {
        super();
    }

    @Override
    protected Node createFxNode() {
        return new Label();
    }

    public void setTipText(String tipText) {
        String old = this.tipText;
        this.tipText = tipText;
        changeSupport.firePropertyChange("tiptext", old, tipText);
        if (fxNode instanceof Label lbl) {
            SwingFxToolkit.runOnFxThread(() -> lbl.setText(tipText));
        }
    }

    public String getTipText() {
        return tipText;
    }

    public void setComponent(JComponent c) {
        this.component = c;
    }

    public JComponent getComponent() {
        return component;
    }
}
