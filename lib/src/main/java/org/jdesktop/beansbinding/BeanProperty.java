package org.jdesktop.beansbinding;

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyChangeListener;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;

/**
 * A concrete {@link Property} implementation that uses JavaBean reflection
 * to read and write properties on a source object.
 * <p>
 * Supports dot-separated property paths (e.g., "address.city") and
 * registers PropertyChangeListeners on beans that support them.
 *
 * @param <S> the type of the source object
 * @param <V> the type of the property value
 */
public class BeanProperty<S, V> extends Property<S, V> {

    private final String path;
    private PropertyChangeListener registeredPCL;
    private Object registeredSource;

    private BeanProperty(String path) {
        this.path = path;
    }

    /**
     * Factory method to create a BeanProperty for the given property path.
     *
     * @param path the property path (e.g., "text", "address.city",
     *             "text_ON_ACTION_OR_FOCUS_LOST")
     * @param <S>  the source type
     * @param <V>  the value type
     * @return a new BeanProperty instance
     */
    public static <S, V> BeanProperty<S, V> create(String path) {
        return new BeanProperty<>(path);
    }

    /**
     * Returns the property path segments by splitting on '.'.
     * Handles special suffixes like "_ON_ACTION_OR_FOCUS_LOST" by stripping them
     * from the first segment.
     */
    private String[] getSegments() {
        return path.split("\\.");
    }

    /**
     * Gets the base property name from a segment, stripping any special suffixes.
     */
    private String getBaseName(String segment) {
        int idx = segment.indexOf("_ON_");
        if (idx > 0) {
            return segment.substring(0, idx);
        }
        return segment;
    }

    /**
     * Finds a PropertyDescriptor for the given property name on the given class.
     */
    private PropertyDescriptor findDescriptor(Class<?> clazz, String propertyName) {
        try {
            PropertyDescriptor[] descriptors = Introspector.getBeanInfo(clazz, Object.class)
                    .getPropertyDescriptors();
            for (PropertyDescriptor pd : descriptors) {
                if (pd.getName().equals(propertyName)) {
                    return pd;
                }
            }
        } catch (IntrospectionException e) {
            // ignore
        }
        return null;
    }

    @Override
    @SuppressWarnings("unchecked")
    public V getValue(S source) {
        if (source == null) {
            return null;
        }
        Object current = source;
        String[] segments = getSegments();
        for (String segment : segments) {
            if (current == null) {
                return null;
            }
            String propName = getBaseName(segment);
            PropertyDescriptor pd = findDescriptor(current.getClass(), propName);
            if (pd == null || pd.getReadMethod() == null) {
                return null;
            }
            try {
                current = pd.getReadMethod().invoke(current);
            } catch (Exception e) {
                return null;
            }
        }
        return (V) current;
    }

    @Override
    public void setValue(S source, V value) {
        if (source == null) {
            return;
        }
        String[] segments = getSegments();
        Object current = source;

        // Navigate to the parent of the last segment
        for (int i = 0; i < segments.length - 1; i++) {
            if (current == null) {
                return;
            }
            String propName = getBaseName(segments[i]);
            PropertyDescriptor pd = findDescriptor(current.getClass(), propName);
            if (pd == null || pd.getReadMethod() == null) {
                return;
            }
            try {
                current = pd.getReadMethod().invoke(current);
            } catch (Exception e) {
                return;
            }
        }

        if (current == null) {
            return;
        }

        // Set the value on the last segment
        String lastProp = getBaseName(segments[segments.length - 1]);
        PropertyDescriptor pd = findDescriptor(current.getClass(), lastProp);
        if (pd != null && pd.getWriteMethod() != null) {
            try {
                Class<?> paramType = pd.getWriteMethod().getParameterTypes()[0];
                Object coerced = coerce(value, paramType);
                pd.getWriteMethod().invoke(current, coerced);
            } catch (Exception e) {
                throw new UnsupportedOperationException(
                        "Failed to set property '" + lastProp + "' on " + current.getClass().getName(), e);
            }
        }
    }

    /**
     * Performs basic type coercion to match the target property type.
     * Handles common conversions: Object->String, Number->primitive types, String->Number, etc.
     */
    private Object coerce(Object value, Class<?> targetType) {
        if (value == null) {
            // For primitives, return default value
            if (targetType == boolean.class) return false;
            if (targetType == int.class) return 0;
            if (targetType == long.class) return 0L;
            if (targetType == double.class) return 0.0;
            if (targetType == float.class) return 0.0f;
            return null;
        }

        // If already assignable, return as-is
        if (targetType.isInstance(value)) {
            return value;
        }

        // Primitive wrapper handling
        if (targetType == boolean.class || targetType == Boolean.class) {
            if (value instanceof Boolean b) return b;
            if (value instanceof String s) return Boolean.parseBoolean(s);
            return Boolean.FALSE;
        }

        if (targetType == String.class) {
            return value.toString();
        }

        if (targetType == int.class || targetType == Integer.class) {
            if (value instanceof Number n) return n.intValue();
            if (value instanceof String s) { try { return Integer.parseInt(s); } catch (Exception e) { return 0; } }
        }

        if (targetType == long.class || targetType == Long.class) {
            if (value instanceof Number n) return n.longValue();
            if (value instanceof String s) { try { return Long.parseLong(s); } catch (Exception e) { return 0L; } }
        }

        if (targetType == double.class || targetType == Double.class) {
            if (value instanceof Number n) return n.doubleValue();
            if (value instanceof String s) { try { return Double.parseDouble(s); } catch (Exception e) { return 0.0; } }
        }

        if (targetType == float.class || targetType == Float.class) {
            if (value instanceof Number n) return n.floatValue();
            if (value instanceof String s) { try { return Float.parseFloat(s); } catch (Exception e) { return 0.0f; } }
        }

        // No coercion possible — return as-is and hope for the best
        return value;
    }

    @Override
    public boolean isReadable(S source) {
        if (source == null) {
            return false;
        }
        Object current = source;
        String[] segments = getSegments();
        for (String segment : segments) {
            if (current == null) {
                return false;
            }
            String propName = getBaseName(segment);
            PropertyDescriptor pd = findDescriptor(current.getClass(), propName);
            if (pd == null || pd.getReadMethod() == null) {
                return false;
            }
            try {
                current = pd.getReadMethod().invoke(current);
            } catch (Exception e) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isWriteable(S source) {
        if (source == null) {
            return false;
        }
        Object current = source;
        String[] segments = getSegments();

        // Navigate to the parent of the last segment
        for (int i = 0; i < segments.length - 1; i++) {
            if (current == null) {
                return false;
            }
            String propName = getBaseName(segments[i]);
            PropertyDescriptor pd = findDescriptor(current.getClass(), propName);
            if (pd == null || pd.getReadMethod() == null) {
                return false;
            }
            try {
                current = pd.getReadMethod().invoke(current);
            } catch (Exception e) {
                return false;
            }
        }

        if (current == null) {
            return false;
        }

        String lastProp = getBaseName(segments[segments.length - 1]);
        PropertyDescriptor pd = findDescriptor(current.getClass(), lastProp);
        return pd != null && pd.getWriteMethod() != null;
    }

    @Override
    public void addPropertyStateListener(S source, PropertyStateListener listener) {
        super.addPropertyStateListener(source, listener);
        if (source != null && registeredSource != source) {
            registerPropertyChangeListener(source);
        }
    }

    @Override
    public void removePropertyStateListener(S source, PropertyStateListener listener) {
        super.removePropertyStateListener(source, listener);
        if (getPropertyStateListeners(source).length == 0 && registeredPCL != null) {
            unregisterPropertyChangeListener();
        }
    }

    /**
     * Registers a PropertyChangeListener on the source bean using reflection.
     */
    private void registerPropertyChangeListener(Object source) {
        if (registeredPCL != null) {
            unregisterPropertyChangeListener();
        }
        String firstProp = getBaseName(getSegments()[0]);
        PropertyChangeListener pcl = evt -> {
            if (firstProp.equals(evt.getPropertyName()) || evt.getPropertyName() == null) {
                PropertyStateEvent pse = new PropertyStateEvent(
                        this, source, true,
                        evt.getOldValue(), evt.getNewValue(),
                        false, false);
                firePropertyStateChange(pse);
            }
        };
        try {
            Method addPCL = source.getClass().getMethod("addPropertyChangeListener", PropertyChangeListener.class);
            addPCL.invoke(source, pcl);
            registeredPCL = pcl;
            registeredSource = source;
        } catch (Exception e) {
            // Bean doesn't support PropertyChangeListener - that's fine
        }
    }

    /**
     * Unregisters the PropertyChangeListener from the source bean.
     */
    private void unregisterPropertyChangeListener() {
        if (registeredPCL != null && registeredSource != null) {
            try {
                Method removePCL = registeredSource.getClass().getMethod(
                        "removePropertyChangeListener", PropertyChangeListener.class);
                removePCL.invoke(registeredSource, registeredPCL);
            } catch (Exception e) {
                // ignore
            }
            registeredPCL = null;
            registeredSource = null;
        }
    }

    @Override
    public String toString() {
        return path;
    }
}
