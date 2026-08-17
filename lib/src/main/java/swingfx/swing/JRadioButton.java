package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.RadioButton;
import swingfx.swing.Icon;

/**
 * An implementation of a radio button -- an item that can be selected or deselected.
 */
public class JRadioButton extends JToggleButton {

    public JRadioButton() {
        this(null, null, false);
    }

    public JRadioButton(Icon icon) {
        this(null, icon, false);
    }

    public JRadioButton(Icon icon, boolean selected) {
        this(null, icon, selected);
    }

    public JRadioButton(String text) {
        this(text, null, false);
    }

    public JRadioButton(Action a) {
        this();
        setAction(a);
    }

    public JRadioButton(String text, boolean selected) {
        this(text, null, selected);
    }

    public JRadioButton(String text, Icon icon) {
        this(text, icon, false);
    }

    public JRadioButton(String text, Icon icon, boolean selected) {
        super(text, icon, selected);
    }

    @Override
    protected Node createFxNode() {
        RadioButton rb = new RadioButton();
        rb.selectedProperty().addListener((obs, oldV, newV) -> {
            if (model != null && model.isSelected() != newV) {
                model.setSelected(newV);
            }
        });
        return rb;
    }
}
