package swingfx.swing.plaf.synth;

import java.beans.PropertyChangeEvent;

import swingfx.swing.JComponent;
import swingfx.swing.LookAndFeel;
import swingfx.swing.UIDefaults;
import swingfx.swing.plaf.ComponentUI;

/**
 * SynthLookAndFeel provides the basis for creating a customized look and feel.
 */
public class SynthLookAndFeel extends LookAndFeel {

    private static SynthStyleFactory styleFactory;

    public SynthLookAndFeel() {}

    @Override
    public String getName() {
        return "Synth";
    }

    @Override
    public String getID() {
        return "Synth";
    }

    @Override
    public String getDescription() {
        return "Synth Look and Feel";
    }

    @Override
    public boolean isNativeLookAndFeel() {
        return false;
    }

    @Override
    public boolean isSupportedLookAndFeel() {
        return true;
    }

    public static SynthStyle getStyle(JComponent c, Region r) {
        if (styleFactory != null) {
            return styleFactory.getStyle(c, r);
        }
        return new SynthStyle();
    }

    public static Region getRegion(JComponent c) {
        return Region.PANEL;
    }

    public static ComponentUI createUI(JComponent c) {
        return new SynthUI();
    }

    /**
     * Returns whether the UI should be updated in response to the specified event.
     */
    public boolean shouldUpdateStyleOnEvent(PropertyChangeEvent ev) {
        return false;
    }

    /**
     * Returns whether the UI should be updated when the ancestor of the
     * component changes.
     */
    protected boolean shouldUpdateStyleOnAncestorChanged() {
        return false;
    }

    /**
     * Sets the SynthStyleFactory to use for generating SynthStyles.
     */
    public void setStyleFactory(SynthStyleFactory factory) {
        styleFactory = factory;
    }

    /**
     * Returns the current SynthStyleFactory.
     */
    public static SynthStyleFactory getStyleFactory() {
        return styleFactory;
    }

    /**
     * Initializes component defaults.
     */
    protected void initComponentDefaults(UIDefaults table) {
        // no-op
    }

    /**
     * Initializes class defaults.
     */
    protected void initClassDefaults(UIDefaults table) {
        // no-op
    }

    /**
     * Returns the defaults for this SynthLookAndFeel.
     */
    public synchronized UIDefaults getDefaults() {
        return new UIDefaults();
    }

    /**
     * Called by UIManager when this look and feel is installed.
     */
    public void initialize() {
        // no-op
    }
}
