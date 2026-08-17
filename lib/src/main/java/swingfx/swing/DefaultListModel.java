package swingfx.swing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

/**
 * This class loosely implements the java.util.Vector API, in that it implements the 1.1.x version of Vector,
 * provides no support for Serialization, and throws ArrayIndexOutOfBoundsException where Vector would.
 */
public class DefaultListModel<E> extends AbstractListModel<E> {
    private final List<E> delegate = new ArrayList<>();

    @Override
    public int getSize() {
        return delegate.size();
    }

    @Override
    public E getElementAt(int index) {
        return delegate.get(index);
    }

    public void addElement(E element) {
        int index = delegate.size();
        delegate.add(element);
        fireIntervalAdded(this, index, index);
    }

    public boolean removeElement(Object obj) {
        int index = delegate.indexOf(obj);
        boolean rv = delegate.remove(obj);
        if (index >= 0) {
            fireIntervalRemoved(this, index, index);
        }
        return rv;
    }

    public void removeAllElements() {
        int index1 = delegate.size() - 1;
        delegate.clear();
        if (index1 >= 0) {
            fireIntervalRemoved(this, 0, index1);
        }
    }

    public void add(int index, E element) {
        delegate.add(index, element);
        fireIntervalAdded(this, index, index);
    }

    public E remove(int index) {
        E rv = delegate.remove(index);
        fireIntervalRemoved(this, index, index);
        return rv;
    }

    public E get(int index) {
        return delegate.get(index);
    }

    public E set(int index, E element) {
        E rv = delegate.set(index, element);
        fireContentsChanged(this, index, index);
        return rv;
    }

    public void clear() {
        removeAllElements();
    }

    public boolean contains(Object elem) {
        return delegate.contains(elem);
    }

    public int indexOf(Object elem) {
        return delegate.indexOf(elem);
    }

    public int lastIndexOf(Object elem) {
        return delegate.lastIndexOf(elem);
    }

    public boolean isEmpty() {
        return delegate.isEmpty();
    }

    public Enumeration<E> elements() {
        return Collections.enumeration(delegate);
    }

    public Object[] toArray() {
        return delegate.toArray();
    }
}
