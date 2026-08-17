package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.ProgressBar;
import swingfx.awt.Dimension;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ChangeListener;
import java.util.ArrayList;
import java.util.List;

/**
 * A component that visually displays the progress of some task.
 */
public class JProgressBar extends JComponent implements SwingConstants {
    private int minimum = 0;
    private int maximum = 100;
    private int value = 0;
    private int orientation = HORIZONTAL;
    private boolean indeterminate = false;
    private boolean stringPainted = false;
    private String progressString;
    private final List<ChangeListener> changeListeners = new ArrayList<>();

    public JProgressBar() {
        this(HORIZONTAL, 0, 100);
    }

    public JProgressBar(int orient) {
        this(orient, 0, 100);
    }

    public JProgressBar(int min, int max) {
        this(HORIZONTAL, min, max);
    }

    public JProgressBar(int orient, int min, int max) {
        this.orientation = orient;
        this.minimum = min;
        this.maximum = max;
        this.value = min;
    }

    @Override
    protected Node createFxNode() {
        ProgressBar pb = new ProgressBar(0);
        return pb;
    }

    public int getMinimum() { return minimum; }
    public void setMinimum(int n) {
        this.minimum = n;
        updateFxProgress();
    }

    public int getMaximum() { return maximum; }
    public void setMaximum(int n) {
        this.maximum = n;
        updateFxProgress();
    }

    public int getValue() { return value; }
    public void setValue(int n) {
        int bounded = Math.min(maximum, Math.max(minimum, n));
        if (this.value != bounded) {
            this.value = bounded;
            updateFxProgress();
            fireStateChanged();
        }
    }

    public double getPercentComplete() {
        long span = (long) maximum - (long) minimum;
        if (span == 0) return 0.0;
        return (double) ((long) value - (long) minimum) / (double) span;
    }

    public boolean isIndeterminate() { return indeterminate; }
    public void setIndeterminate(boolean newValue) {
        this.indeterminate = newValue;
        updateFxProgress();
    }

    public boolean isStringPainted() { return stringPainted; }
    public void setStringPainted(boolean b) { this.stringPainted = b; }

    public String getString() {
        if (progressString != null) return progressString;
        return (int) (getPercentComplete() * 100) + "%";
    }

    public void setString(String s) { this.progressString = s; }

    public int getOrientation() { return orientation; }
    public void setOrientation(int newOrientation) {
        this.orientation = newOrientation;
        revalidate();
    }

    private void updateFxProgress() {
        if (fxNode instanceof ProgressBar pb) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (indeterminate) {
                    pb.setProgress(ProgressBar.INDETERMINATE_PROGRESS);
                } else {
                    pb.setProgress(getPercentComplete());
                }
            });
        }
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
        return orientation == HORIZONTAL ? new Dimension(150, 20) : new Dimension(20, 150);
    }
}
