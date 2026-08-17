package org.jdesktop.beansbinding;

/**
 * Abstract base class for validating values before they are committed
 * in a binding relationship.
 *
 * @param <T> the type of value to validate
 */
public abstract class Validator<T> {

    /**
     * Validates the given value.
     *
     * @param value the value to validate
     * @return null if validation passes, or a {@link Result} describing the failure
     */
    public abstract Result validate(T value);

    /**
     * Represents the result of a failed validation.
     */
    public static class Result {
        private final Object errorCode;
        private final String description;

        /**
         * Creates a new validation result.
         *
         * @param errorCode   an application-specific error code
         * @param description a human-readable description of the validation failure
         */
        public Result(Object errorCode, String description) {
            this.errorCode = errorCode;
            this.description = description;
        }

        /**
         * Returns the error code.
         */
        public Object getErrorCode() {
            return errorCode;
        }

        /**
         * Returns the description of the validation failure.
         */
        public String getDescription() {
            return description;
        }
    }
}
