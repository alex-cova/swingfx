package swingfx.swing.plaf.synth;

import swingfx.awt.Color;
import swingfx.awt.Font;
import swingfx.awt.Insets;
import swingfx.swing.plaf.synth.SynthPainter;

/**
 * A set of style properties.
 */
public class SynthStyle {

    public SynthStyle() {}

    /**
     * Returns the color for the specified state and type.
     */
    public Color getColor(SynthContext context, ColorType type) {
        return Color.BLACK;
    }

    public Color getColorForState(SynthContext context, ColorType type) {
        return Color.BLACK;
    }

    public Font getFont(SynthContext context) {
        return new Font(Font.DIALOG, Font.PLAIN, 12);
    }

    public Insets getInsets(SynthContext context, Insets insets) {
        if (insets == null) insets = new Insets(0, 0, 0, 0);
        else insets.set(0, 0, 0, 0);
        return insets;
    }

    public SynthPainter getPainter(SynthContext context) {
        return new SynthPainter();
    }

    public Object get(SynthContext context, Object key) {
        return null;
    }

    public boolean getBoolean(SynthContext context, Object key, boolean defaultValue) {
        Object value = get(context, key);
        return (value instanceof Boolean b) ? b : defaultValue;
    }

    public int getInt(SynthContext context, Object key, int defaultValue) {
        Object value = get(context, key);
        return (value instanceof Number n) ? n.intValue() : defaultValue;
    }

    public String getString(SynthContext context, Object key, String defaultValue) {
        Object value = get(context, key);
        return (value != null) ? value.toString() : defaultValue;
    }

    /**
     * Returns true if the region is opaque.
     */
    public boolean isOpaque(SynthContext context) {
        return true;
    }
}
