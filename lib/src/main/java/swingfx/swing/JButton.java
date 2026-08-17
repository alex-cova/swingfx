package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.Button;
import swingfx.swing.Icon;

/**
 * An implementation of a "push" button.
 */
public class JButton extends AbstractButton {

    private boolean defaultCapable = true;

    public JButton() {
        this(null, null);
    }

    public JButton(Icon icon) {
        this(null, icon);
    }

    public JButton(String text) {
        this(text, null);
    }

    public JButton(swingfx.swing.Action a) {
        this();
        setAction(a);
    }

    public JButton(String text, Icon icon) {
        super();
        if (text != null) setText(text);
        if (icon != null) setIcon(icon);
    }

    @Override
    protected Node createFxNode() {
        Button btn = new Button();
        btn.setOnAction(e -> {
            if (model != null) {
                model.setArmed(true);
                model.setPressed(true);
                model.setPressed(false);
                model.setArmed(false);
            }
        });
        return btn;
    }

    public boolean isDefaultCapable() {
        return defaultCapable;
    }

    public void setDefaultCapable(boolean defaultCapable) {
        this.defaultCapable = defaultCapable;
        if (fxNode instanceof Button btn) {
            btn.setDefaultButton(defaultCapable);
        }
    }

    public boolean isDefaultButton() {
        if (fxNode instanceof Button btn) {
            return btn.isDefaultButton();
        }
        return false;
    }

    @Override
    public String getUIClassID() {
        return "ButtonUI";
    }
}
