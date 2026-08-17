package swingfx.swing.plaf.synth;

import swingfx.swing.JComponent;

/**
 * Factory used for obtaining SynthStyles.
 */
public abstract class SynthStyleFactory {
    public abstract SynthStyle getStyle(JComponent c, Region r);
}
