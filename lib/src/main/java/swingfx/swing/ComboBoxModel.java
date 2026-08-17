package swingfx.swing;

/**
 * A data model for a combo box.
 */
public interface ComboBoxModel<E> extends ListModel<E> {
    void setSelectedItem(Object anItem);
    Object getSelectedItem();
}
