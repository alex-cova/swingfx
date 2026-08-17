package swingfx.swing;

import swingfx.awt.Component;
import swingfx.swing.table.TableCellEditor;
import java.io.Serializable;

/**
 * The default editor for table and tree cells.
 */
public class DefaultCellEditor extends AbstractCellEditor implements TableCellEditor, Serializable {
    protected JTextField textField;
    protected JCheckBox checkBox;
    protected JComboBox<?> comboBox;
    private int clickCountToStart = 2;

    public DefaultCellEditor(JTextField textField) {
        this.textField = textField;
    }

    public DefaultCellEditor(JCheckBox checkBox) {
        this.checkBox = checkBox;
    }

    public DefaultCellEditor(JComboBox<?> comboBox) {
        this.comboBox = comboBox;
    }

    public Component getComponent() {
        if (textField != null) return textField;
        if (checkBox != null) return checkBox;
        return comboBox;
    }

    public void setClickCountToStart(int count) {
        this.clickCountToStart = count;
    }

    public int getClickCountToStart() {
        return clickCountToStart;
    }

    @Override
    public Object getCellEditorValue() {
        if (textField != null) return textField.getText();
        if (checkBox != null) return checkBox.isSelected();
        if (comboBox != null) return comboBox.getSelectedItem();
        return null;
    }

    @Override public boolean isCellEditable(Object anEvent) { return true; }
    @Override public boolean shouldSelectCell(Object anEvent) { return true; }
    @Override public boolean stopCellEditing() { return true; }
    @Override public void cancelCellEditing() {}

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        if (textField != null) {
            textField.setText(value != null ? value.toString() : "");
            return textField;
        }
        if (checkBox != null) {
            checkBox.setSelected(Boolean.TRUE.equals(value));
            return checkBox;
        }
        if (comboBox != null) {
            comboBox.setSelectedItem(value);
            return comboBox;
        }
        return null;
    }
}
