package swingfx.swing.plaf;

import swingfx.swing.JComboBox;
import swingfx.swing.JComponent;

/**
 * Pluggable look and feel interface for JComboBox.
 */
public abstract class ComboBoxUI extends ComponentUI {

    public Object getAccessibleChild(JComboBox<?> combo, int i) {
        return null;
    }
}
