package swingfx.core;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;
import swingfx.awt.*;
import swingfx.awt.font.FontRenderContext;
import swingfx.awt.geom.*;
import swingfx.awt.image.BufferedImageOp;
import swingfx.awt.image.ImageObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A comprehensive implementation of Graphics2D that renders directly onto a JavaFX GraphicsContext.
 */
public class FxGraphics2D extends Graphics2D {

    private final GraphicsContext gc;
    private final BufferedImage backingImage;
    private Color currentColor = Color.BLACK;
    private Color backgroundColor = Color.WHITE;
    private Paint currentPaint = Color.BLACK;
    private Font currentFont = new Font(Font.DIALOG, Font.PLAIN, 12);
    private Stroke currentStroke = new BasicStroke(1.0f);
    private Composite currentComposite = AlphaComposite.SrcOver;
    private Shape currentClip;
    private AffineTransform transform = new AffineTransform();
    private RenderingHints renderingHints = new RenderingHints(null);

    public FxGraphics2D(GraphicsContext gc) {
        this(gc, null);
    }

    public FxGraphics2D(GraphicsContext gc, BufferedImage backingImage) {
        this.gc = gc;
        this.backingImage = backingImage;
        syncContext();
    }

    private void syncContext() {
        if (gc == null) return;
        applyPaint(currentPaint);
        if (currentFont != null) {
            gc.setFont(currentFont.toFxFont());
        }
        applyStroke(currentStroke);
        applyComposite(currentComposite);
    }

    @Override
    public Graphics create() {
        FxGraphics2D copy = new FxGraphics2D(gc, backingImage);
        copy.currentColor = currentColor;
        copy.backgroundColor = backgroundColor;
        copy.currentPaint = currentPaint;
        copy.currentFont = currentFont;
        copy.currentStroke = currentStroke;
        copy.currentComposite = currentComposite;
        copy.currentClip = currentClip;
        copy.transform = new AffineTransform(transform);
        copy.renderingHints = (RenderingHints) renderingHints.clone();
        if (gc != null) {
            gc.save();
        }
        return copy;
    }

    @Override
    public void translate(int x, int y) {
        translate((double) x, (double) y);
    }

    @Override
    public void translate(double tx, double ty) {
        transform.translate(tx, ty);
        if (gc != null) gc.translate(tx, ty);
    }

    @Override
    public void rotate(double theta) {
        transform.rotate(theta);
        if (gc != null) gc.rotate(Math.toDegrees(theta));
    }

    @Override
    public void rotate(double theta, double x, double y) {
        transform.rotate(theta, x, y);
        translate(x, y);
        rotate(theta);
        translate(-x, -y);
    }

    @Override
    public void scale(double sx, double sy) {
        transform.scale(sx, sy);
        if (gc != null) gc.scale(sx, sy);
    }

    @Override
    public void shear(double shx, double shy) {
        transform.shear(shx, shy);
    }

    @Override
    public void transform(AffineTransform Tx) {
        transform.concatenate(Tx);
    }

    @Override
    public void setTransform(AffineTransform Tx) {
        this.transform = new AffineTransform(Tx);
    }

    @Override
    public AffineTransform getTransform() {
        return new AffineTransform(transform);
    }

    @Override
    public FontRenderContext getFontRenderContext() {
        return new FontRenderContext(getTransform(), true, true);
    }

    @Override
    public Color getColor() {
        return currentColor;
    }

    @Override
    public void setColor(Color c) {
        if (c == null) return;
        this.currentColor = c;
        this.currentPaint = c;
        if (gc != null) {
            gc.setFill(c.toFxColor());
            gc.setStroke(c.toFxColor());
        }
    }

    @Override
    public void setPaint(Paint paint) {
        if (paint == null) return;
        this.currentPaint = paint;
        if (paint instanceof Color c) {
            this.currentColor = c;
        }
        applyPaint(paint);
    }

    @Override
    public Paint getPaint() {
        return currentPaint;
    }

    private void applyPaint(Paint paint) {
        if (gc == null || paint == null) return;
        if (paint instanceof Color c) {
            gc.setFill(c.toFxColor());
            gc.setStroke(c.toFxColor());
        } else if (paint instanceof GradientPaint gp) {
            LinearGradient lg = new LinearGradient(
                    gp.getPoint1().getX(), gp.getPoint1().getY(),
                    gp.getPoint2().getX(), gp.getPoint2().getY(),
                    false,
                    gp.isCyclic() ? CycleMethod.REFLECT : CycleMethod.NO_CYCLE,
                    new Stop(0, gp.getColor1().toFxColor()),
                    new Stop(1, gp.getColor2().toFxColor())
            );
            gc.setFill(lg);
            gc.setStroke(lg);
        } else if (paint instanceof LinearGradientPaint lgp) {
            List<Stop> stops = new ArrayList<>();
            float[] fractions = lgp.getFractions();
            Color[] colors = lgp.getColors();
            for (int i = 0; i < fractions.length; i++) {
                stops.add(new Stop(fractions[i], colors[i].toFxColor()));
            }
            LinearGradient lg = new LinearGradient(
                    lgp.getStartPoint().getX(), lgp.getStartPoint().getY(),
                    lgp.getEndPoint().getX(), lgp.getEndPoint().getY(),
                    false, CycleMethod.NO_CYCLE, stops
            );
            gc.setFill(lg);
            gc.setStroke(lg);
        } else if (paint instanceof RadialGradientPaint rgp) {
            List<Stop> stops = new ArrayList<>();
            float[] fractions = rgp.getFractions();
            Color[] colors = rgp.getColors();
            for (int i = 0; i < fractions.length; i++) {
                stops.add(new Stop(fractions[i], colors[i].toFxColor()));
            }
            RadialGradient rg = new RadialGradient(
                    0, 0,
                    rgp.getCenterPoint().getX(), rgp.getCenterPoint().getY(),
                    rgp.getRadius(),
                    false, CycleMethod.NO_CYCLE, stops
            );
            gc.setFill(rg);
            gc.setStroke(rg);
        } else if (paint instanceof TexturePaint tp && tp.getImage() != null && tp.getImage().getFxImage() != null) {
            javafx.scene.paint.ImagePattern ip = new javafx.scene.paint.ImagePattern(
                    tp.getImage().getFxImage(),
                    tp.getAnchorRect().getX(), tp.getAnchorRect().getY(),
                    tp.getAnchorRect().getWidth(), tp.getAnchorRect().getHeight(),
                    false
            );
            gc.setFill(ip);
            gc.setStroke(ip);
        }
    }

    @Override
    public void setPaintMode() {
        setComposite(AlphaComposite.SrcOver);
    }

    @Override
    public void setXORMode(Color c1) {
        setComposite(AlphaComposite.Xor);
    }

    @Override
    public Font getFont() {
        return currentFont;
    }

    @Override
    public void setFont(Font font) {
        if (font == null) return;
        this.currentFont = font;
        if (gc != null) {
            gc.setFont(font.toFxFont());
        }
    }

    @Override
    public FontMetrics getFontMetrics(Font f) {
        return new FontMetrics(f != null ? f : currentFont);
    }

    @Override
    public Rectangle getClipBounds() {
        if (currentClip != null) {
            return currentClip.getBounds();
        }
        return null;
    }

    @Override
    public void clipRect(int x, int y, int width, int height) {
        Rectangle r = new Rectangle(x, y, width, height);
        if (currentClip == null) {
            setClip(r);
        } else {
            setClip(currentClip.getBounds().intersection(r));
        }
    }

    @Override
    public void setClip(int x, int y, int width, int height) {
        setClip(new Rectangle(x, y, width, height));
    }

    @Override
    public Shape getClip() {
        return currentClip;
    }

    @Override
    public void setClip(Shape clip) {
        this.currentClip = clip;
        if (gc != null && clip != null) {
            Rectangle r = clip.getBounds();
            gc.beginPath();
            gc.rect(r.x, r.y, r.width, r.height);
            gc.clip();
        }
    }

    @Override
    public void clip(Shape s) {
        if (currentClip == null) {
            setClip(s);
        } else {
            setClip(currentClip.getBounds().intersection(s.getBounds()));
        }
    }

    @Override
    public void copyArea(int x, int y, int width, int height, int dx, int dy) {}

    @Override
    public void drawLine(int x1, int y1, int x2, int y2) {
        if (gc != null) {
            gc.strokeLine(x1 + 0.5, y1 + 0.5, x2 + 0.5, y2 + 0.5);
        }
    }

    @Override
    public void fillRect(int x, int y, int width, int height) {
        if (gc != null) {
            gc.fillRect(x, y, width, height);
        }
    }

    @Override
    public void clearRect(int x, int y, int width, int height) {
        if (gc != null) {
            gc.clearRect(x, y, width, height);
        }
    }

    @Override
    public void drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        if (gc != null) {
            gc.strokeRoundRect(x + 0.5, y + 0.5, width, height, arcWidth, arcHeight);
        }
    }

    @Override
    public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        if (gc != null) {
            gc.fillRoundRect(x, y, width, height, arcWidth, arcHeight);
        }
    }

    @Override
    public void drawOval(int x, int y, int width, int height) {
        if (gc != null) {
            gc.strokeOval(x + 0.5, y + 0.5, width, height);
        }
    }

    @Override
    public void fillOval(int x, int y, int width, int height) {
        if (gc != null) {
            gc.fillOval(x, y, width, height);
        }
    }

    @Override
    public void drawArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        if (gc != null) {
            gc.strokeArc(x, y, width, height, startAngle, arcAngle, ArcType.OPEN);
        }
    }

    @Override
    public void fillArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        if (gc != null) {
            gc.fillArc(x, y, width, height, startAngle, arcAngle, ArcType.ROUND);
        }
    }

    @Override
    public void drawPolyline(int[] xPoints, int[] yPoints, int nPoints) {
        if (gc != null && nPoints > 0) {
            double[] x = new double[nPoints];
            double[] y = new double[nPoints];
            for (int i = 0; i < nPoints; i++) {
                x[i] = xPoints[i] + 0.5;
                y[i] = yPoints[i] + 0.5;
            }
            gc.strokePolyline(x, y, nPoints);
        }
    }

    @Override
    public void drawPolygon(int[] xPoints, int[] yPoints, int nPoints) {
        if (gc != null && nPoints > 0) {
            double[] x = new double[nPoints];
            double[] y = new double[nPoints];
            for (int i = 0; i < nPoints; i++) {
                x[i] = xPoints[i] + 0.5;
                y[i] = yPoints[i] + 0.5;
            }
            gc.strokePolygon(x, y, nPoints);
        }
    }

    @Override
    public void fillPolygon(int[] xPoints, int[] yPoints, int nPoints) {
        if (gc != null && nPoints > 0) {
            double[] x = new double[nPoints];
            double[] y = new double[nPoints];
            for (int i = 0; i < nPoints; i++) {
                x[i] = xPoints[i];
                y[i] = yPoints[i];
            }
            gc.fillPolygon(x, y, nPoints);
        }
    }

    @Override
    public void drawString(String str, int x, int y) {
        if (str != null && gc != null) {
            gc.fillText(str, x, y);
        }
    }

    @Override
    public void drawString(String str, float x, float y) {
        if (str != null && gc != null) {
            gc.fillText(str, x, y);
        }
    }

    public void draw3DRect(int x, int y, int width, int height, boolean raised) {
        Color c = getColor();
        Color brighter = c.brighter();
        Color darker = c.darker();

        setColor(raised ? brighter : darker);
        drawLine(x, y, x, y + height);
        drawLine(x + 1, y, x + width - 1, y);
        setColor(raised ? darker : brighter);
        drawLine(x + 1, y + height, x + width, y + height);
        drawLine(x + width, y, x + width, y + height - 1);
        setColor(c);
    }

    public void fill3DRect(int x, int y, int width, int height, boolean raised) {
        Color c = getColor();
        Color brighter = c.brighter();
        Color darker = c.darker();

        if (!raised) {
            setColor(darker);
        }
        fillRect(x + 1, y + 1, width - 2, height - 2);
        setColor(raised ? brighter : darker);
        drawLine(x, y, x, y + height - 1);
        drawLine(x + 1, y, x + width - 2, y);
        setColor(raised ? darker : brighter);
        drawLine(x + 1, y + height - 1, x + width - 1, y + height - 1);
        drawLine(x + width - 1, y, x + width - 1, y + height - 2);
        setColor(c);
    }

    @Override
    public boolean drawImage(swingfx.awt.Image img, int x, int y, Object observer) {
        if (img != null && img.getFxImage() != null && gc != null) {
            gc.drawImage(img.getFxImage(), x, y);
            return true;
        }
        return false;
    }

    @Override
    public boolean drawImage(swingfx.awt.Image img, int x, int y, int width, int height, Object observer) {
        if (img != null && img.getFxImage() != null && gc != null) {
            gc.drawImage(img.getFxImage(), x, y, width, height);
            return true;
        }
        return false;
    }

    public boolean drawImage(swingfx.awt.Image img, int x, int y, Color bgcolor, Object observer) {
        if (img != null) {
            if (bgcolor != null) {
                Color old = getColor();
                setColor(bgcolor);
                fillRect(x, y, img.getWidth(null), img.getHeight(null));
                setColor(old);
            }
            return drawImage(img, x, y, observer);
        }
        return false;
    }

    public boolean drawImage(swingfx.awt.Image img, int dx1, int dy1, int dx2, int dy2,
                             int sx1, int sy1, int sx2, int sy2, Object observer) {
        if (img != null && img.getFxImage() != null && gc != null) {
            int sw = Math.abs(sx2 - sx1);
            int sh = Math.abs(sy2 - sy1);
            int dw = Math.abs(dx2 - dx1);
            int dh = Math.abs(dy2 - dy1);
            gc.drawImage(img.getFxImage(), sx1, sy1, sw, sh, dx1, dy1, dw, dh);
            return true;
        }
        return false;
    }

    public void drawImage(BufferedImage img, BufferedImageOp op, int x, int y) {
        if (op != null) {
            BufferedImage filtered = op.filter(img, null);
            drawImage(filtered, x, y, null);
        } else {
            drawImage(img, x, y, null);
        }
    }

    @Override
    public boolean drawImage(swingfx.awt.Image img, AffineTransform xform, Object obs) {
        if (img != null) {
            AffineTransform old = getTransform();
            if (xform != null) {
                transform(xform);
            }
            boolean res = drawImage(img, 0, 0, obs);
            setTransform(old);
            return res;
        }
        return false;
    }

    @Override
    public void draw(Shape s) {
        if (s == null || gc == null) return;
        if (s instanceof Line2D l) {
            drawLine((int) l.getX1(), (int) l.getY1(), (int) l.getX2(), (int) l.getY2());
        } else if (s instanceof Rectangle2D r) {
            drawRect((int) r.getX(), (int) r.getY(), (int) r.getWidth(), (int) r.getHeight());
        } else if (s instanceof RoundRectangle2D rr) {
            drawRoundRect((int) rr.getX(), (int) rr.getY(), (int) rr.getWidth(), (int) rr.getHeight(),
                    (int) rr.getArcWidth(), (int) rr.getArcHeight());
        } else if (s instanceof Ellipse2D el) {
            drawOval((int) el.getX(), (int) el.getY(), (int) el.getWidth(), (int) el.getHeight());
        } else if (s instanceof Arc2D arc) {
            drawArc((int) arc.getX(), (int) arc.getY(), (int) arc.getWidth(), (int) arc.getHeight(),
                    (int) arc.getAngleStart(), (int) arc.getAngleExtent());
        } else if (s instanceof Polygon poly) {
            drawPolygon(poly);
        } else if (s instanceof Path2D path) {
            renderPath(path, false);
        } else {
            Rectangle r = s.getBounds();
            drawRect(r.x, r.y, r.width, r.height);
        }
    }

    @Override
    public void fill(Shape s) {
        if (s == null || gc == null) return;
        if (s instanceof Rectangle2D r) {
            fillRect((int) r.getX(), (int) r.getY(), (int) r.getWidth(), (int) r.getHeight());
        } else if (s instanceof RoundRectangle2D rr) {
            fillRoundRect((int) rr.getX(), (int) rr.getY(), (int) rr.getWidth(), (int) rr.getHeight(),
                    (int) rr.getArcWidth(), (int) rr.getArcHeight());
        } else if (s instanceof Ellipse2D el) {
            fillOval((int) el.getX(), (int) el.getY(), (int) el.getWidth(), (int) el.getHeight());
        } else if (s instanceof Arc2D arc) {
            fillArc((int) arc.getX(), (int) arc.getY(), (int) arc.getWidth(), (int) arc.getHeight(),
                    (int) arc.getAngleStart(), (int) arc.getAngleExtent());
        } else if (s instanceof Polygon poly) {
            fillPolygon(poly);
        } else if (s instanceof Path2D path) {
            renderPath(path, true);
        } else {
            Rectangle r = s.getBounds();
            fillRect(r.x, r.y, r.width, r.height);
        }
    }

    private void renderPath(Path2D path, boolean fill) {
        if (gc == null || path == null) return;
        gc.beginPath();
        for (Path2D.PathSegment seg : path.getSegments()) {
            double[] c = seg.coords();
            switch (seg.type()) {
                case MOVE_TO -> gc.moveTo(c[0], c[1]);
                case LINE_TO -> gc.lineTo(c[0], c[1]);
                case QUAD_TO -> gc.quadraticCurveTo(c[0], c[1], c[2], c[3]);
                case CURVE_TO -> gc.bezierCurveTo(c[0], c[1], c[2], c[3], c[4], c[5]);
                case CLOSE -> gc.closePath();
            }
        }
        if (fill) gc.fill();
        else gc.stroke();
    }

    @Override
    public void setStroke(Stroke s) {
        this.currentStroke = s;
        applyStroke(s);
    }

    private void applyStroke(Stroke s) {
        if (s instanceof BasicStroke bs && gc != null) {
            gc.setLineWidth(bs.getLineWidth());
            gc.setLineCap(switch (bs.getEndCap()) {
                case BasicStroke.CAP_BUTT -> StrokeLineCap.BUTT;
                case BasicStroke.CAP_ROUND -> StrokeLineCap.ROUND;
                default -> StrokeLineCap.SQUARE;
            });
            gc.setLineJoin(switch (bs.getLineJoin()) {
                case BasicStroke.JOIN_BEVEL -> StrokeLineJoin.BEVEL;
                case BasicStroke.JOIN_ROUND -> StrokeLineJoin.ROUND;
                default -> StrokeLineJoin.MITER;
            });
            gc.setMiterLimit(bs.getMiterLimit());
            float[] dash = bs.getDashArray();
            if (dash != null && dash.length > 0) {
                double[] fxDash = new double[dash.length];
                for (int i = 0; i < dash.length; i++) fxDash[i] = dash[i];
                gc.setLineDashes(fxDash);
                gc.setLineDashOffset(bs.getDashPhase());
            } else {
                gc.setLineDashes((double[]) null);
            }
        }
    }

    @Override
    public Stroke getStroke() {
        return currentStroke;
    }

    @Override
    public void setRenderingHint(RenderingHints.Key hintKey, Object hintValue) {
        renderingHints.put(hintKey, hintValue);
    }

    @Override
    public Object getRenderingHint(RenderingHints.Key hintKey) {
        return renderingHints.get(hintKey);
    }

    @Override
    public void setRenderingHints(Map<?, ?> hints) {
        this.renderingHints = new RenderingHints(null);
        this.renderingHints.putAll(hints);
    }

    @Override
    public void addRenderingHints(Map<?, ?> hints) {
        this.renderingHints.putAll(hints);
    }

    @Override
    public RenderingHints getRenderingHints() {
        return (RenderingHints) renderingHints.clone();
    }

    @Override
    public void setBackground(Color color) {
        this.backgroundColor = color;
    }

    @Override
    public Color getBackground() {
        return backgroundColor;
    }

    @Override
    public void setComposite(Composite comp) {
        this.currentComposite = comp;
        applyComposite(comp);
    }

    private void applyComposite(Composite comp) {
        if (comp instanceof AlphaComposite ac && gc != null) {
            gc.setGlobalAlpha(ac.getAlpha());
        }
    }

    @Override
    public Composite getComposite() {
        return currentComposite;
    }

    @Override
    public void dispose() {
        if (gc != null) {
            try {
                gc.restore();
            } catch (Exception ignored) {}
        }
    }
}
