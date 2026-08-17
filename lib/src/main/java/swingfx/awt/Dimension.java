package swingfx.awt;

import java.io.Serializable;
import java.util.Objects;

/**
 * Encapsulates the width and height of a component in a single object.
 */
public class Dimension implements Serializable, Cloneable {
    public int width;
    public int height;

    public Dimension() {
        this(0, 0);
    }

    public Dimension(Dimension d) {
        this(d == null ? 0 : d.width, d == null ? 0 : d.height);
    }

    public Dimension(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setSize(double width, double height) {
        this.width = (int) Math.ceil(width);
        this.height = (int) Math.ceil(height);
    }

    public void setSize(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setSize(Dimension d) {
        setSize(d.width, d.height);
    }

    public Dimension getSize() {
        return new Dimension(width, height);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Dimension d) {
            return (width == d.width) && (height == d.height);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(width, height);
    }

    @Override
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            return new Dimension(width, height);
        }
    }

    @Override
    public String toString() {
        return getClass().getName() + "[width=" + width + ",height=" + height + "]";
    }
}
