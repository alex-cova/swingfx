package swingfx.swing;

import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ChangeListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This class provides the ChangeListener part of the SpinnerModel interface.
 */
public abstract class AbstractSpinnerModel implements SpinnerModel, Serializable {
    protected List<ChangeListener> listenerList = new ArrayList<>();

    @Override
    public void addChangeListener(ChangeListener l) {
        if (l != null && !listenerList.contains(l)) listenerList.add(l);
    }

    @Override
    public void removeChangeListener(ChangeListener l) {
        listenerList.remove(l);
    }

    protected void fireStateChanged() {
        ChangeEvent e = new ChangeEvent(this);
        for (ChangeListener l : new ArrayList<>(listenerList)) l.stateChanged(e);
    }
}
