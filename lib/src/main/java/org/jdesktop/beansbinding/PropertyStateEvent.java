package org.jdesktop.beansbinding;

import java.util.EventObject;

/**
 * An event indicating that the state of a {@link Property} has changed.
 * This includes whether the property is readable/writeable and whether
 * its value has changed.
 */
public class PropertyStateEvent extends EventObject {

    private final Property<?, ?> property;
    private final Object sourceObject;
    private final boolean valueChanged;
    private final Object oldValue;
    private final Object newValue;
    private final boolean readableChanged;
    private final boolean writeableChanged;

    /**
     * Constant indicating the value is unreadable.
     */
    public static final Object UNREADABLE = new Object() {
        @Override
        public String toString() {
            return "UNREADABLE";
        }
    };

    public PropertyStateEvent(Property<?, ?> property, Object sourceObject,
                              boolean valueChanged, Object oldValue, Object newValue,
                              boolean readableChanged, boolean writeableChanged) {
        super(property);
        this.property = property;
        this.sourceObject = sourceObject;
        this.valueChanged = valueChanged;
        this.oldValue = oldValue;
        this.newValue = newValue;
        this.readableChanged = readableChanged;
        this.writeableChanged = writeableChanged;
    }

    /**
     * Returns the property whose state has changed.
     */
    public Property<?, ?> getProperty() {
        return property;
    }

    /**
     * Returns the source object on which the property state changed.
     */
    public Object getSourceObject() {
        return sourceObject;
    }

    /**
     * Returns whether the value of the property has changed.
     */
    public boolean getValueChanged() {
        return valueChanged;
    }

    /**
     * Returns the old value of the property, or {@link #UNREADABLE} if the
     * property was not readable before the change.
     */
    public Object getOldValue() {
        return oldValue;
    }

    /**
     * Returns the new value of the property, or {@link #UNREADABLE} if the
     * property is not readable after the change.
     */
    public Object getNewValue() {
        return newValue;
    }

    /**
     * Returns whether the readable state of the property changed.
     */
    public boolean getReadableChanged() {
        return readableChanged;
    }

    /**
     * Returns whether the writeable state of the property changed.
     */
    public boolean getWriteableChanged() {
        return writeableChanged;
    }
}
