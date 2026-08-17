package swingfx.swing;

import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.Slider;
import swingfx.awt.Dimension;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ChangeListener;
import java.util.ArrayList;
import java.util.List;

/**
 * A component that lets the user graphically select a value by sliding a knob within a bounded interval.
 */
public class JSlider extends JComponent implements SwingConstants {

    private int orientation = HORIZONTAL;
    private int minimum = 0;
    private int maximum = 100;
    private int value = 50;
    private int majorTickSpacing = 0;
    private int minorTickSpacing = 0;
    private boolean paintTicks = false;
    private boolean paintLabels = false;
    private boolean paintTrack = true;
    private boolean snapToTicks = false;
    private boolean isAdjusting = false;
    private final List<ChangeListener> changeListeners = new ArrayList<>();

    public JSlider() {
        this(HORIZONTAL, 0, 100, 50);
    }

    public JSlider(int orientation) {
        this(orientation, 0, 100, 50);
    }

    public JSlider(int min, int max) {
        this(HORIZONTAL, min, max, (min + max) / 2);
    }

    public JSlider(int min, int max, int value) {
        this(HORIZONTAL, min, max, value);
    }

    public JSlider(int orientation, int min, int max, int value) {
        this.orientation = orientation;
        this.minimum = min;
        this.maximum = max;
        this.value = value;
    }

    @Override
    protected Node createFxNode() {
        Slider sl = new Slider(minimum, maximum, value);
        sl.setOrientation(orientation == VERTICAL ? Orientation.VERTICAL : Orientation.HORIZONTAL);
        sl.valueProperty().addListener((obs, oldV, newV) -> {
            int intVal = (int) Math.round(newV.doubleValue());
            if (this.value != intVal) {
                this.value = intVal;
                fireStateChanged();
            }
        });
        sl.valueChangingProperty().addListener((obs, oldV, newV) -> {
            this.isAdjusting = newV;
            fireStateChanged();
        });
        return sl;
    }

    public int getValue() { return value; }
    public void setValue(int n) {
        int bounded = Math.min(maximum, Math.max(minimum, n));
        if (this.value != bounded) {
            this.value = bounded;
            if (fxNode instanceof Slider sl) {
                SwingFxToolkit.runOnFxThread(() -> sl.setValue(bounded));
            }
            fireStateChanged();
        }
    }

    public int getMinimum() { return minimum; }
    public void setMinimum(int minimum) {
        this.minimum = minimum;
        if (fxNode instanceof Slider sl) {
            SwingFxToolkit.runOnFxThread(() -> sl.setMin(minimum));
        }
    }

    public int getMaximum() { return maximum; }
    public void setMaximum(int maximum) {
        this.maximum = maximum;
        if (fxNode instanceof Slider sl) {
            SwingFxToolkit.runOnFxThread(() -> sl.setMax(maximum));
        }
    }

    public boolean getValueIsAdjusting() { return isAdjusting; }
    public void setValueIsAdjusting(boolean b) { this.isAdjusting = b; }

    public int getMajorTickSpacing() { return majorTickSpacing; }
    public void setMajorTickSpacing(int n) {
        this.majorTickSpacing = n;
        if (fxNode instanceof Slider sl && n > 0) {
            SwingFxToolkit.runOnFxThread(() -> sl.setMajorTickUnit(n));
        }
    }

    public int getMinorTickSpacing() { return minorTickSpacing; }
    public void setMinorTickSpacing(int n) {
        this.minorTickSpacing = n;
        if (fxNode instanceof Slider sl && n > 0) {
            SwingFxToolkit.runOnFxThread(() -> sl.setMinorTickCount(n));
        }
    }

    public boolean getPaintTicks() { return paintTicks; }
    public void setPaintTicks(boolean b) {
        this.paintTicks = b;
        if (fxNode instanceof Slider sl) {
            SwingFxToolkit.runOnFxThread(() -> sl.setShowTickMarks(b));
        }
    }

    public boolean getPaintLabels() { return paintLabels; }
    public void setPaintLabels(boolean b) {
        this.paintLabels = b;
        if (fxNode instanceof Slider sl) {
            SwingFxToolkit.runOnFxThread(() -> sl.setShowTickLabels(b));
        }
    }

    public boolean getSnapToTicks() { return snapToTicks; }
    public void setSnapToTicks(boolean b) {
        this.snapToTicks = b;
        if (fxNode instanceof Slider sl) {
            SwingFxToolkit.runOnFxThread(() -> sl.setSnapToTicks(b));
        }
    }

    public int getOrientation() { return orientation; }
    public void setOrientation(int orientation) {
        this.orientation = orientation;
        if (fxNode instanceof Slider sl) {
            SwingFxToolkit.runOnFxThread(() ->
                    sl.setOrientation(orientation == VERTICAL ? Orientation.VERTICAL : Orientation.HORIZONTAL));
        }
        revalidate();
    }

    public void addChangeListener(ChangeListener l) {
        if (l != null && !changeListeners.contains(l)) changeListeners.add(l);
    }

    public void removeChangeListener(ChangeListener l) {
        changeListeners.remove(l);
    }

    protected void fireStateChanged() {
        ChangeEvent e = new ChangeEvent(this);
        for (ChangeListener l : new ArrayList<>(changeListeners)) {
            l.stateChanged(e);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        return orientation == HORIZONTAL ? new Dimension(200, 30) : new Dimension(30, 200);
    }
}
