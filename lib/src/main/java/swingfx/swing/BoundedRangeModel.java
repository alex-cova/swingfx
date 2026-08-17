package swingfx.swing;

import swingfx.swing.event.ChangeListener;

/**
 * Defines the data model used by components like Slider and ProgressBar.
 */
public interface BoundedRangeModel {
    int getMinimum();
    void setMinimum(int newMinimum);

    int getMaximum();
    void setMaximum(int newMaximum);

    int getValue();
    void setValue(int newValue);

    boolean getValueIsAdjusting();
    void setValueIsAdjusting(boolean b);

    int getExtent();
    void setExtent(int newExtent);

    void setRangeProperties(int value, int extent, int min, int max, boolean adjusting);

    void addChangeListener(ChangeListener x);
    void removeChangeListener(ChangeListener x);
}
