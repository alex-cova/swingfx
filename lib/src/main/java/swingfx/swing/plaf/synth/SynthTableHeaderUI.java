package swingfx.swing.plaf.synth;

import swingfx.swing.CellRendererPane;
import swingfx.swing.JComponent;
import swingfx.swing.plaf.ComponentUI;
import swingfx.swing.table.JTableHeader;

public class SynthTableHeaderUI extends ComponentUI {

    public static ComponentUI createUI(JComponent c) {
        return new SynthTableHeaderUI();
    }

    protected JTableHeader header;
    protected CellRendererPane rendererPane;

    protected void installDefaults() {}

    protected void installListeners() {}

    protected void installKeyboardActions() {}
}
