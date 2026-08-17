package swingfx.swing.tree;

import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.swing.JLabel;
import swingfx.swing.JTree;
import java.io.Serializable;

/**
 * Displays an entry in a tree.
 */
public class DefaultTreeCellRenderer extends JLabel implements TreeCellRenderer, Serializable {

    public DefaultTreeCellRenderer() {
        setOpaque(true);
    }

    @Override
    public Component getTreeCellRendererComponent(JTree tree, Object value, boolean selected, boolean expanded, boolean leaf, int row, boolean hasFocus) {
        if (selected) {
            setBackground(new Color(0, 120, 215));
            setForeground(Color.WHITE);
        } else {
            setBackground(tree != null && tree.getBackground() != null ? tree.getBackground() : Color.WHITE);
            setForeground(tree != null && tree.getForeground() != null ? tree.getForeground() : Color.BLACK);
        }
        setText(value != null ? value.toString() : "");
        return this;
    }
}
