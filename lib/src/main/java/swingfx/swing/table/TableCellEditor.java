package swingfx.swing.table;

import swingfx.awt.Component;
import swingfx.swing.CellEditor;
import swingfx.swing.JTable;

/**
 * This interface defines the method any object that would like to be an editor of values for components such as JTable.
 */
public interface TableCellEditor extends CellEditor {
    Component getTableCellEditorComponent(JTable table, Object value,
                                          boolean isSelected,
                                          int row, int column);
}
