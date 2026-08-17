package swingfx.swing.plaf;

import swingfx.awt.Font;

/**
 * A subclass of Font that implements UIResource.
 */
public class FontUIResource extends Font implements UIResource {

    public FontUIResource(String name, int style, int size) {
        super(name, style, size);
    }

    public FontUIResource(Font font) {
        super(font != null ? font.getName() : Font.DIALOG, font != null ? font.getStyle() : Font.PLAIN, font != null ? font.getSize() : 12);
    }
}
