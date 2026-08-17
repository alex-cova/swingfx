package swingfx.swing;

import swingfx.awt.Component;

/**
 * Identifies components that can be used as "rubber stamps" to paint the cells in a JList.
 */
public interface ListCellRenderer<E> {
    Component getListCellRendererComponent(
            JList<? extends E> list,
            E value,
            int index,
            boolean isSelected,
            boolean cellHasFocus);
}
