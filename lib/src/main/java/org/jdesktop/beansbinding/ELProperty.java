package org.jdesktop.beansbinding;

import jakarta.el.BeanELResolver;
import jakarta.el.CompositeELResolver;
import jakarta.el.ELContext;
import jakarta.el.ELResolver;
import jakarta.el.ExpressionFactory;
import jakarta.el.StandardELContext;
import jakarta.el.ValueExpression;

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyChangeListener;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;

/**
 * A concrete {@link Property} implementation that uses Jakarta EL expressions
 * to compute property values from a source object.
 * <p>
 * Supports expressions like "${paginado.pagina > 1}" and composite expressions
 * like "${a.b} - ${c.d}".
 * <p>
 * EL properties are read-only; calling {@link #setValue} will throw
 * {@link UnsupportedOperationException}.
 *
 * @param <S> the type of the source object
 * @param <V> the type of the property value
 */
public class ELProperty<S, V> extends Property<S, V> {

    private final String expression;
    private PropertyChangeListener registeredPCL;
    private Object registeredSource;

    private ELProperty(String expression) {
        this.expression = expression;
    }

    /**
     * Factory method to create an ELProperty for the given EL expression.
     *
     * @param expression the EL expression (e.g., "${paginado.pagina > 1}")
     * @param <S>        the source type
     * @param <V>        the value type
     * @return a new ELProperty instance
     */
    public static <S, V> ELProperty<S, V> create(String expression) {
        return new ELProperty<>(expression);
    }

    @Override
    @SuppressWarnings("unchecked")
    public V getValue(S source) {
        if (source == null) {
            return null;
        }
        try {
            ExpressionFactory factory = ExpressionFactory.newInstance();
            ELContext context = createELContext(factory, source);

            // Determine expected type based on whether this is a composite expression
            boolean isComposite = isCompositeExpression(expression);
            Class<?> expectedType = isComposite ? String.class : Object.class;

            ValueExpression ve = factory.createValueExpression(context, expression, expectedType);
            return (V) ve.getValue(context);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public void setValue(S source, V value) {
        throw new UnsupportedOperationException(
                "ELProperty expressions are read-only: " + expression);
    }

    @Override
    public boolean isReadable(S source) {
        return source != null;
    }

    @Override
    public boolean isWriteable(S source) {
        return false;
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
     * Determines whether the expression is a composite expression
     * (contains multiple ${...} blocks or text mixed with ${...}).
     */
    private boolean isCompositeExpression(String expr) {
        int firstStart = expr.indexOf("${");
        if (firstStart < 0) {
            return false;
        }
        int firstEnd = expr.indexOf('}', firstStart);
        if (firstEnd < 0) {
            return false;
        }
        // Check if there's anything before the first ${, after the first }, or another ${
        if (firstStart > 0) {
            return true;
        }
        if (firstEnd < expr.length() - 1) {
            return true;
        }
        return false;
    }

    /**
     * Creates an ELContext with a custom resolver that exposes the source bean's
     * properties at the root level and uses BeanELResolver for nested access.
     */
    private ELContext createELContext(ExpressionFactory factory, Object source) {
        StandardELContext context = new StandardELContext(factory);

        // Add variables for each bean property of the source
        try {
            PropertyDescriptor[] descriptors = Introspector.getBeanInfo(
                    source.getClass(), Object.class).getPropertyDescriptors();
            for (PropertyDescriptor pd : descriptors) {
                if (pd.getReadMethod() != null) {
                    String name = pd.getName();
                    Object value = pd.getReadMethod().invoke(source);
                    ValueExpression ve = factory.createValueExpression(value, Object.class);
                    context.getVariableMapper().setVariable(name, ve);
                }
            }
        } catch (IntrospectionException | ReflectiveOperationException e) {
            // Ignore introspection errors
        }

        // Add BeanELResolver for nested property resolution
        context.addELResolver(new BeanELResolver());

        return context;
    }

    /**
     * Registers a PropertyChangeListener on the source bean that fires
     * PropertyStateEvents whenever any property changes (since any property
     * could affect the EL expression result).
     */
    private void registerPropertyChangeListener(Object source) {
        if (registeredPCL != null) {
            unregisterPropertyChangeListener();
        }
        PropertyChangeListener pcl = evt -> {
            PropertyStateEvent pse = new PropertyStateEvent(
                    this, source, true,
                    PropertyStateEvent.UNREADABLE, PropertyStateEvent.UNREADABLE,
                    false, false);
            firePropertyStateChange(pse);
        };
        try {
            Method addPCL = source.getClass().getMethod(
                    "addPropertyChangeListener", PropertyChangeListener.class);
            addPCL.invoke(source, pcl);
            registeredPCL = pcl;
            registeredSource = source;
        } catch (Exception e) {
            // Bean doesn't support PropertyChangeListener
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
        return expression;
    }
}
