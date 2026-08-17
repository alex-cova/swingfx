package swingfx.swing;

import swingfx.swing.event.ChangeListener;

/**
 * The model for a JSpinner.
 */
public interface SpinnerModel {
    Object getValue();
    void setValue(Object value);
    Object getNextValue();
    Object getPreviousValue();
    void addChangeListener(ChangeListener l);
    void removeChangeListener(ChangeListener l);
}
