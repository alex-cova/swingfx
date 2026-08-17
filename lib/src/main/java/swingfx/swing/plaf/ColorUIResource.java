package swingfx.swing.plaf;

import swingfx.awt.Color;

/**
 * A subclass of Color that implements UIResource.
 */
public class ColorUIResource extends Color implements UIResource {

    public ColorUIResource(int r, int g, int b) {
        super(r, g, b);
    }

    public ColorUIResource(int r, int g, int b, int a) {
        super(r, g, b, a);
    }

    public ColorUIResource(int rgb) {
        super(rgb);
    }

    public ColorUIResource(float r, float g, float b) {
        super(r, g, b);
    }

    public ColorUIResource(Color c) {
        super(c != null ? c.getRGB() : 0);
    }
}
