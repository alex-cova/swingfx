package org.jdesktop.beansbinding;

import java.beans.PropertyChangeListener;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * The core binding class that connects a source property to a target property,
 * with optional conversion and validation.
 *
 * @param <SS> the type of the source object
 * @param <SV> the type of the source property value
 * @param <TS> the type of the target object
 * @param <TV> the type of the target property value
 */
public class Binding<SS, SV, TS, TV> {

    /**
     * Types of synchronization failures.
     */
    public enum SyncFailureType {
        VALIDATION_FAILED,
        CONVERSION_FAILED,
        SOURCE_UNREADABLE
    }

    /**
     * Represents a synchronization failure with its type and optional validation result.
     */
    public static class SyncFailure {
        private final SyncFailureType type;
        private final Validator.Result validationResult;

        public SyncFailure(SyncFailureType type, Validator.Result validationResult) {
            this.type = type;
            this.validationResult = validationResult;
        }

        public SyncFailureType getType() {
            return type;
        }

        public Validator.Result getValidationResult() {
            return validationResult;
        }
    }

    private SS source;
    private Property<SS, SV> sourceProperty;
    private TS target;
    private Property<TS, TV> targetProperty;
    private String name;
    private Converter<SV, TV> converter;
    private Validator<? super SV> validator;
    private SV sourceNullValue;
    private SV sourceUnreadableValue;
    private boolean bound = false;
    private final List<BindingListener> listeners = new CopyOnWriteArrayList<>();
    private PropertyChangeListener sourceListener;

    /**
     * Creates a new Binding.
     *
     * @param source         the source object
     * @param sourceProperty the property to read from the source
     * @param target         the target object
     * @param targetProperty the property to write on the target
     * @param name           an optional name for this binding
     */
    public Binding(SS source, Property<SS, SV> sourceProperty,
                   TS target, Property<TS, TV> targetProperty, String name) {
        this.source = source;
        this.sourceProperty = sourceProperty;
        this.target = target;
        this.targetProperty = targetProperty;
        this.name = name;
    }

    public SS getSource() {
        return source;
    }

    public Property<SS, SV> getSourceProperty() {
        return sourceProperty;
    }

    public TS getTarget() {
        return target;
    }

    public Property<TS, TV> getTargetProperty() {
        return targetProperty;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setConverter(Converter<SV, TV> converter) {
        this.converter = converter;
    }

    public Converter<SV, TV> getConverter() {
        return converter;
    }

    public void setValidator(Validator<? super SV> validator) {
        this.validator = validator;
    }

    public Validator<? super SV> getValidator() {
        return validator;
    }

    public void setSourceNullValue(SV value) {
        this.sourceNullValue = value;
    }

    public SV getSourceNullValue() {
        return sourceNullValue;
    }

    public void setSourceUnreadableValue(SV value) {
        this.sourceUnreadableValue = value;
    }

    public SV getSourceUnreadableValue() {
        return sourceUnreadableValue;
    }

    public boolean isBound() {
        return bound;
    }

    /**
     * Binds this binding: performs an initial sync from source to target and
     * registers a PropertyChangeListener on the source bean to detect changes.
     */
    public void bind() {
        if (bound) {
            return;
        }
        bound = true;

        // Register PCL on source bean for auto-sync
        registerSourceListener();

        // Initial sync
        refresh();

        // Notify listeners
        for (BindingListener listener : listeners) {
            listener.bindingBecameBound(this);
        }
    }

    /**
     * Unbinds this binding: removes the PropertyChangeListener and marks as unbound.
     */
    public void unbind() {
        if (!bound) {
            return;
        }
        bound = false;

        unregisterSourceListener();

        // Notify listeners
        for (BindingListener listener : listeners) {
            listener.bindingBecameUnbound(this);
        }
    }

    /**
     * Refreshes the binding by reading the source value and pushing it to the target.
     *
     * @return null on success, or a {@link SyncFailure} describing the failure
     */
    @SuppressWarnings("unchecked")
    public SyncFailure refresh() {
        SV sourceValue;

        // 1. Read source value
        if (!sourceProperty.isReadable(source)) {
            sourceValue = sourceUnreadableValue;
            if (sourceValue == null) {
                SyncFailure failure = new SyncFailure(SyncFailureType.SOURCE_UNREADABLE, null);
                notifySyncFailed(failure);
                return failure;
            }
        } else {
            sourceValue = sourceProperty.getValue(source);
        }

        // 2. Handle null source value
        if (sourceValue == null && sourceNullValue != null) {
            sourceValue = sourceNullValue;
        }

        // 3. Validate
        if (validator != null) {
            Validator.Result result = validator.validate(sourceValue);
            if (result != null) {
                SyncFailure failure = new SyncFailure(SyncFailureType.VALIDATION_FAILED, result);
                notifySyncFailed(failure);
                return failure;
            }
        }

        // 4. Convert
        TV targetValue;
        if (converter != null) {
            try {
                targetValue = converter.convertForward(sourceValue);
            } catch (Exception e) {
                SyncFailure failure = new SyncFailure(SyncFailureType.CONVERSION_FAILED, null);
                notifySyncFailed(failure);
                return failure;
            }
        } else {
            targetValue = (TV) sourceValue;
        }

        // 5. Write to target
        targetProperty.setValue(target, targetValue);

        // Notify success
        for (BindingListener listener : listeners) {
            listener.synced(this);
        }

        return null;
    }

    /**
     * Saves the target value back to the source (for READ_WRITE bindings).
     *
     * @return null on success, or a {@link SyncFailure} describing the failure
     */
    @SuppressWarnings("unchecked")
    public SyncFailure save() {
        TV targetValue = targetProperty.getValue(target);

        // Convert reverse
        SV sourceValue;
        if (converter != null) {
            try {
                sourceValue = converter.convertReverse(targetValue);
            } catch (Exception e) {
                SyncFailure failure = new SyncFailure(SyncFailureType.CONVERSION_FAILED, null);
                notifySyncFailed(failure);
                return failure;
            }
        } else {
            sourceValue = (SV) targetValue;
        }

        // Validate
        if (validator != null) {
            Validator.Result result = validator.validate(sourceValue);
            if (result != null) {
                SyncFailure failure = new SyncFailure(SyncFailureType.VALIDATION_FAILED, result);
                notifySyncFailed(failure);
                return failure;
            }
        }

        // Write to source
        sourceProperty.setValue(source, sourceValue);

        // Notify success
        for (BindingListener listener : listeners) {
            listener.synced(this);
        }

        return null;
    }

    public void addBindingListener(BindingListener listener) {
        if (listener != null) {
            listeners.add(listener);
        }
    }

    public void removeBindingListener(BindingListener listener) {
        if (listener != null) {
            listeners.remove(listener);
        }
    }

    /**
     * Registers a PropertyChangeListener on the source bean to detect property changes.
     */
    protected void registerSourceListener() {
        if (source == null) {
            return;
        }
        sourceListener = evt -> {
            PropertyStateEvent pse = new PropertyStateEvent(
                    sourceProperty, source, true,
                    evt.getOldValue(), evt.getNewValue(),
                    false, false);
            for (BindingListener listener : listeners) {
                listener.sourceChanged(this, pse);
            }
            refresh();
        };
        try {
            Method addPCL = source.getClass().getMethod(
                    "addPropertyChangeListener", PropertyChangeListener.class);
            addPCL.invoke(source, sourceListener);
        } catch (Exception e) {
            // Source doesn't support PropertyChangeListener
            sourceListener = null;
        }
    }

    /**
     * Unregisters the PropertyChangeListener from the source bean.
     */
    protected void unregisterSourceListener() {
        if (sourceListener != null && source != null) {
            try {
                Method removePCL = source.getClass().getMethod(
                        "removePropertyChangeListener", PropertyChangeListener.class);
                removePCL.invoke(source, sourceListener);
            } catch (Exception e) {
                // ignore
            }
            sourceListener = null;
        }
    }

    private void notifySyncFailed(SyncFailure failure) {
        for (BindingListener listener : listeners) {
            listener.syncFailed(this, failure);
        }
    }
}
