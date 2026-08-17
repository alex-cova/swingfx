package swingfx.swing;

import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ChangeListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A generic implementation of BoundedRangeModel.
 */
public class DefaultBoundedRangeModel implements BoundedRangeModel, Serializable {

    private int value = 0;
    private int extent = 0;
    private int min = 0;
    private int max = 100;
    private boolean isAdjusting = false;
    private final List<ChangeListener> changeListeners = new ArrayList<>();
    private transient ChangeEvent changeEvent = null;

    public DefaultBoundedRangeModel() {
        this(0, 0, 0, 100);
    }

    public DefaultBoundedRangeModel(int value, int extent, int min, int max) {
        if (max >= min && value >= min && value + extent >= value && value + extent <= max) {
            this.value = value;
            this.extent = extent;
            this.min = min;
            this.max = max;
        }
    }

    @Override public int getValue() { return value; }
    @Override public void setValue(int n) { setRangeProperties(n, extent, min, max, isAdjusting); }

    @Override public int getExtent() { return extent; }
    @Override public void setExtent(int n) { setRangeProperties(value, n, min, max, isAdjusting); }

    @Override public int getMinimum() { return min; }
    @Override public void setMinimum(int n) { setRangeProperties(value, extent, n, max, isAdjusting); }

    @Override public int getMaximum() { return max; }
    @Override public void setMaximum(int n) { setRangeProperties(value, extent, min, n, isAdjusting); }

    @Override public boolean getValueIsAdjusting() { return isAdjusting; }
    @Override public void setValueIsAdjusting(boolean b) { setRangeProperties(value, extent, min, max, b); }

    @Override
    public void setRangeProperties(int newValue, int newExtent, int newMin, int newMax, boolean adjusting) {
        if (newMin > newMax) newMin = newMax;
        if (newValue > newMax) newValue = newMax;
        if (newValue < newMin) newValue = newMin;
        if (newExtent < 0) newExtent = 0;
        if (newValue + newExtent > newMax) newExtent = newMax - newValue;

        boolean changed = (newValue != value || newExtent != extent || newMin != min || newMax != max || adjusting != isAdjusting);
        this.value = newValue;
        this.extent = newExtent;
        this.min = newMin;
        this.max = newMax;
        this.isAdjusting = adjusting;

        if (changed) {
            fireStateChanged();
        }
    }

    @Override
    public synchronized void addChangeListener(ChangeListener l) {
        if (l != null && !changeListeners.contains(l)) {
            changeListeners.add(l);
        }
    }

    @Override
    public synchronized void removeChangeListener(ChangeListener l) {
        changeListeners.remove(l);
    }

    protected void fireStateChanged() {
        if (changeEvent == null) {
            changeEvent = new ChangeEvent(this);
        }
        for (ChangeListener l : new ArrayList<>(changeListeners)) {
            l.stateChanged(changeEvent);
        }
    }
}
