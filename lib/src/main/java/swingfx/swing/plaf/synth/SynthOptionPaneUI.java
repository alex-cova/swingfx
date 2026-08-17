package swingfx.swing.plaf.synth;

import swingfx.awt.Container;
import swingfx.awt.GridBagConstraints;
import swingfx.swing.JComponent;
import swingfx.swing.plaf.ComponentUI;
import swingfx.swing.plaf.OptionPaneUI;

public class SynthOptionPaneUI extends OptionPaneUI {

    public static ComponentUI createUI(JComponent c) {
        return new SynthOptionPaneUI();
    }

    @Override
    protected Container createMessageArea() {
        return super.createMessageArea();
    }

    @Override
    protected Container createButtonArea() {
        return super.createButtonArea();
    }

    @Override
    protected void addMessageComponents(Container container, GridBagConstraints cons, Object msg, int maxll, boolean internallyCreated) {
        super.addMessageComponents(container, cons, msg, maxll, internallyCreated);
    }

    @Override
    protected void burstStringInto(Container c, String s, int maxll) {
        super.burstStringInto(c, s, maxll);
    }
}
