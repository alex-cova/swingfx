package swingfx.swing;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

/**
 * This class is used to create a multiple-exclusion scope for a set of buttons.
 */
public class ButtonGroup implements Serializable {
    protected List<AbstractButton> buttons = new ArrayList<>();
    private ButtonModel selection = null;

    public ButtonGroup() {}

    public void add(AbstractButton b) {
        if (b == null) return;
        buttons.add(b);
        if (b.isSelected()) {
            if (selection == null) {
                selection = b.getModel();
            } else {
                b.setSelected(false);
            }
        }
        b.getModel().setGroup(this);
    }

    public void remove(AbstractButton b) {
        if (b == null) return;
        buttons.remove(b);
        if (b.getModel() == selection) {
            selection = null;
        }
        b.getModel().setGroup(null);
    }

    public void clearSelection() {
        if (selection != null) {
            ButtonModel old = selection;
            selection = null;
            old.setSelected(false);
        }
    }

    public Enumeration<AbstractButton> getElements() {
        return Collections.enumeration(buttons);
    }

    public ButtonModel getSelection() {
        return selection;
    }

    public void setSelected(ButtonModel m, boolean b) {
        if (b && m != null && m != selection) {
            ButtonModel oldSelection = selection;
            selection = m;
            if (oldSelection != null) {
                oldSelection.setSelected(false);
            }
            m.setSelected(true);
        } else if (!b && m != null && m == selection) {
            selection = null;
            m.setSelected(false);
        }
    }

    public boolean isSelected(ButtonModel m) {
        return m == selection;
    }

    public int getButtonCount() {
        return buttons.size();
    }
}
