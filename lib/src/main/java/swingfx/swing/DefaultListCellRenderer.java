package swingfx.swing;

import swingfx.awt.Color;
import swingfx.awt.Component;
import java.io.Serializable;

/**
 * Renders an item in a list.
 */
public class DefaultListCellRenderer extends JLabel implements ListCellRenderer<Object>, Serializable {

    public DefaultListCellRenderer() {
        setOpaque(true);
    }

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        if (isSelected) {
            setBackground(new Color(0, 120, 215));
            setForeground(Color.WHITE);
        } else {
            setBackground(list != null && list.getBackground() != null ? list.getBackground() : Color.WHITE);
            setForeground(list != null && list.getForeground() != null ? list.getForeground() : Color.BLACK);
        }
        setText(value == null ? "" : value.toString());
        return this;
    }
}
