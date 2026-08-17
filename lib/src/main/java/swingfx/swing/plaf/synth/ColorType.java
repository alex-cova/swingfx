package swingfx.swing.plaf.synth;

/**
 * A typesafe enumeration of colors that can be fetched from a style.
 */
public class ColorType {
    public static final ColorType FOREGROUND = new ColorType("Foreground");
    public static final ColorType BACKGROUND = new ColorType("Background");
    public static final ColorType TEXT_FOREGROUND = new ColorType("TextForeground");
    public static final ColorType TEXT_BACKGROUND = new ColorType("TextBackground");
    public static final ColorType FOCUS = new ColorType("Focus");

    private final String description;

    private ColorType(String desc) { this.description = desc; }

    @Override
    public String toString() { return description; }
}
