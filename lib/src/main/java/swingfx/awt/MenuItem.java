package swingfx.awt;

import swingfx.awt.event.ActionEvent;
import swingfx.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * All items in a menu must belong to the class MenuItem, or one of its subclasses.
 */
public class MenuItem extends MenuComponent {
    private String label;
    private boolean enabled = true;
    private String actionCommand;
    private final List<ActionListener> actionListeners = new ArrayList<>();

    public MenuItem() {
        this("", null);
    }

    public MenuItem(String label) {
        this(label, null);
    }

    public MenuItem(String label, swingfx.swing.KeyStroke keyStroke) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public synchronized void setLabel(String label) {
        this.label = label;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public synchronized void setEnabled(boolean b) {
        this.enabled = b;
    }

    public void setActionCommand(String command) {
        this.actionCommand = command;
    }

    public String getActionCommand() {
        return actionCommand != null ? actionCommand : label;
    }

    public synchronized void addActionListener(ActionListener l) {
        if (l != null) actionListeners.add(l);
    }

    public synchronized void removeActionListener(ActionListener l) {
        actionListeners.remove(l);
    }

    public synchronized ActionListener[] getActionListeners() {
        return actionListeners.toArray(new ActionListener[0]);
    }

    public void fireActionPerformed() {
        ActionEvent e = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, getActionCommand());
        for (ActionListener l : new ArrayList<>(actionListeners)) {
            l.actionPerformed(e);
        }
    }
}
