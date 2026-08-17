package swingfx.swing;

import java.io.Serializable;

/**
 * A SpinnerModel for sequences of Numbers.
 */
public class SpinnerNumberModel extends AbstractSpinnerModel implements Serializable {
    private Number value;
    private Comparable<?> minimum;
    private Comparable<?> maximum;
    private Number stepSize;

    public SpinnerNumberModel(Number value, Comparable<?> minimum, Comparable<?> maximum, Number stepSize) {
        if (value == null || stepSize == null) {
            throw new IllegalArgumentException("value and stepSize must be non-null");
        }
        this.value = value;
        this.minimum = minimum;
        this.maximum = maximum;
        this.stepSize = stepSize;
    }

    public SpinnerNumberModel(int value, int minimum, int maximum, int stepSize) {
        this(Integer.valueOf(value), Integer.valueOf(minimum), Integer.valueOf(maximum), Integer.valueOf(stepSize));
    }

    public SpinnerNumberModel(double value, double minimum, double maximum, double stepSize) {
        this(Double.valueOf(value), Double.valueOf(minimum), Double.valueOf(maximum), Double.valueOf(stepSize));
    }

    public SpinnerNumberModel() {
        this(0, Integer.MIN_VALUE, Integer.MAX_VALUE, 1);
    }

    @Override
    public Object getValue() { return value; }

    public Number getNumber() { return value; }

    @Override
    @SuppressWarnings("unchecked")
    public void setValue(Object value) {
        if ((value == null) || !(value instanceof Number)) {
            throw new IllegalArgumentException("illegal value");
        }
        if (!value.equals(this.value)) {
            this.value = (Number) value;
            fireStateChanged();
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public Object getNextValue() {
        Number newValue;
        if (value instanceof Double || stepSize instanceof Double) {
            newValue = value.doubleValue() + stepSize.doubleValue();
        } else if (value instanceof Float || stepSize instanceof Float) {
            newValue = value.floatValue() + stepSize.floatValue();
        } else if (value instanceof Long || stepSize instanceof Long) {
            newValue = value.longValue() + stepSize.longValue();
        } else {
            newValue = value.intValue() + stepSize.intValue();
        }
        if ((maximum != null) && (((Comparable) maximum).compareTo(newValue) < 0)) {
            return null;
        }
        return newValue;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Object getPreviousValue() {
        Number newValue;
        if (value instanceof Double || stepSize instanceof Double) {
            newValue = value.doubleValue() - stepSize.doubleValue();
        } else if (value instanceof Float || stepSize instanceof Float) {
            newValue = value.floatValue() - stepSize.floatValue();
        } else if (value instanceof Long || stepSize instanceof Long) {
            newValue = value.longValue() - stepSize.longValue();
        } else {
            newValue = value.intValue() - stepSize.intValue();
        }
        if ((minimum != null) && (((Comparable) minimum).compareTo(newValue) > 0)) {
            return null;
        }
        return newValue;
    }

    public Comparable<?> getMinimum() { return minimum; }
    public void setMinimum(Comparable<?> minimum) { this.minimum = minimum; }
    public Comparable<?> getMaximum() { return maximum; }
    public void setMaximum(Comparable<?> maximum) { this.maximum = maximum; }
    public Number getStepSize() { return stepSize; }
    public void setStepSize(Number stepSize) { this.stepSize = stepSize; }
}
