package swingfx.awt;

import swingfx.awt.geom.Rectangle2D;

/**
 * The TexturePaint class provides a way to fill a Shape with an image.
 */
public class TexturePaint implements Paint {
    private final BufferedImage txtr;
    private final Rectangle2D.Double anchor;

    public TexturePaint(BufferedImage txtr, Rectangle2D anchor) {
        this.txtr = txtr;
        this.anchor = new Rectangle2D.Double(anchor.getX(), anchor.getY(), anchor.getWidth(), anchor.getHeight());
    }

    public BufferedImage getImage() { return txtr; }
    public Rectangle2D getAnchorRect() { return (Rectangle2D) anchor.clone(); }

    @Override
    public int getTransparency() {
        return (txtr == null) ? 1 : 3;
    }
}
