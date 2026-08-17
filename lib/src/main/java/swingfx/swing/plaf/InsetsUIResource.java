package swingfx.swing.plaf;

import swingfx.awt.Insets;

/**
 * A subclass of Insets that implements UIResource.
 */
public class InsetsUIResource extends Insets implements UIResource {

    public InsetsUIResource(int top, int left, int bottom, int right) {
        super(top, left, bottom, right);
    }
}
