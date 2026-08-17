package swingfx.awt.geom;

import java.io.Serializable;
import java.util.Objects;

/**
 * The AffineTransform class represents a 2D affine transform that performs a linear mapping from 2D coordinates to other 2D coordinates.
 */
public class AffineTransform implements Cloneable, Serializable {
    public static final int TYPE_IDENTITY = 0;
    public static final int TYPE_TRANSLATION = 1;
    public static final int TYPE_UNIFORM_SCALE = 2;
    public static final int TYPE_GENERAL_SCALE = 4;
    public static final int TYPE_MASK_SCALE = (TYPE_UNIFORM_SCALE | TYPE_GENERAL_SCALE);
    public static final int TYPE_FLIP = 64;
    public static final int TYPE_QUADRANT_ROTATION = 8;
    public static final int TYPE_GENERAL_ROTATION = 16;
    public static final int TYPE_MASK_ROTATION = (TYPE_QUADRANT_ROTATION | TYPE_GENERAL_ROTATION);
    public static final int TYPE_GENERAL_TRANSFORM = 32;

    double m00, m10;
    double m01, m11;
    double m02, m12;

    public AffineTransform() {
        m00 = m11 = 1.0;
    }

    public AffineTransform(AffineTransform Tx) {
        this.m00 = Tx.m00; this.m10 = Tx.m10;
        this.m01 = Tx.m01; this.m11 = Tx.m11;
        this.m02 = Tx.m02; this.m12 = Tx.m12;
    }

    public AffineTransform(double m00, double m10, double m01, double m11, double m02, double m12) {
        this.m00 = m00; this.m10 = m10;
        this.m01 = m01; this.m11 = m11;
        this.m02 = m02; this.m12 = m12;
    }

    public static AffineTransform getTranslateInstance(double tx, double ty) {
        AffineTransform Tx = new AffineTransform();
        Tx.setToTranslation(tx, ty);
        return Tx;
    }

    public static AffineTransform getRotateInstance(double theta) {
        AffineTransform Tx = new AffineTransform();
        Tx.setToRotation(theta);
        return Tx;
    }

    public static AffineTransform getRotateInstance(double theta, double anchorx, double anchory) {
        AffineTransform Tx = new AffineTransform();
        Tx.setToRotation(theta);
        double sin = Math.sin(theta);
        double cos = Math.cos(theta);
        Tx.m02 = anchorx * (1.0 - cos) + anchory * sin;
        Tx.m12 = anchory * (1.0 - cos) - anchorx * sin;
        return Tx;
    }

    public static AffineTransform getScaleInstance(double sx, double sy) {
        AffineTransform Tx = new AffineTransform();
        Tx.setToScale(sx, sy);
        return Tx;
    }

    public double getScaleX() { return m00; }
    public double getScaleY() { return m11; }
    public double getShearX() { return m01; }
    public double getShearY() { return m10; }
    public double getTranslateX() { return m02; }
    public double getTranslateY() { return m12; }

    public void translate(double tx, double ty) {
        concatenate(AffineTransform.getTranslateInstance(tx, ty));
    }

    public void rotate(double theta) {
        concatenate(AffineTransform.getRotateInstance(theta));
    }

    public void rotate(double theta, double anchorx, double anchory) {
        translate(anchorx, anchory);
        rotate(theta);
        translate(-anchorx, -anchory);
    }

    public void scale(double sx, double sy) {
        concatenate(AffineTransform.getScaleInstance(sx, sy));
    }

    public void setToIdentity() {
        m00 = m11 = 1.0;
        m10 = m01 = m02 = m12 = 0.0;
    }

    public void setToTranslation(double tx, double ty) {
        m00 = 1.0; m10 = 0.0;
        m01 = 0.0; m11 = 1.0;
        m02 = tx;  m12 = ty;
    }

    public void setToRotation(double theta) {
        double sin = Math.sin(theta);
        double cos = Math.cos(theta);
        m00 = cos;  m10 = sin;
        m01 = -sin; m11 = cos;
        m02 = 0.0;  m12 = 0.0;
    }

    public void setToScale(double sx, double sy) {
        m00 = sx;  m10 = 0.0;
        m01 = 0.0; m11 = sy;
        m02 = 0.0; m12 = 0.0;
    }

    public void setTransform(AffineTransform Tx) {
        this.m00 = Tx.m00; this.m10 = Tx.m10;
        this.m01 = Tx.m01; this.m11 = Tx.m11;
        this.m02 = Tx.m02; this.m12 = Tx.m12;
    }

    public void concatenate(AffineTransform Tx) {
        double M00 = this.m00;
        double M01 = this.m01;
        double M10 = this.m10;
        double M11 = this.m11;

        double T00 = Tx.m00;
        double T01 = Tx.m01;
        double T02 = Tx.m02;
        double T10 = Tx.m10;
        double T11 = Tx.m11;
        double T12 = Tx.m12;

        this.m00 = T00 * M00 + T10 * M01;
        this.m01 = T01 * M00 + T11 * M01;
        this.m02 += T02 * M00 + T12 * M01;

        this.m10 = T00 * M10 + T10 * M11;
        this.m11 = T01 * M10 + T11 * M11;
        this.m12 += T02 * M10 + T12 * M11;
    }

    public void shear(double shx, double shy) {
        concatenate(new AffineTransform(1.0, shy, shx, 1.0, 0.0, 0.0));
    }

    public void setToShear(double shx, double shy) {
        m00 = 1.0;
        m01 = shx;
        m02 = 0.0;
        m10 = shy;
        m11 = 1.0;
        m12 = 0.0;
    }

    public Point2D transform(Point2D ptSrc, Point2D ptDst) {
        if (ptDst == null) {
            if (ptSrc instanceof Point2D.Double) {
                ptDst = new Point2D.Double();
            } else {
                ptDst = new Point2D.Float();
            }
        }
        double x = ptSrc.getX();
        double y = ptSrc.getY();
        ptDst.setLocation(x * m00 + y * m01 + m02, x * m10 + y * m11 + m12);
        return ptDst;
    }

    public swingfx.awt.Shape createTransformedShape(swingfx.awt.Shape pSrc) {
        if (pSrc == null) return null;
        Rectangle2D b = pSrc.getBounds2D();
        Point2D p1 = transform(new Point2D.Double(b.getX(), b.getY()), null);
        Point2D p2 = transform(new Point2D.Double(b.getX() + b.getWidth(), b.getY() + b.getHeight()), null);
        return new Rectangle2D.Double(Math.min(p1.getX(), p2.getX()), Math.min(p1.getY(), p2.getY()),
                Math.abs(p2.getX() - p1.getX()), Math.abs(p2.getY() - p1.getY()));
    }

    @Override
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof AffineTransform Tx) {
            return (m00 == Tx.m00 && m01 == Tx.m01 && m02 == Tx.m02 &&
                    m10 == Tx.m10 && m11 == Tx.m11 && m12 == Tx.m12);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(m00, m01, m02, m10, m11, m12);
    }
}
