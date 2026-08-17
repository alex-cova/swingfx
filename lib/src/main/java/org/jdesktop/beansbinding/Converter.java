package org.jdesktop.beansbinding;

/**
 * Abstract base class for converting values between source and target types
 * in a binding relationship.
 *
 * @param <SS> the source value type
 * @param <TV> the target value type
 */
public abstract class Converter<SS, TV> {

    /**
     * Converts a value from the source type to the target type.
     *
     * @param value the source value to convert
     * @return the converted target value
     */
    public abstract TV convertForward(SS value);

    /**
     * Converts a value from the target type back to the source type.
     *
     * @param value the target value to convert
     * @return the converted source value
     */
    public abstract SS convertReverse(TV value);
}
