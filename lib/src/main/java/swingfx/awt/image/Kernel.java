package swingfx.awt.image;

/**
 * The Kernel class defines a matrix that describes how a specified pixel and its surrounding pixels
 * affect the value calculated for the output pixel in a filtering operation.
 */
public class Kernel implements Cloneable {
    private final int width;
    private final int height;
    private final float[] data;

    public Kernel(int width, int height, float[] data) {
        this.width = width;
        this.height = height;
        int len = width * height;
        if (data.length < len) {
            throw new IllegalArgumentException("Data array too small (is " + data.length + " and should be " + len + ")");
        }
        this.data = new float[len];
        System.arraycopy(data, 0, this.data, 0, len);
    }

    public final int getXOrigin() {
        return (width - 1) / 2;
    }

    public final int getYOrigin() {
        return (height - 1) / 2;
    }

    public final int getWidth() {
        return width;
    }

    public final int getHeight() {
        return height;
    }

    public final float[] getKernelData(float[] data) {
        if (data == null) {
            data = new float[this.data.length];
        } else if (data.length < this.data.length) {
            throw new IllegalArgumentException("Data array too small");
        }
        System.arraycopy(this.data, 0, data, 0, this.data.length);
        return data;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }
}
