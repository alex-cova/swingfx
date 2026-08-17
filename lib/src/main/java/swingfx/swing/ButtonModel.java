package swingfx.swing;

import swingfx.awt.ItemSelectable;
import swingfx.awt.event.ActionListener;
import swingfx.awt.event.ItemListener;
import swingfx.swing.event.ChangeListener;

/**
 * State model for buttons.
 */
public interface ButtonModel extends ItemSelectable {
    boolean isArmed();
    boolean isSelected();
    boolean isEnabled();
    boolean isPressed();
    boolean isRollover();

    void setArmed(boolean b);
    void setSelected(boolean b);
    void setEnabled(boolean b);
    void setPressed(boolean b);
    void setRollover(boolean b);

    void setActionCommand(String s);
    String getActionCommand();

    void setGroup(ButtonGroup group);
    ButtonGroup getGroup();

    void addActionListener(ActionListener l);
    void removeActionListener(ActionListener l);

    void addChangeListener(ChangeListener l);
    void removeChangeListener(ChangeListener l);
}
