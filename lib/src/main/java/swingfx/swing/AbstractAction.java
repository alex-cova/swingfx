package swingfx.swing;

import swingfx.swing.Icon;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * This class provides default implementations for the JFC Action interface.
 */
public abstract class AbstractAction implements Action, Cloneable, Serializable {
    private boolean enabled = true;
    private final Map<String, Object> values = new HashMap<>();
    private final PropertyChangeSupport changeSupport = new PropertyChangeSupport(this);

    public AbstractAction() {}

    public AbstractAction(String name) {
        putValue(Action.NAME, name);
    }

    public AbstractAction(String name, Icon icon) {
        putValue(Action.NAME, name);
        putValue(Action.SMALL_ICON, icon);
    }

    @Override
    public Object getValue(String key) {
        return values.get(key);
    }

    @Override
    public void putValue(String key, Object value) {
        Object oldValue = values.put(key, value);
        changeSupport.firePropertyChange(key, oldValue, value);
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public void setEnabled(boolean newValue) {
        boolean oldValue = this.enabled;
        if (oldValue != newValue) {
            this.enabled = newValue;
            changeSupport.firePropertyChange("enabled", oldValue, newValue);
        }
    }

    @Override
    public synchronized void addPropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.addPropertyChangeListener(listener);
    }

    @Override
    public synchronized void removePropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.removePropertyChangeListener(listener);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        AbstractAction newAction = (AbstractAction) super.clone();
        newAction.values.putAll(this.values);
        return newAction;
    }
}
