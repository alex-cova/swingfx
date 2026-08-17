package swingfx.swing;

/**
 * A mutable data model for a combo box.
 */
public interface MutableComboBoxModel<E> extends ComboBoxModel<E> {
    void addElement(E item);
    void removeElement(Object obj);
    void insertElementAt(E item, int index);
    void removeElementAt(int index);
}
