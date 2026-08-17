package swingfx.swing.plaf;

import swingfx.awt.Container;
import swingfx.awt.Dimension;
import swingfx.awt.GridBagConstraints;
import swingfx.swing.Icon;
import swingfx.swing.JComponent;
import swingfx.swing.JOptionPane;

/**
 * Pluggable look and feel interface for JOptionPane.
 */
public abstract class OptionPaneUI extends ComponentUI {

    protected JOptionPane optionPane;
    protected Dimension minimumSize;
    protected JComponent initialFocusComponent;
    protected swingfx.awt.Component inputComponent;
    protected boolean hasCustomComponents;

    @Override
    public void installUI(JComponent c) {
        if (c instanceof JOptionPane pane) {
            optionPane = pane;
        }
        installDefaults();
        installComponents();
        installListeners();
        installKeyboardActions();
    }

    @Override
    public void uninstallUI(JComponent c) {
        optionPane = null;
        initialFocusComponent = null;
        inputComponent = null;
    }

    protected void installDefaults() {}

    protected void installComponents() {}

    protected void installListeners() {}

    protected void installKeyboardActions() {}

    protected Icon getIcon() {
        return optionPane != null ? optionPane.getIcon() : null;
    }

    protected Object getMessage() {
        return optionPane != null ? optionPane.getMessage() : null;
    }

    protected int getMaxCharactersPerLineCount() {
        return optionPane != null ? optionPane.getMaxCharactersPerLineCount() : Integer.MAX_VALUE;
    }

    protected Container createMessageArea() {
        return new swingfx.swing.JPanel();
    }

    protected Container createButtonArea() {
        return new swingfx.swing.JPanel();
    }

    protected void addMessageComponents(Container container, GridBagConstraints cons, Object msg, int maxll, boolean internallyCreated) {}

    protected void burstStringInto(Container c, String s, int maxll) {}

    public void selectInitialValue(JOptionPane op) {}
}
