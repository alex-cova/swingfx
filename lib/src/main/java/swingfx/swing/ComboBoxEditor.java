package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.event.ActionListener;

/**
 * The editor component used for JComboBox components.
 */
public interface ComboBoxEditor {
    Component getEditorComponent();
    void setItem(Object anObject);
    Object getItem();
    void selectAll();
    void addActionListener(ActionListener l);
    void removeActionListener(ActionListener l);
}
