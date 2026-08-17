package org.jdesktop.observablecollections;

import java.util.List;

/**
 * A {@link List} that notifies listeners of changes to its contents.
 * This interface is returned by {@link ObservableCollections#observableList(List)}.
 *
 * @param <E> the element type
 */
public interface ObservableList<E> extends List<E> {

    /**
     * Adds a listener to be notified when this list changes.
     *
     * @param listener the listener to add
     */
    void addObservableListListener(ObservableListListener listener);

    /**
     * Removes a previously registered listener.
     *
     * @param listener the listener to remove
     */
    void removeObservableListListener(ObservableListListener listener);

    /**
     * Returns whether the list supports element property change observation.
     *
     * @return true if elements are observed for property changes
     */
    boolean supportsElementPropertyChanged();
}
