package org.jdesktop.beansbinding;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Abstract base class representing a property that can be read from and written to
 * a source object. This is the foundation of the BeansBinding property system.
 *
 * @param <S> the type of the source object
 * @param <V> the type of the property value
 */
public abstract class Property<S, V> {

    private final List<PropertyStateListener> listeners = new CopyOnWriteArrayList<>();

    /**
     * Returns the value of this property for the given source object.
     *
     * @param source the source object from which to read the property value
     * @return the property value
     * @throws UnsupportedOperationException if the property is not readable
     */
    public abstract V getValue(S source);

    /**
     * Sets the value of this property on the given source object.
     *
     * @param source the source object on which to set the property value
     * @param value  the new value
     * @throws UnsupportedOperationException if the property is not writeable
     */
    public abstract void setValue(S source, V value);

    /**
     * Returns whether this property is readable for the given source object.
     *
     * @param source the source object
     * @return true if the property can be read
     */
    public abstract boolean isReadable(S source);

    /**
     * Returns whether this property is writeable for the given source object.
     *
     * @param source the source object
     * @return true if the property can be written
     */
    public abstract boolean isWriteable(S source);

    /**
     * Adds a {@link PropertyStateListener} to be notified when this property's
     * state changes on a source object.
     *
     * @param source   the source object to observe
     * @param listener the listener to add
     */
    public void addPropertyStateListener(S source, PropertyStateListener listener) {
        if (listener != null) {
            listeners.add(listener);
        }
    }

    /**
     * Removes a previously added {@link PropertyStateListener}.
     *
     * @param source   the source object
     * @param listener the listener to remove
     */
    public void removePropertyStateListener(S source, PropertyStateListener listener) {
        if (listener != null) {
            listeners.remove(listener);
        }
    }

    /**
     * Returns all registered property state listeners.
     *
     * @param source the source object
     * @return array of listeners
     */
    public PropertyStateListener[] getPropertyStateListeners(S source) {
        return listeners.toArray(new PropertyStateListener[0]);
    }

    /**
     * Fires a property state event to all registered listeners.
     *
     * @param event the event to fire
     */
    protected void firePropertyStateChange(PropertyStateEvent event) {
        for (PropertyStateListener listener : listeners) {
            listener.propertyStateChanged(event);
        }
    }
}
