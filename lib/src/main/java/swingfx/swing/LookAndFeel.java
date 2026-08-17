package swingfx.swing;

import java.io.Serializable;

/**
 * LookAndFeel encapsulates the look and feel characteristics of the user interface.
 */
public abstract class LookAndFeel implements Serializable {

    protected UIDefaults defaults = new UIDefaults();

    public abstract String getName();

    public abstract String getID();

    public abstract String getDescription();

    public abstract boolean isNativeLookAndFeel();

    public abstract boolean isSupportedLookAndFeel();

    public UIDefaults getDefaults() {
        return defaults;
    }

    public void initialize() {
        defaults = new UIDefaults();
        initClassDefaults(defaults);
        initComponentDefaults(defaults);
    }

    public void uninitialize() {
    }

    protected void initClassDefaults(UIDefaults table) {}

    protected void initComponentDefaults(UIDefaults table) {}
}
