package org.jdesktop.observablecollections;

/**
 * Listener interface for receiving notifications about changes to an {@link ObservableList}.
 */
public interface ObservableListListener {

    /**
     * Called after one or more elements have been added to the list.
     *
     * @param list  the list that changed
     * @param index the starting index of the added elements
     * @param length the number of elements added
     */
    void listElementsAdded(ObservableList list, int index, int length);

    /**
     * Called after one or more elements have been removed from the list.
     *
     * @param list    the list that changed
     * @param index   the starting index from which elements were removed
     * @param oldElements the elements that were removed
     */
    void listElementsRemoved(ObservableList list, int index, java.util.List oldElements);

    /**
     * Called when an element in the list has been replaced (via {@code set()}).
     *
     * @param list  the list that changed
     * @param index the index of the replaced element
     * @param oldElement the previous element at the index
     */
    void listElementReplaced(ObservableList list, int index, Object oldElement);

    /**
     * Called when a property of an element in the list has changed.
     * This is only called if the list supports element property observation.
     *
     * @param list  the list that changed
     * @param index the index of the element whose property changed
     */
    void listElementPropertyChanged(ObservableList list, int index);
}
