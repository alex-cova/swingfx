package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import swingfx.swing.Icon;

/**
 * An implementation of a check box -- an item that can be selected or deselected.
 */
public class JCheckBox extends JToggleButton {

    public JCheckBox() {
        this(null, null, false);
    }

    public JCheckBox(Icon icon) {
        this(null, icon, false);
    }

    public JCheckBox(Icon icon, boolean selected) {
        this(null, icon, selected);
    }

    public JCheckBox(String text) {
        this(text, null, false);
    }

    public JCheckBox(Action a) {
        this();
        setAction(a);
    }

    public JCheckBox(String text, boolean selected) {
        this(text, null, selected);
    }

    public JCheckBox(String text, Icon icon) {
        this(text, icon, false);
    }

    public JCheckBox(String text, Icon icon, boolean selected) {
        super(text, icon, selected);
    }

    @Override
    protected Node createFxNode() {
        CheckBox cb = new CheckBox();
        cb.selectedProperty().addListener((obs, oldV, newV) -> {
            if (model != null && model.isSelected() != newV) {
                model.setSelected(newV);
            }
        });
        return cb;
    }
}
