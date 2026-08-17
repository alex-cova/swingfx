package swingfx.awt;

import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;

/**
 * The abstract class Image is the superclass of all classes that represent graphical images.
 */
public abstract class Image {
    public static final int SCALE_DEFAULT = 1;
    public static final int SCALE_FAST = 2;
    public static final int SCALE_SMOOTH = 4;
    public static final int SCALE_REPLICATE = 8;
    public static final int SCALE_AREA_AVERAGING = 16;

    protected javafx.scene.image.Image fxImage;

    protected Image() {}

    protected Image(javafx.scene.image.Image fxImage) {
        this.fxImage = fxImage;
    }

    public int getWidth(Object observer) {
        return getWidth();
    }

    public int getHeight(Object observer) {
        return getHeight();
    }

    public int getWidth() {
        if (fxImage != null) {
            return (int) Math.round(fxImage.getWidth());
        }
        return 0;
    }

    public int getHeight() {
        if (fxImage != null) {
            return (int) Math.round(fxImage.getHeight());
        }
        return 0;
    }

    public abstract Graphics getGraphics();

    public Image getScaledInstance(int width, int height, int hints) {
        if (fxImage == null) return this;
        // Simple scaled writable image
        javafx.scene.image.ImageView iv = new javafx.scene.image.ImageView(fxImage);
        iv.setFitWidth(width);
        iv.setFitHeight(height);
        iv.setSmooth((hints & SCALE_SMOOTH) != 0 || hints == SCALE_DEFAULT);
        javafx.scene.SnapshotParameters params = new javafx.scene.SnapshotParameters();
        params.setFill(javafx.scene.paint.Color.TRANSPARENT);
        WritableImage wi = new WritableImage(width, height);
        iv.snapshot(params, wi);
        return new BufferedImage(wi);
    }

    public javafx.scene.image.Image getFxImage() {
        return fxImage;
    }

    public void flush() {
        // No-op for garbage collection
    }
}
