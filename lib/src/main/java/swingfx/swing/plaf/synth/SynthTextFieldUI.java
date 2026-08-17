package swingfx.swing.plaf.synth;

import swingfx.swing.JComponent;
import swingfx.swing.plaf.ComponentUI;

public class SynthTextFieldUI extends ComponentUI {
    public static ComponentUI createUI(JComponent c) {
        return new SynthTextFieldUI();
    }
}
