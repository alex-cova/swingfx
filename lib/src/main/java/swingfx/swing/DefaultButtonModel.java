package swingfx.swing;

import swingfx.awt.event.ActionEvent;
import swingfx.awt.event.ActionListener;
import swingfx.awt.event.ItemEvent;
import swingfx.awt.event.ItemListener;
import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ChangeListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * The default implementation of a Button component's data model.
 */
public class DefaultButtonModel implements ButtonModel, Serializable {
    public static final int ARMED = 1 << 0;
    public static final int SELECTED = 1 << 1;
    public static final int PRESSED = 1 << 2;
    public static final int ENABLED = 1 << 3;
    public static final int ROLLOVER = 1 << 4;

    protected int stateMask = ENABLED;
    protected String actionCommand;
    protected ButtonGroup group;

    protected final List<ActionListener> actionListeners = new ArrayList<>();
    protected final List<ItemListener> itemListeners = new ArrayList<>();
    protected final List<ChangeListener> changeListeners = new ArrayList<>();

    public DefaultButtonModel() {}

    @Override public boolean isArmed() { return (stateMask & ARMED) != 0; }
    @Override public boolean isSelected() { return (stateMask & SELECTED) != 0; }
    @Override public boolean isEnabled() { return (stateMask & ENABLED) != 0; }
    @Override public boolean isPressed() { return (stateMask & PRESSED) != 0; }
    @Override public boolean isRollover() { return (stateMask & ROLLOVER) != 0; }

    @Override
    public void setArmed(boolean b) {
        if (isArmed() != b) {
            if (b) stateMask |= ARMED; else stateMask &= ~ARMED;
            fireStateChanged();
        }
    }

    @Override
    public void setSelected(boolean b) {
        if (group != null) {
            group.setSelected(this, b);
            b = group.isSelected(this);
        }
        if (isSelected() != b) {
            if (b) stateMask |= SELECTED; else stateMask &= ~SELECTED;
            fireStateChanged();
            fireItemStateChanged(new ItemEvent(this, ItemEvent.ITEM_STATE_CHANGED, this, b ? ItemEvent.SELECTED : ItemEvent.DESELECTED));
        }
    }

    @Override
    public void setEnabled(boolean b) {
        if (isEnabled() != b) {
            if (b) stateMask |= ENABLED; else stateMask &= ~ENABLED;
            fireStateChanged();
        }
    }

    @Override
    public void setPressed(boolean b) {
        if (isPressed() != b) {
            if (b) stateMask |= PRESSED; else stateMask &= ~PRESSED;
            if (!b && isArmed()) {
                fireActionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, actionCommand));
            }
            fireStateChanged();
        }
    }

    @Override
    public void setRollover(boolean b) {
        if (isRollover() != b) {
            if (b) stateMask |= ROLLOVER; else stateMask &= ~ROLLOVER;
            fireStateChanged();
        }
    }

    @Override public void setActionCommand(String s) { this.actionCommand = s; }
    @Override public String getActionCommand() { return actionCommand; }
    @Override public void setGroup(ButtonGroup group) { this.group = group; }
    @Override public ButtonGroup getGroup() { return group; }

    @Override
    public Object[] getSelectedObjects() {
        return isSelected() ? new Object[]{this} : null;
    }

    @Override public void addActionListener(ActionListener l) { if (l != null) actionListeners.add(l); }
    @Override public void removeActionListener(ActionListener l) { actionListeners.remove(l); }
    @Override public void addItemListener(ItemListener l) { if (l != null) itemListeners.add(l); }
    @Override public void removeItemListener(ItemListener l) { itemListeners.remove(l); }
    @Override public void addChangeListener(ChangeListener l) { if (l != null) changeListeners.add(l); }
    @Override public void removeChangeListener(ChangeListener l) { changeListeners.remove(l); }

    protected void fireActionPerformed(ActionEvent e) {
        for (ActionListener l : new ArrayList<>(actionListeners)) l.actionPerformed(e);
    }

    protected void fireItemStateChanged(ItemEvent e) {
        for (ItemListener l : new ArrayList<>(itemListeners)) l.itemStateChanged(e);
    }

    protected void fireStateChanged() {
        ChangeEvent e = new ChangeEvent(this);
        for (ChangeListener l : new ArrayList<>(changeListeners)) l.stateChanged(e);
    }
}
