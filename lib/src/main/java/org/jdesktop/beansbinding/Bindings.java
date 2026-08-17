package org.jdesktop.beansbinding;

/**
 * Factory class for creating binding instances.
 */
public class Bindings {

    private Bindings() {
        // Prevent instantiation
    }

    /**
     * Creates an {@link AutoBinding} with the given strategy and no name.
     *
     * @param strategy       the update strategy
     * @param source         the source object
     * @param sourceProperty the property to read from the source
     * @param target         the target object
     * @param targetProperty the property to write on the target
     * @param <SS>           the source object type
     * @param <SV>           the source value type
     * @param <TS>           the target object type
     * @param <TV>           the target value type
     * @return a new AutoBinding instance
     */
    public static <SS, SV, TS, TV> AutoBinding<SS, SV, TS, TV> createAutoBinding(
            AutoBinding.UpdateStrategy strategy,
            SS source, Property<SS, SV> sourceProperty,
            TS target, Property<TS, TV> targetProperty) {
        return new AutoBinding<>(strategy, source, sourceProperty, target, targetProperty, null);
    }

    /**
     * Creates an {@link AutoBinding} with the given strategy and name.
     *
     * @param strategy       the update strategy
     * @param source         the source object
     * @param sourceProperty the property to read from the source
     * @param target         the target object
     * @param targetProperty the property to write on the target
     * @param name           the binding name
     * @param <SS>           the source object type
     * @param <SV>           the source value type
     * @param <TS>           the target object type
     * @param <TV>           the target value type
     * @return a new AutoBinding instance
     */
    public static <SS, SV, TS, TV> AutoBinding<SS, SV, TS, TV> createAutoBinding(
            AutoBinding.UpdateStrategy strategy,
            SS source, Property<SS, SV> sourceProperty,
            TS target, Property<TS, TV> targetProperty,
            String name) {
        return new AutoBinding<>(strategy, source, sourceProperty, target, targetProperty, name);
    }
}
