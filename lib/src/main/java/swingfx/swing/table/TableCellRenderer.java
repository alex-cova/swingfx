package swingfx.swing.table;

import swingfx.awt.Component;
import swingfx.swing.JTable;

/**
 * This interface defines the method required by any object that would like to be a renderer for cells in a JTable.
 */
public interface TableCellRenderer {
    Component getTableCellRendererComponent(JTable table, Object value,
                                            boolean isSelected, boolean hasFocus,
                                            int row, int column);
}
