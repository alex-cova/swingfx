package org.jdesktop.beansbinding;

/**
 * An abstract adapter class for receiving binding events.
 * The methods in this class are empty. This class exists as convenience
 * for creating listener objects.
 */
public abstract class AbstractBindingListener implements BindingListener {

    @Override
    public void syncFailed(Binding binding, Binding.SyncFailure failure) {}

    @Override
    public void synced(Binding binding) {}

    @Override
    public void sourceChanged(Binding binding, PropertyStateEvent event) {}

    @Override
    public void targetChanged(Binding binding, PropertyStateEvent event) {}

    @Override
    public void bindingBecameBound(Binding binding) {}

    @Override
    public void bindingBecameUnbound(Binding binding) {}
}
