package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.awt.Image;
import swingfx.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.Serializable;
import java.net.URL;

/**
 * An implementation of the Icon interface that paints Icons from Images.
 */
public class ImageIcon implements Icon, Serializable {

    private Image image;
    private String description;

    public ImageIcon() {}

    public ImageIcon(String filename) {
        this(filename, filename);
    }

    public ImageIcon(String filename, String description) {
        this.description = description;
        try {
            File f = new File(filename);
            if (f.exists()) {
                this.image = new BufferedImage(new javafx.scene.image.WritableImage(
                        new javafx.scene.image.Image(f.toURI().toString()).getPixelReader(),
                        (int) new javafx.scene.image.Image(f.toURI().toString()).getWidth(),
                        (int) new javafx.scene.image.Image(f.toURI().toString()).getHeight()
                ));
            } else {
                // Try classpath resource
                URL url = getClass().getResource(filename.startsWith("/") ? filename : "/" + filename);
                if (url != null) {
                    javafx.scene.image.Image fxImg = new javafx.scene.image.Image(url.toExternalForm());
                    this.image = new Image(fxImg) {
                        @Override public Graphics getGraphics() { return null; }
                    };
                }
            }
        } catch (Exception ignored) {}
    }

    public ImageIcon(URL location) {
        this(location, location != null ? location.toExternalForm() : null);
    }

    public ImageIcon(URL location, String description) {
        this.description = description;
        if (location != null) {
            try {
                javafx.scene.image.Image fxImg = new javafx.scene.image.Image(location.toExternalForm());
                this.image = new Image(fxImg) {
                    @Override public Graphics getGraphics() { return null; }
                };
            } catch (Exception ignored) {}
        }
    }

    public ImageIcon(Image image) {
        this(image, null);
    }

    public ImageIcon(Image image, String description) {
        this.image = image;
        this.description = description;
    }

    public ImageIcon(BufferedImage image) {
        this((Image) image, null);
    }

    public ImageIcon(byte[] imageData) {
        this(imageData, null);
    }

    public ImageIcon(byte[] imageData, String description) {
        this.description = description;
        if (imageData != null && imageData.length > 0) {
            try {
                javafx.scene.image.Image fxImg = new javafx.scene.image.Image(new ByteArrayInputStream(imageData));
                this.image = new Image(fxImg) {
                    @Override public Graphics getGraphics() { return null; }
                };
            } catch (Exception ignored) {}
        }
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public int getIconWidth() {
        return image != null ? image.getWidth() : 0;
    }

    @Override
    public int getIconHeight() {
        return image != null ? image.getHeight() : 0;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        if (image != null && g != null) {
            g.drawImage(image, x, y, null);
        }
    }

    public swingfx.awt.image.ImageObserver getImageObserver() {
        return null;
    }
}
