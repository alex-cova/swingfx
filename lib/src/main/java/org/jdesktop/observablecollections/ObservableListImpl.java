package org.jdesktop.observablecollections;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Default implementation of {@link ObservableList} that wraps a backing list
 * and fires change events to registered listeners.
 *
 * @param <E> the element type
 */
class ObservableListImpl<E> implements ObservableList<E> {

    private final List<E> delegate;
    private final List<ObservableListListener> listeners = new CopyOnWriteArrayList<>();
    private final boolean supportsElementPropertyChanged;
    private final PropertyChangeListener elementPCL;

    ObservableListImpl(List<E> delegate) {
        this.delegate = delegate;
        this.supportsElementPropertyChanged = true;
        this.elementPCL = this::onElementPropertyChanged;
        // Register on existing elements
        for (E element : delegate) {
            registerElementListener(element);
        }
    }

    private void onElementPropertyChanged(PropertyChangeEvent evt) {
        Object source = evt.getSource();
        int index = delegate.indexOf(source);
        if (index >= 0) {
            fireElementPropertyChanged(index);
        }
    }

    private void registerElementListener(E element) {
        if (element == null) return;
        try {
            Method m = element.getClass().getMethod("addPropertyChangeListener", PropertyChangeListener.class);
            m.invoke(element, elementPCL);
        } catch (Exception ignored) {
            // Element doesn't support PropertyChangeListener
        }
    }

    private void unregisterElementListener(E element) {
        if (element == null) return;
        try {
            Method m = element.getClass().getMethod("removePropertyChangeListener", PropertyChangeListener.class);
            m.invoke(element, elementPCL);
        } catch (Exception ignored) {
        }
    }

    // ---- ObservableList interface ----

    @Override
    public void addObservableListListener(ObservableListListener listener) {
        if (listener != null) {
            listeners.add(listener);
        }
    }

    @Override
    public void removeObservableListListener(ObservableListListener listener) {
        if (listener != null) {
            listeners.remove(listener);
        }
    }

    @Override
    public boolean supportsElementPropertyChanged() {
        return supportsElementPropertyChanged;
    }

    // ---- Mutation methods that fire events ----

    @Override
    public boolean add(E e) {
        int index = delegate.size();
        boolean result = delegate.add(e);
        if (result) {
            registerElementListener(e);
            fireElementsAdded(index, 1);
        }
        return result;
    }

    @Override
    public void add(int index, E element) {
        delegate.add(index, element);
        registerElementListener(element);
        fireElementsAdded(index, 1);
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        int index = delegate.size();
        boolean result = delegate.addAll(c);
        if (result) {
            for (E e : c) {
                registerElementListener(e);
            }
            fireElementsAdded(index, c.size());
        }
        return result;
    }

    @Override
    public boolean addAll(int index, Collection<? extends E> c) {
        boolean result = delegate.addAll(index, c);
        if (result) {
            for (E e : c) {
                registerElementListener(e);
            }
            fireElementsAdded(index, c.size());
        }
        return result;
    }

    @Override
    public E set(int index, E element) {
        E old = delegate.set(index, element);
        unregisterElementListener(old);
        registerElementListener(element);
        fireElementReplaced(index, old);
        return old;
    }

    @Override
    public E remove(int index) {
        E old = delegate.remove(index);
        unregisterElementListener(old);
        fireElementsRemoved(index, Collections.singletonList(old));
        return old;
    }

    @Override
    public boolean remove(Object o) {
        int index = delegate.indexOf(o);
        if (index >= 0) {
            remove(index);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        Iterator<E> it = delegate.iterator();
        int index = 0;
        while (it.hasNext()) {
            E element = it.next();
            if (c.contains(element)) {
                it.remove();
                unregisterElementListener(element);
                fireElementsRemoved(index, Collections.singletonList(element));
                modified = true;
            } else {
                index++;
            }
        }
        return modified;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        Iterator<E> it = delegate.iterator();
        int index = 0;
        while (it.hasNext()) {
            E element = it.next();
            if (!c.contains(element)) {
                it.remove();
                unregisterElementListener(element);
                fireElementsRemoved(index, Collections.singletonList(element));
                modified = true;
            } else {
                index++;
            }
        }
        return modified;
    }

    @Override
    public void clear() {
        if (delegate.isEmpty()) return;
        List<E> old = new ArrayList<>(delegate);
        for (E e : old) {
            unregisterElementListener(e);
        }
        delegate.clear();
        fireElementsRemoved(0, old);
    }

    // ---- Delegated read-only methods ----

    @Override
    public int size() {
        return delegate.size();
    }

    @Override
    public boolean isEmpty() {
        return delegate.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return delegate.contains(o);
    }

    @Override
    public Iterator<E> iterator() {
        // Return a simple iterator that doesn't support remove with notifications.
        // For full correctness, wrap in a notifying iterator — but for the typical
        // BeansBinding usage pattern (clear + addAll), this is sufficient.
        return new Iterator<E>() {
            private final Iterator<E> it = delegate.iterator();
            @Override public boolean hasNext() { return it.hasNext(); }
            @Override public E next() { return it.next(); }
        };
    }

    @Override
    public Object[] toArray() {
        return delegate.toArray();
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return delegate.toArray(a);
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return delegate.containsAll(c);
    }

    @Override
    public E get(int index) {
        return delegate.get(index);
    }

    @Override
    public int indexOf(Object o) {
        return delegate.indexOf(o);
    }

    @Override
    public int lastIndexOf(Object o) {
        return delegate.lastIndexOf(o);
    }

    @Override
    public ListIterator<E> listIterator() {
        return delegate.listIterator();
    }

    @Override
    public ListIterator<E> listIterator(int index) {
        return delegate.listIterator(index);
    }

    @Override
    public List<E> subList(int fromIndex, int toIndex) {
        return delegate.subList(fromIndex, toIndex);
    }

    // ---- Event firing ----

    private void fireElementsAdded(int index, int length) {
        for (ObservableListListener listener : listeners) {
            listener.listElementsAdded(this, index, length);
        }
    }

    private void fireElementsRemoved(int index, List oldElements) {
        for (ObservableListListener listener : listeners) {
            listener.listElementsRemoved(this, index, oldElements);
        }
    }

    private void fireElementReplaced(int index, Object oldElement) {
        for (ObservableListListener listener : listeners) {
            listener.listElementReplaced(this, index, oldElement);
        }
    }

    private void fireElementPropertyChanged(int index) {
        for (ObservableListListener listener : listeners) {
            listener.listElementPropertyChanged(this, index);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        return delegate.equals(o);
    }

    @Override
    public int hashCode() {
        return delegate.hashCode();
    }

    @Override
    public String toString() {
        return delegate.toString();
    }
}
