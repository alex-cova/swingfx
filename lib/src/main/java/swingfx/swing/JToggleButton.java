package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.ToggleButton;
import swingfx.swing.Icon;

/**
 * An implementation of a two-state button.
 */
public class JToggleButton extends AbstractButton {

    public JToggleButton() {
        this(null, null, false);
    }

    public JToggleButton(Icon icon) {
        this(null, icon, false);
    }

    public JToggleButton(Icon icon, boolean selected) {
        this(null, icon, selected);
    }

    public JToggleButton(String text) {
        this(text, null, false);
    }

    public JToggleButton(String text, boolean selected) {
        this(text, null, selected);
    }

    public JToggleButton(Action a) {
        this();
        setAction(a);
    }

    public JToggleButton(String text, Icon icon) {
        this(text, icon, false);
    }

    public JToggleButton(String text, Icon icon, boolean selected) {
        super();
        if (text != null) setText(text);
        if (icon != null) setIcon(icon);
        setSelected(selected);
    }

    @Override
    protected Node createFxNode() {
        ToggleButton tb = new ToggleButton();
        tb.selectedProperty().addListener((obs, oldV, newV) -> {
            if (model != null && model.isSelected() != newV) {
                model.setSelected(newV);
            }
        });
        return tb;
    }
}
