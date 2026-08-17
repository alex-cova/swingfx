package swingfx.swing;

import javafx.scene.control.ButtonBase;
import javafx.scene.control.Labeled;
import javafx.scene.image.ImageView;
import swingfx.awt.Color;
import swingfx.awt.Dimension;
import swingfx.awt.Font;
import swingfx.swing.Icon;
import swingfx.awt.Insets;
import swingfx.awt.ItemSelectable;
import swingfx.awt.event.ActionEvent;
import swingfx.awt.event.ActionListener;
import swingfx.awt.event.ItemListener;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.ChangeListener;
import java.beans.PropertyChangeListener;

/**
 * Defines common behaviors for buttons and menu items.
 */
public abstract class AbstractButton extends JComponent implements ItemSelectable, SwingConstants {

    protected ButtonModel model;
    protected String text = "";
    protected Icon defaultIcon;
    protected Icon pressedIcon;
    protected Icon selectedIcon;
    protected Icon disabledIcon;
    protected Icon disabledSelectedIcon;
    protected String actionCommand;
    protected int mnemonic;
    protected Action action;
    protected boolean paintBorder = true;
    protected Insets margin = new Insets(2, 14, 2, 14);

    protected int horizontalAlignment = CENTER;
    protected int verticalAlignment = CENTER;
    protected int horizontalTextPosition = TRAILING;
    protected int verticalTextPosition = CENTER;
    protected int iconTextGap = 4;
    protected Icon rolloverIcon;
    protected Icon rolloverSelectedIcon;

    private PropertyChangeListener actionPropertyChangeListener;

    public AbstractButton() {
        setModel(new DefaultButtonModel());
    }

    protected boolean contentAreaFilled = true;

    public boolean isBorderPainted() {
        return paintBorder;
    }

    public void setBorderPainted(boolean b) {
        boolean old = this.paintBorder;
        this.paintBorder = b;
        changeSupport.firePropertyChange("borderPainted", old, b);
        repaint();
    }

    public boolean isContentAreaFilled() {
        return contentAreaFilled;
    }

    public void setContentAreaFilled(boolean b) {
        boolean old = this.contentAreaFilled;
        this.contentAreaFilled = b;
        changeSupport.firePropertyChange("contentAreaFilled", old, b);
        repaint();
    }

    protected boolean focusPainted = true;

    public boolean isFocusPainted() {
        return focusPainted;
    }

    public void setFocusPainted(boolean b) {
        boolean old = this.focusPainted;
        this.focusPainted = b;
        changeSupport.firePropertyChange("focusPainted", old, b);
        repaint();
    }

    protected boolean rolloverEnabled = true;

    public boolean isRolloverEnabled() {
        return rolloverEnabled;
    }

    public void setRolloverEnabled(boolean b) {
        boolean old = this.rolloverEnabled;
        this.rolloverEnabled = b;
        changeSupport.firePropertyChange("rolloverEnabled", old, b);
        repaint();
    }


    public String getText() {
        return text;
    }

    public void setText(String text) {
        String old = this.text;
        this.text = text != null ? text : "";
        changeSupport.firePropertyChange("text", old, this.text);
        if (fxNode instanceof Labeled labeled) {
            SwingFxToolkit.runOnFxThread(() -> labeled.setText(this.text));
        }
        revalidate();
        repaint();
    }

    public Icon getIcon() {
        return defaultIcon;
    }

    public void setIcon(Icon defaultIcon) {
        Icon old = this.defaultIcon;
        this.defaultIcon = defaultIcon;
        changeSupport.firePropertyChange("icon", old, defaultIcon);
        updateFxGraphic();
        revalidate();
        repaint();
    }

    public Icon getPressedIcon() { return pressedIcon; }
    public void setPressedIcon(Icon pressedIcon) { this.pressedIcon = pressedIcon; }

    public Icon getSelectedIcon() { return selectedIcon; }
    public void setSelectedIcon(Icon selectedIcon) { this.selectedIcon = selectedIcon; }

    public Icon getDisabledIcon() { return disabledIcon; }
    public void setDisabledIcon(Icon disabledIcon) { this.disabledIcon = disabledIcon; }

    public Icon getDisabledSelectedIcon() {
        if (disabledSelectedIcon != null) return disabledSelectedIcon;
        return disabledIcon;
    }
    public void setDisabledSelectedIcon(Icon icon) { this.disabledSelectedIcon = icon; }

    protected int displayedMnemonicIndex = -1;

    public int getDisplayedMnemonicIndex() { return displayedMnemonicIndex; }
    public void setDisplayedMnemonicIndex(int index) { this.displayedMnemonicIndex = index; }

    public int getIconTextGap() { return iconTextGap; }
    public void setIconTextGap(int iconTextGap) { this.iconTextGap = iconTextGap; }

    public Icon getRolloverIcon() { return rolloverIcon; }
    public void setRolloverIcon(Icon rolloverIcon) { this.rolloverIcon = rolloverIcon; }

    public Icon getRolloverSelectedIcon() { return rolloverSelectedIcon; }
    public void setRolloverSelectedIcon(Icon rolloverSelectedIcon) { this.rolloverSelectedIcon = rolloverSelectedIcon; }

    protected void updateFxGraphic() {
        if (fxNode instanceof Labeled labeled) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (defaultIcon instanceof ImageIcon ii && ii.getImage() != null && ii.getImage().getFxImage() != null) {
                    labeled.setGraphic(new ImageView(ii.getImage().getFxImage()));
                } else {
                    labeled.setGraphic(null);
                }
            });
        }
    }

    public boolean isSelected() {
        return model != null && model.isSelected();
    }

    public void setSelected(boolean b) {
        boolean isSelected = isSelected();
        if (isSelected != b) {
            if (model != null) {
                model.setSelected(b);
            }
            if (fxNode instanceof javafx.scene.control.ToggleButton tb) {
                SwingFxToolkit.runOnFxThread(() -> tb.setSelected(b));
            } else if (fxNode instanceof javafx.scene.control.CheckBox cb) {
                SwingFxToolkit.runOnFxThread(() -> cb.setSelected(b));
            } else if (fxNode instanceof javafx.scene.control.RadioButton rb) {
                SwingFxToolkit.runOnFxThread(() -> rb.setSelected(b));
            }
            repaint();
        }
    }

    public void doClick() {
        doClick(68);
    }

    public void doClick(int pressTime) {
        if (model != null) {
            model.setArmed(true);
            model.setPressed(true);
            model.setPressed(false);
            model.setArmed(false);
        }
        if (fxNode instanceof ButtonBase bb) {
            SwingFxToolkit.runOnFxThread(bb::fire);
        }
    }

    public String getActionCommand() {
        return actionCommand != null ? actionCommand : text;
    }

    public void setActionCommand(String actionCommand) {
        this.actionCommand = actionCommand;
        if (model != null) {
            model.setActionCommand(actionCommand);
        }
    }

    public ButtonModel getModel() {
        return model;
    }

    public void setModel(ButtonModel newModel) {
        ButtonModel old = this.model;
        if (old != null) {
            // Unbind old model listeners if needed
        }
        this.model = newModel;
        if (newModel != null) {
            newModel.addChangeListener(e -> {
                boolean sel = newModel.isSelected();
                if (fxNode instanceof javafx.scene.control.ToggleButton tb) {
                    SwingFxToolkit.runOnFxThread(() -> tb.setSelected(sel));
                } else if (fxNode instanceof javafx.scene.control.CheckBox cb) {
                    SwingFxToolkit.runOnFxThread(() -> cb.setSelected(sel));
                } else if (fxNode instanceof javafx.scene.control.RadioButton rb) {
                    SwingFxToolkit.runOnFxThread(() -> rb.setSelected(sel));
                }
            });
            newModel.addActionListener(e -> {
                ActionEvent ae = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, getActionCommand());
                if (action != null) {
                    action.actionPerformed(ae);
                }
            });
        }
        changeSupport.firePropertyChange("model", old, newModel);
    }

    public Action getAction() {
        return action;
    }

    public void setAction(Action a) {
        Action old = this.action;
        this.action = a;
        if (old != null && actionPropertyChangeListener != null) {
            old.removePropertyChangeListener(actionPropertyChangeListener);
        }
        if (a != null) {
            setText((String) a.getValue(Action.NAME));
            setIcon((Icon) a.getValue(Action.SMALL_ICON));
            setEnabled(a.isEnabled());
            setToolTipText((String) a.getValue(Action.SHORT_DESCRIPTION));
            actionPropertyChangeListener = evt -> {
                String propName = evt.getPropertyName();
                if (Action.NAME.equals(propName)) {
                    setText((String) evt.getNewValue());
                } else if (Action.SMALL_ICON.equals(propName)) {
                    setIcon((Icon) evt.getNewValue());
                } else if ("enabled".equals(propName)) {
                    setEnabled((Boolean) evt.getNewValue());
                } else if (Action.SHORT_DESCRIPTION.equals(propName)) {
                    setToolTipText((String) evt.getNewValue());
                }
            };
            a.addPropertyChangeListener(actionPropertyChangeListener);
        }
        changeSupport.firePropertyChange("action", old, a);
    }

    public int getMnemonic() { return mnemonic; }
    public void setMnemonic(int mnemonic) {
        this.mnemonic = mnemonic;
        if (fxNode instanceof Labeled labeled) {
            SwingFxToolkit.runOnFxThread(() -> labeled.setMnemonicParsing(true));
        }
    }

    public void setMnemonic(char mnemonic) {
        setMnemonic((int) Character.toUpperCase(mnemonic));
    }

    public Insets getMargin() { return margin; }
    public void setMargin(Insets m) { this.margin = m; }

    public int getHorizontalAlignment() { return horizontalAlignment; }
    public void setHorizontalAlignment(int horizontalAlignment) { this.horizontalAlignment = horizontalAlignment; }

    public int getVerticalAlignment() { return verticalAlignment; }
    public void setVerticalAlignment(int verticalAlignment) { this.verticalAlignment = verticalAlignment; }

    public int getHorizontalTextPosition() { return horizontalTextPosition; }
    public void setHorizontalTextPosition(int horizontalTextPosition) { this.horizontalTextPosition = horizontalTextPosition; }

    public int getVerticalTextPosition() { return verticalTextPosition; }
    public void setVerticalTextPosition(int verticalTextPosition) { this.verticalTextPosition = verticalTextPosition; }

    public void addActionListener(ActionListener l) {
        if (model != null) model.addActionListener(l);
    }

    public void removeActionListener(ActionListener l) {
        if (model != null) model.removeActionListener(l);
    }

    @Override
    public Object[] getSelectedObjects() {
        return isSelected() ? new Object[]{getText()} : null;
    }

    @Override
    public void addItemListener(ItemListener l) {
        if (model != null) model.addItemListener(l);
    }

    @Override
    public void removeItemListener(ItemListener l) {
        if (model != null) model.removeItemListener(l);
    }

    public void addChangeListener(ChangeListener l) {
        if (model != null) model.addChangeListener(l);
    }

    public void removeChangeListener(ChangeListener l) {
        if (model != null) model.removeChangeListener(l);
    }

    @Override
    public swingfx.accessibility.AccessibleContext getAccessibleContext() {
        if (accessibleContext == null) {
            accessibleContext = new AccessibleAbstractButton();
        }
        return accessibleContext;
    }

    protected class AccessibleAbstractButton extends AccessibleJComponent implements swingfx.accessibility.AccessibleAction, swingfx.accessibility.AccessibleValue {
        @Override
        public String getAccessibleName() {
            if (accessibleName != null) return accessibleName;
            if (getText() != null && !getText().isEmpty()) return getText();
            return super.getAccessibleName();
        }

        @Override
        public swingfx.accessibility.AccessibleRole getAccessibleRole() {
            return swingfx.accessibility.AccessibleRole.PUSH_BUTTON;
        }

        @Override
        public swingfx.accessibility.AccessibleStateSet getAccessibleStateSet() {
            swingfx.accessibility.AccessibleStateSet states = super.getAccessibleStateSet();
            if (model != null && model.isArmed()) states.add(swingfx.accessibility.AccessibleState.ARMED);
            if (model != null && model.isPressed()) states.add(swingfx.accessibility.AccessibleState.PRESSED);
            if (model != null && model.isSelected()) states.add(swingfx.accessibility.AccessibleState.SELECTED);
            return states;
        }

        @Override
        public swingfx.accessibility.AccessibleAction getAccessibleAction() {
            return this;
        }

        @Override
        public int getAccessibleActionCount() {
            return 1;
        }

        @Override
        public String getAccessibleActionDescription(int i) {
            return (i == 0) ? swingfx.accessibility.AccessibleAction.CLICK : null;
        }

        @Override
        public boolean doAccessibleAction(int i) {
            if (i == 0) {
                doClick();
                return true;
            }
            return false;
        }

        @Override
        public swingfx.accessibility.AccessibleValue getAccessibleValue() {
            return this;
        }

        @Override
        public Number getCurrentAccessibleValue() {
            return (model != null && model.isSelected()) ? 1 : 0;
        }

        @Override
        public boolean setCurrentAccessibleValue(Number n) {
            if (n == null) return false;
            setSelected(n.intValue() != 0);
            return true;
        }

        @Override public Number getMinimumAccessibleValue() { return 0; }
        @Override public Number getMaximumAccessibleValue() { return 1; }
    }
}
