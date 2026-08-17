package org.jdesktop.beansbinding;

import java.beans.PropertyChangeListener;
import java.lang.reflect.Method;

/**
 * An extension of {@link Binding} that adds an {@link UpdateStrategy} to control
 * when and how synchronization occurs between source and target.
 *
 * @param <SS> the type of the source object
 * @param <SV> the type of the source property value
 * @param <TS> the type of the target object
 * @param <TV> the type of the target property value
 */
public class AutoBinding<SS, SV, TS, TV> extends Binding<SS, SV, TS, TV> {

    /**
     * The update strategy for this binding.
     */
    public enum UpdateStrategy {
        /** Source changes are automatically pushed to the target. */
        READ,
        /** Source changes are pushed to target, and target changes are saved back to source. */
        READ_WRITE,
        /** Only an initial sync is performed; no listeners are registered. */
        READ_ONCE
    }

    private final UpdateStrategy strategy;
    private PropertyChangeListener targetListener;

    /**
     * Creates a new AutoBinding with the given strategy.
     *
     * @param strategy       the update strategy
     * @param source         the source object
     * @param sourceProperty the property to read from the source
     * @param target         the target object
     * @param targetProperty the property to write on the target
     * @param name           an optional name for this binding
     */
    public AutoBinding(UpdateStrategy strategy, SS source, Property<SS, SV> sourceProperty,
                       TS target, Property<TS, TV> targetProperty, String name) {
        super(source, sourceProperty, target, targetProperty, name);
        this.strategy = strategy;
    }

    /**
     * Returns the update strategy for this binding.
     */
    public UpdateStrategy getUpdateStrategy() {
        return strategy;
    }

    @Override
    public void bind() {
        if (isBound()) {
            return;
        }

        if (strategy == UpdateStrategy.READ_ONCE) {
            // For READ_ONCE, just do the initial sync without registering listeners
            // We need to mark as bound manually and do the refresh
            setBoundState(true);
            refresh();
            return;
        }

        // For READ and READ_WRITE, the parent class handles source listener registration
        super.bind();

        // For READ_WRITE, also register listener on target
        if (strategy == UpdateStrategy.READ_WRITE) {
            registerTargetListener();
        }
    }

    @Override
    public void unbind() {
        if (!isBound()) {
            return;
        }

        if (strategy == UpdateStrategy.READ_ONCE) {
            setBoundState(false);
            return;
        }

        unregisterTargetListener();
        super.unbind();
    }

    /**
     * Registers a PropertyChangeListener on the target bean to detect changes
     * that should be saved back to the source.
     */
    private void registerTargetListener() {
        Object target = getTarget();
        if (target == null) {
            return;
        }
        targetListener = evt -> {
            PropertyStateEvent pse = new PropertyStateEvent(
                    getTargetProperty(), target, true,
                    evt.getOldValue(), evt.getNewValue(),
                    false, false);
            save();
        };
        try {
            Method addPCL = target.getClass().getMethod(
                    "addPropertyChangeListener", PropertyChangeListener.class);
            addPCL.invoke(target, targetListener);
        } catch (Exception e) {
            // Target doesn't support PropertyChangeListener
            targetListener = null;
        }
    }

    /**
     * Unregisters the PropertyChangeListener from the target bean.
     */
    private void unregisterTargetListener() {
        Object target = getTarget();
        if (targetListener != null && target != null) {
            try {
                Method removePCL = target.getClass().getMethod(
                        "removePropertyChangeListener", PropertyChangeListener.class);
                removePCL.invoke(target, targetListener);
            } catch (Exception e) {
                // ignore
            }
            targetListener = null;
        }
    }

    /**
     * Sets the bound state directly (used by READ_ONCE strategy which
     * bypasses the parent's bind/unbind lifecycle).
     */
    private void setBoundState(boolean bound) {
        try {
            java.lang.reflect.Field f = Binding.class.getDeclaredField("bound");
            f.setAccessible(true);
            f.set(this, bound);
        } catch (Exception e) {
            // Should not happen
            throw new RuntimeException("Failed to set bound state", e);
        }
    }
}
