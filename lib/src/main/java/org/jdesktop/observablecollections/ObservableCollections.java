package org.jdesktop.observablecollections;

import java.util.List;

/**
 * Factory class for creating observable collections.
 * The primary usage is wrapping an existing {@link List} to make it observable.
 */
public final class ObservableCollections {

    private ObservableCollections() {
    }

    /**
     * Creates an {@link ObservableList} backed by the given list.
     * Modifications through the returned list will fire change notifications
     * to registered {@link ObservableListListener}s.
     *
     * @param <E>  the element type
     * @param list the backing list (may be empty or pre-populated)
     * @return an observable wrapper around the given list
     */
    public static <E> ObservableList<E> observableList(List<E> list) {
        return new ObservableListImpl<>(list);
    }
}
