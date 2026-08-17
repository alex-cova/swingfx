package swingfx.swing.tree;

import swingfx.awt.Component;
import swingfx.swing.JTree;

/**
 * Defines the requirements for an object that displays a tree node.
 */
public interface TreeCellRenderer {
    Component getTreeCellRendererComponent(JTree tree, Object value,
                                           boolean selected, boolean expanded,
                                           boolean leaf, int row, boolean hasFocus);
}
