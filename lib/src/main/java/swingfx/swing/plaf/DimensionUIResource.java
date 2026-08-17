package swingfx.swing.plaf;

import swingfx.awt.Dimension;

/**
 * A subclass of Dimension that implements UIResource.
 */
public class DimensionUIResource extends Dimension implements UIResource {

    public DimensionUIResource(int width, int height) {
        super(width, height);
    }
}
