package org.jdesktop.beansbinding;

/**
 * A listener for binding lifecycle and synchronization events.
 */
public interface BindingListener {

    /**
     * Called when a sync operation fails.
     */
    void syncFailed(Binding binding, Binding.SyncFailure failure);

    /**
     * Called when a sync operation succeeds.
     */
    void synced(Binding binding);

    /**
     * Called when the source property value changes.
     */
    void sourceChanged(Binding binding, PropertyStateEvent event);

    /**
     * Called when the target property value changes.
     */
    void targetChanged(Binding binding, PropertyStateEvent event);

    /**
     * Called when a binding becomes bound.
     */
    void bindingBecameBound(Binding binding);

    /**
     * Called when a binding becomes unbound.
     */
    void bindingBecameUnbound(Binding binding);
}
