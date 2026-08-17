package swingfx.swing.plaf.synth;

import swingfx.swing.JComponent;

/**
 * An immutable context object used to provide information about a Region.
 */
public class SynthContext {

    private final JComponent component;
    private final Region region;
    private final SynthStyle style;
    private final int state;

    public SynthContext(JComponent component, Region region, SynthStyle style, int state) {
        this.component = component;
        this.region = region;
        this.style = style;
        this.state = state;
    }

    public JComponent getComponent() {
        return component;
    }

    public Region getRegion() {
        return region;
    }

    public SynthStyle getStyle() {
        return style;
    }

    public int getComponentState() {
        return state;
    }
}
