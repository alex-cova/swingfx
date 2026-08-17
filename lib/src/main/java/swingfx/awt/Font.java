package swingfx.awt;

import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import swingfx.awt.geom.AffineTransform;
import swingfx.awt.geom.Rectangle2D;
import swingfx.awt.font.FontRenderContext;
import swingfx.awt.font.TextAttribute;
import java.io.Serializable;
import java.text.AttributedCharacterIterator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The Font class represents fonts, which are used to render text in a visible way.
 */
public class Font extends java.awt.Font implements Serializable {
    public static final String DIALOG = "Dialog";
    public static final String DIALOG_INPUT = "DialogInput";
    public static final String SANS_SERIF = "SansSerif";
    public static final String SERIF = "Serif";
    public static final String MONOSPACED = "Monospaced";

    public static final int PLAIN = 0;
    public static final int BOLD = 1;
    public static final int ITALIC = 2;

    public static final int ROMAN_BASELINE = 0;
    public static final int CENTER_BASELINE = 1;
    public static final int HANGING_BASELINE = 2;

    public static final int TRUETYPE_FONT = 0;
    public static final int TYPE1_FONT = 1;

    protected String name;
    protected int style;
    protected int size;
    private AffineTransform transform = new AffineTransform();

    public Font(String name, int style, int size) {
        super(name != null ? name : DIALOG, (style & ~0x03) == 0 ? style : 0, size);
    }

    public Font(Font font) {
        super(font.getName(), font.getStyle(), font.getSize());
    }

    public String getName() {
        return name;
    }

    public String getFontName() {
        return name;
    }

    public String getFamily() {
        return name;
    }

    public int getStyle() {
        return style;
    }

    public int getSize() {
        return size;
    }

    public float getSize2D() {
        return pointSize;
    }

    public boolean isPlain() {
        return style == 0;
    }

    public boolean isBold() {
        return (style & BOLD) != 0;
    }

    public boolean isItalic() {
        return (style & ITALIC) != 0;
    }

    public Font deriveFont(int style, float size) {
        Font f = new Font(this.name, style, (int) size);
        f.pointSize = size;
        return f;
    }

    public Font deriveFont(int style) {
        Font f = new Font(this.name, style, this.size);
        f.pointSize = this.pointSize;
        return f;
    }

    public Font deriveFont(float size) {
        Font f = new Font(this.name, this.style, (int) size);
        f.pointSize = size;
        f.transform = new AffineTransform(this.transform);
        return f;
    }

    public Font deriveFont(Map<? extends AttributedCharacterIterator.Attribute, ?> attributes) {
        if (attributes == null || attributes.isEmpty()) {
            return this;
        }
        String family = this.name;
        int style = this.style;
        float size = this.pointSize;
        AffineTransform tx = new AffineTransform(this.transform);

        Object familyAttr = attributes.get(TextAttribute.FAMILY);
        if (familyAttr instanceof String s) {
            family = s;
        }
        Object sizeAttr = attributes.get(TextAttribute.SIZE);
        if (sizeAttr instanceof Number n) {
            size = n.floatValue();
        }
        Object weightAttr = attributes.get(TextAttribute.WEIGHT);
        if (TextAttribute.WEIGHT_BOLD.equals(weightAttr)) {
            style |= BOLD;
        }
        Object postureAttr = attributes.get(TextAttribute.POSTURE);
        if (TextAttribute.POSTURE_OBLIQUE.equals(postureAttr)) {
            style |= ITALIC;
        }
        Object transformAttr = attributes.get(TextAttribute.TRANSFORM);
        if (transformAttr instanceof AffineTransform at) {
            tx = new AffineTransform(at);
        }

        Font f = new Font(family, style, (int) size);
        f.pointSize = size;
        f.transform = tx;
        return f;
    }

    public AffineTransform getTransform() {
        return new AffineTransform(transform);
    }

    public Map<TextAttribute, Object> getAttributes() {
        Map<TextAttribute, Object> attributes = new HashMap<>();
        attributes.put(TextAttribute.FAMILY, name);
        attributes.put(TextAttribute.SIZE, pointSize);
        attributes.put(TextAttribute.WEIGHT, isBold() ? TextAttribute.WEIGHT_BOLD : TextAttribute.WEIGHT_REGULAR);
        attributes.put(TextAttribute.POSTURE, isItalic() ? TextAttribute.POSTURE_OBLIQUE : TextAttribute.POSTURE_REGULAR);
        attributes.put(TextAttribute.TRANSFORM, new AffineTransform(transform));
        return attributes;
    }

    public Rectangle2D getStringBounds(String str, FontRenderContext frc) {
        String text = str != null ? str : "";
        java.awt.Font awtFont = new java.awt.Font(name, style, size);
        java.awt.geom.AffineTransform awtTx = null;
        if (frc != null) {
            AffineTransform tx = frc.getTransform();
            awtTx = new java.awt.geom.AffineTransform(
                    tx.getScaleX(), tx.getShearY(), tx.getShearX(), tx.getScaleY(), tx.getTranslateX(), tx.getTranslateY()
            );
        }
        java.awt.font.FontRenderContext awtFrc = new java.awt.font.FontRenderContext(
                awtTx,
                frc == null || frc.isAntiAliased(),
                frc != null && frc.usesFractionalMetrics()
        );
        java.awt.geom.Rectangle2D bounds = awtFont.getStringBounds(text, awtFrc);
        return new Rectangle2D.Double(bounds.getX(), bounds.getY(), bounds.getWidth(), bounds.getHeight());
    }

    public static Font decode(String str) {
        String strName = str;
        String strStyle = "";
        String strSize = "";
        int fontSize = 12;
        int fontStyle = PLAIN;

        if (str == null) {
            return new Font(DIALOG, PLAIN, fontSize);
        }

        int lastDash = str.lastIndexOf('-');
        int lastSpace = str.lastIndexOf(' ');
        int lastSeparator = Math.max(lastDash, lastSpace);

        if (lastSeparator > 0) {
            strSize = str.substring(lastSeparator + 1);
            try {
                fontSize = Integer.parseInt(strSize);
                if (fontSize <= 0) fontSize = 12;
            } catch (NumberFormatException e) {
                lastSeparator = str.length();
            }
            str = str.substring(0, lastSeparator);
        }

        lastDash = str.lastIndexOf('-');
        lastSpace = str.lastIndexOf(' ');
        lastSeparator = Math.max(lastDash, lastSpace);

        if (lastSeparator > 0) {
            strStyle = str.substring(lastSeparator + 1).toLowerCase();
            if (strStyle.equals("bold")) {
                fontStyle = BOLD;
            } else if (strStyle.equals("italic")) {
                fontStyle = ITALIC;
            } else if (strStyle.equals("bolditalic") || strStyle.equals("bold-italic")) {
                fontStyle = BOLD | ITALIC;
            }
            strName = str.substring(0, lastSeparator);
        } else {
            strName = str;
        }

        return new Font(strName, fontStyle, fontSize);
    }

    public static Font getFont(String nm) {
        return getFont(nm, null);
    }

    public static Font getFont(String nm, Font font) {
        String str = null;
        try {
            str = System.getProperty(nm);
        } catch (SecurityException ignored) {}
        if (str == null) {
            return font;
        }
        return decode(str);
    }

    public javafx.scene.text.Font toFxFont() {
        FontWeight weight = isBold() ? FontWeight.BOLD : FontWeight.NORMAL;
        FontPosture posture = isItalic() ? FontPosture.ITALIC : FontPosture.REGULAR;
        String family = switch (name.toLowerCase()) {
            case "sansserif", "dialog" -> "System";
            case "serif" -> "Serif";
            case "monospaced", "dialoginput" -> "Monospace";
            default -> name;
        };
        javafx.scene.text.Font fxFont = javafx.scene.text.Font.font(family, weight, posture, pointSize);
        if (fxFont == null) {
            fxFont = javafx.scene.text.Font.font(pointSize);
        }
        return fxFont;
    }

    public static Font fromFxFont(javafx.scene.text.Font fxFont) {
        if (fxFont == null) return null;
        int style = PLAIN;
        String styleStr = fxFont.getStyle().toLowerCase();
        if (styleStr.contains("bold")) style |= BOLD;
        if (styleStr.contains("italic") || styleStr.contains("oblique")) style |= ITALIC;
        return new Font(fxFont.getFamily(), style, (int) Math.round(fxFont.getSize()));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Font f) {
            return size == f.size && style == f.style && Objects.equals(name, f.name);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, style, size);
    }

    @Override
    public String toString() {
        String strStyle = switch (style) {
            case BOLD -> "bold";
            case ITALIC -> "italic";
            case BOLD | ITALIC -> "bolditalic";
            default -> "plain";
        };
        return getClass().getName() + "[family=" + name + ",name=" + name + ",style=" + strStyle + ",size=" + size + "]";
    }
}
