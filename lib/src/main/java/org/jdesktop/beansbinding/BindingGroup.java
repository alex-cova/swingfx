package org.jdesktop.beansbinding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages a group of bindings, allowing them to be bound and unbound together.
 * Also supports adding listeners that are automatically applied to all bindings
 * in the group.
 */
@SuppressWarnings("rawtypes")
public class BindingGroup {

    private final List<Binding> bindings = new ArrayList<>();
    private final List<BindingListener> listeners = new ArrayList<>();
    private boolean bound = false;

    /**
     * Adds a binding to this group. If the group is already bound,
     * the binding will be bound immediately.
     *
     * @param binding the binding to add
     */
    public void addBinding(Binding binding) {
        bindings.add(binding);
        if (bound) {
            for (BindingListener l : listeners) {
                binding.addBindingListener(l);
            }
            binding.bind();
        }
    }

    /**
     * Returns an unmodifiable list of all bindings in this group.
     */
    public List<Binding> getBindings() {
        return Collections.unmodifiableList(bindings);
    }

    /**
     * Removes a binding from this group and unbinds it.
     *
     * @param binding the binding to remove
     */
    public void removeBinding(Binding binding) {
        binding.unbind();
        bindings.remove(binding);
    }

    /**
     * Adds a listener that will be notified of events on all bindings in this group.
     *
     * @param listener the listener to add
     */
    public void addBindingListener(BindingListener listener) {
        listeners.add(listener);
        for (Binding b : bindings) {
            b.addBindingListener(listener);
        }
    }

    /**
     * Removes a listener from all bindings in this group.
     *
     * @param listener the listener to remove
     */
    public void removeBindingListener(BindingListener listener) {
        listeners.remove(listener);
        for (Binding b : bindings) {
            b.removeBindingListener(listener);
        }
    }

    /**
     * Binds all bindings in this group. Listeners are applied to each binding
     * before it is bound.
     */
    public void bind() {
        bound = true;
        for (Binding b : bindings) {
            for (BindingListener l : listeners) {
                b.addBindingListener(l);
            }
            b.bind();
        }
    }

    /**
     * Unbinds all bindings in this group.
     */
    public void unbind() {
        bound = false;
        for (Binding b : bindings) {
            b.unbind();
        }
    }
}
