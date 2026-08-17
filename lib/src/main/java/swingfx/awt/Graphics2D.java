package swingfx.awt;

import swingfx.awt.geom.AffineTransform;
import swingfx.awt.font.FontRenderContext;
import java.util.Map;

/**
 * This Graphics2D class extends the Graphics class to provide more sophisticated control over geometry,
 * coordinate transformations, color management, and text layout.
 */
public abstract class Graphics2D extends Graphics {

    protected Graphics2D() {}

    public abstract void draw(Shape s);

    public abstract void fill(Shape s);

    public abstract void drawString(String str, float x, float y);

    public abstract void setPaint(Paint paint);

    public abstract Paint getPaint();

    public abstract void setStroke(Stroke s);

    public abstract Stroke getStroke();

    public abstract void setRenderingHint(RenderingHints.Key hintKey, Object hintValue);

    public abstract Object getRenderingHint(RenderingHints.Key hintKey);

    public abstract void setRenderingHints(Map<?, ?> hints);

    public abstract void addRenderingHints(Map<?, ?> hints);

    public abstract RenderingHints getRenderingHints();

    public abstract void translate(double tx, double ty);

    public abstract void rotate(double theta);

    public abstract void rotate(double theta, double x, double y);

    public abstract void scale(double sx, double sy);

    public abstract void shear(double shx, double shy);

    public abstract void transform(AffineTransform Tx);

    public abstract void setTransform(AffineTransform Tx);

    public abstract AffineTransform getTransform();

    public abstract void setBackground(Color color);

    public abstract Color getBackground();

    public abstract void setComposite(Composite comp);

    public abstract Composite getComposite();

    public abstract void clip(Shape s);

    public abstract boolean drawImage(Image img, AffineTransform xform, Object observer);

    public abstract void drawImage(BufferedImage img, swingfx.awt.image.BufferedImageOp op, int x, int y);

    public abstract FontRenderContext getFontRenderContext();
}
