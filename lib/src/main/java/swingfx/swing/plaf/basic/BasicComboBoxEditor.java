package swingfx.swing.plaf.basic;

import swingfx.awt.Component;
import swingfx.awt.event.ActionListener;
import swingfx.swing.ComboBoxEditor;
import swingfx.swing.JTextField;

/**
 * The default editor for editable combo boxes.
 */
public class BasicComboBoxEditor implements ComboBoxEditor {

    protected JTextField editor;

    public BasicComboBoxEditor() {
        editor = createEditorComponent();
    }

    protected JTextField createEditorComponent() {
        JTextField tf = new JTextField();
        return tf;
    }

    @Override
    public Component getEditorComponent() {
        return editor;
    }

    @Override
    public void setItem(Object anObject) {
        if (anObject != null) {
            editor.setText(anObject.toString());
        } else {
            editor.setText("");
        }
    }

    @Override
    public Object getItem() {
        return editor.getText();
    }

    @Override
    public void selectAll() {
        editor.selectAll();
    }

    @Override
    public void addActionListener(ActionListener l) {
        editor.addActionListener(l);
    }

    @Override
    public void removeActionListener(ActionListener l) {
        editor.removeActionListener(l);
    }

    /**
     * A subclass of BasicComboBoxEditor that implements UIResource.
     */
    public static class UIResource extends BasicComboBoxEditor implements swingfx.swing.plaf.UIResource {
    }
}
