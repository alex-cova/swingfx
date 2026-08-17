package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import swingfx.awt.Dimension;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ChangeListener;
import java.util.ArrayList;
import java.util.List;

/**
 * A single line input field that lets the user select a number or an object value from an ordered sequence.
 */
public class JSpinner extends JComponent {

    private SpinnerModel model;
    private final List<ChangeListener> changeListeners = new ArrayList<>();

    public JSpinner() {
        this(new SpinnerNumberModel());
    }

    public JSpinner(SpinnerModel model) {
        setModel(model);
    }

    @Override
    protected Node createFxNode() {
        Spinner<Object> sp = new Spinner<>();
        sp.setEditable(true);
        return sp;
    }

    public SpinnerModel getModel() {
        return model;
    }

    public void setModel(SpinnerModel model) {
        if (model == null) throw new IllegalArgumentException("model must be non-null");
        this.model = model;
        syncFxSpinner();
        model.addChangeListener(e -> {
            syncFxValue();
            fireStateChanged();
        });
    }

    public Object getValue() {
        return model != null ? model.getValue() : null;
    }

    public void setValue(Object value) {
        if (model != null) {
            model.setValue(value);
        }
    }

    public Object getNextValue() {
        return model != null ? model.getNextValue() : null;
    }

    public Object getPreviousValue() {
        return model != null ? model.getPreviousValue() : null;
    }

    private void syncFxSpinner() {
        if (fxNode instanceof Spinner<?> sp && model instanceof SpinnerNumberModel snm) {
            SwingFxToolkit.runOnFxThread(() -> {
                int min = snm.getMinimum() instanceof Number n ? n.intValue() : Integer.MIN_VALUE;
                int max = snm.getMaximum() instanceof Number n ? n.intValue() : Integer.MAX_VALUE;
                int val = snm.getNumber() != null ? snm.getNumber().intValue() : 0;
                int step = snm.getStepSize() != null ? snm.getStepSize().intValue() : 1;
                @SuppressWarnings("unchecked")
                Spinner<Integer> typed = (Spinner<Integer>) sp;
                typed.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(min, max, val, step));
                typed.valueProperty().addListener((obs, oldV, newV) -> {
                    if (newV != null && !newV.equals(model.getValue())) {
                        model.setValue(newV);
                    }
                });
            });
        }
    }

    private void syncFxValue() {
        if (fxNode instanceof Spinner<?> sp && model != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                @SuppressWarnings("unchecked")
                Spinner<Object> typed = (Spinner<Object>) sp;
                if (typed.getValueFactory() != null) {
                    typed.getValueFactory().setValue(model.getValue());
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
        return new Dimension(80, 26);
    }

    /**
     * Returns the component that displays and potentially allows the user to edit the spinner's model value.
     */
    public JComponent getEditor() {
        return this;
    }
}
