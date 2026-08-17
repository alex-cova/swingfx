package swingfx.awt.font;

import swingfx.awt.Font;
import swingfx.awt.Rectangle;
import swingfx.awt.Shape;
import swingfx.awt.geom.AffineTransform;
import swingfx.awt.geom.Point2D;
import swingfx.awt.geom.Rectangle2D;

/**
 * A GlyphVector object is a collection of glyphs containing geometric information
 * for the placement of each glyph in a transformed coordinate space.
 */
public abstract class GlyphVector implements Cloneable {

    public abstract Font getFont();

    public abstract FontRenderContext getFontRenderContext();

    public abstract int getNumGlyphs();

    public abstract int getGlyphCode(int glyphIndex);

    public abstract int[] getGlyphCodes(int beginGlyphIndex, int numEntries, int[] codeReturn);

    public abstract Rectangle2D getLogicalBounds();

    public abstract Rectangle2D getVisualBounds();

    public abstract Rectangle getPixelBounds(FontRenderContext renderFRC, float x, float y);

    public abstract Shape getOutline();

    public abstract Shape getOutline(float x, float y);

    public abstract Shape getGlyphOutline(int glyphIndex);

    public Shape getGlyphOutline(int glyphIndex, float x, float y) {
        Shape s = getGlyphOutline(glyphIndex);
        AffineTransform tx = AffineTransform.getTranslateInstance(x, y);
        return tx.createTransformedShape(s);
    }

    public abstract Point2D getGlyphPosition(int glyphIndex);

    public abstract void setGlyphPosition(int glyphIndex, Point2D newPos);

    public abstract AffineTransform getGlyphTransform(int glyphIndex);

    public abstract void setGlyphTransform(int glyphIndex, AffineTransform newTX);
}
