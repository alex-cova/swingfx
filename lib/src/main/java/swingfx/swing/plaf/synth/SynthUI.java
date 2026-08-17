package swingfx.swing.plaf.synth;

import swingfx.swing.JComponent;
import swingfx.swing.plaf.ComponentUI;

public class SynthUI extends ComponentUI implements SynthConstants {
    public static ComponentUI createUI(JComponent c) {
        return new SynthUI();
    }
}
