package swingfx.swing;

import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.ScrollBar;
import swingfx.awt.Adjustable;
import swingfx.awt.event.AdjustmentEvent;
import swingfx.awt.event.AdjustmentListener;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.plaf.ScrollBarUI;
import java.util.ArrayList;
import java.util.List;

/**
 * An implementation of a scrollbar.
 */
public class JScrollBar extends JComponent implements Adjustable {

    protected BoundedRangeModel model;
    protected int orientation;
    protected int unitIncrement = 1;
    protected int blockIncrement = 10;
    protected final List<AdjustmentListener> adjustmentListeners = new ArrayList<>();

    public JScrollBar(int orientation, int value, int extent, int min, int max) {
        this.orientation = orientation;
        setModel(new DefaultBoundedRangeModel(value, extent, min, max));
        setupFxScrollBar();
    }

    public JScrollBar(int orientation) {
        this(orientation, 0, 10, 0, 100);
    }

    public JScrollBar() {
        this(Adjustable.VERTICAL);
    }

    @Override
    protected Node createFxNode() {
        ScrollBar sb = new ScrollBar();
        sb.setOrientation(orientation == Adjustable.HORIZONTAL ? Orientation.HORIZONTAL : Orientation.VERTICAL);
        if (model != null) {
            sb.setMin(model.getMinimum());
            sb.setMax(model.getMaximum());
            sb.setValue(model.getValue());
            sb.setVisibleAmount(model.getExtent());
        }
        sb.setUnitIncrement(unitIncrement);
        sb.setBlockIncrement(blockIncrement);

        sb.valueProperty().addListener((obs, oldVal, newVal) -> {
            int intVal = newVal.intValue();
            if (model != null && model.getValue() != intVal) {
                model.setValue(intVal);
                fireAdjustmentValueChanged(AdjustmentEvent.TRACK, intVal);
            }
        });
        return sb;
    }

    private void setupFxScrollBar() {
        model.addChangeListener(e -> {
            if (fxNode instanceof ScrollBar sb) {
                SwingFxToolkit.runOnFxThread(() -> {
                    sb.setMin(model.getMinimum());
                    sb.setMax(model.getMaximum());
                    sb.setValue(model.getValue());
                    sb.setVisibleAmount(model.getExtent());
                });
            }
            repaint();
        });
    }

    public ScrollBarUI getUI() {
        return (ScrollBarUI) ui;
    }

    public void setUI(ScrollBarUI ui) {
        super.setUI(ui);
    }

    @Override
    public int getOrientation() {
        return orientation;
    }

    public void setOrientation(int orientation) {
        int old = this.orientation;
        this.orientation = orientation;
        if (fxNode instanceof ScrollBar sb) {
            SwingFxToolkit.runOnFxThread(() -> sb.setOrientation(orientation == Adjustable.HORIZONTAL ? Orientation.HORIZONTAL : Orientation.VERTICAL));
        }
        changeSupport.firePropertyChange("orientation", old, orientation);
        revalidate();
        repaint();
    }

    public BoundedRangeModel getModel() {
        return model;
    }

    public void setModel(BoundedRangeModel newModel) {
        BoundedRangeModel old = this.model;
        this.model = newModel != null ? newModel : new DefaultBoundedRangeModel();
        setupFxScrollBar();
        changeSupport.firePropertyChange("model", old, this.model);
        repaint();
    }

    @Override public int getUnitIncrement() { return unitIncrement; }
    @Override public void setUnitIncrement(int unitIncrement) { this.unitIncrement = unitIncrement; }

    @Override public int getBlockIncrement() { return blockIncrement; }
    @Override public void setBlockIncrement(int blockIncrement) { this.blockIncrement = blockIncrement; }

    public int getUnitIncrement(int direction) { return unitIncrement; }
    public int getBlockIncrement(int direction) { return blockIncrement; }

    @Override public int getValue() { return model.getValue(); }
    @Override public void setValue(int value) { model.setValue(value); }

    @Override public int getVisibleAmount() { return model.getExtent(); }
    @Override public void setVisibleAmount(int extent) { model.setExtent(extent); }

    @Override public int getMinimum() { return model.getMinimum(); }
    @Override public void setMinimum(int minimum) { model.setMinimum(minimum); }

    @Override public int getMaximum() { return model.getMaximum(); }
    @Override public void setMaximum(int maximum) { model.setMaximum(maximum); }

    public boolean getValueIsAdjusting() { return model.getValueIsAdjusting(); }
    public void setValueIsAdjusting(boolean b) { model.setValueIsAdjusting(b); }

    public void setValues(int newValue, int newExtent, int newMin, int newMax) {
        model.setRangeProperties(newValue, newExtent, newMin, newMax, model.getValueIsAdjusting());
    }

    @Override
    public synchronized void addAdjustmentListener(AdjustmentListener l) {
        if (l != null && !adjustmentListeners.contains(l)) {
            adjustmentListeners.add(l);
        }
    }

    @Override
    public synchronized void removeAdjustmentListener(AdjustmentListener l) {
        adjustmentListeners.remove(l);
    }

    protected void fireAdjustmentValueChanged(int id, int value) {
        AdjustmentEvent event = new AdjustmentEvent(this, AdjustmentEvent.ADJUSTMENT_VALUE_CHANGED, id, value);
        for (AdjustmentListener l : new ArrayList<>(adjustmentListeners)) {
            l.adjustmentValueChanged(event);
        }
    }
}
