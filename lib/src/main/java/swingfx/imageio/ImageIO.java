package swingfx.imageio;

import swingfx.awt.image.AwtImages;
import swingfx.awt.image.BufferedImage;
import swingfx.awt.image.RenderedImage;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.ImageOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;

/**
 * A class containing static methods for locating ImageReaders and ImageWriters, and performing simple encoding and decoding.
 */
public final class ImageIO {

    private ImageIO() {}

    public static BufferedImage read(File input) throws IOException {
        java.awt.image.BufferedImage b = javax.imageio.ImageIO.read(input);
        return fromAwt(b);
    }

    public static BufferedImage read(InputStream input) throws IOException {
        java.awt.image.BufferedImage b = javax.imageio.ImageIO.read(input);
        return fromAwt(b);
    }

    public static BufferedImage read(URL input) throws IOException {
        java.awt.image.BufferedImage b = javax.imageio.ImageIO.read(input);
        return fromAwt(b);
    }

    public static BufferedImage read(ImageInputStream stream) throws IOException {
        java.awt.image.BufferedImage b = javax.imageio.ImageIO.read(stream);
        return fromAwt(b);
    }

    public static boolean write(RenderedImage im, String formatName, File output) throws IOException {
        if (im == null || output == null) return false;
        return javax.imageio.ImageIO.write(toAwt(im), formatName, output);
    }

    public static boolean write(RenderedImage im, String formatName, OutputStream output) throws IOException {
        if (im == null || output == null) return false;
        return javax.imageio.ImageIO.write(toAwt(im), formatName, output);
    }

    public static boolean write(RenderedImage im, String formatName, ImageOutputStream output) throws IOException {
        if (im == null || output == null) return false;
        return javax.imageio.ImageIO.write(toAwt(im), formatName, output);
    }

    public static boolean write(BufferedImage im, String formatName, File output) throws IOException {
        return write((RenderedImage) im, formatName, output);
    }

    public static boolean write(BufferedImage im, String formatName, OutputStream output) throws IOException {
        return write((RenderedImage) im, formatName, output);
    }

    public static ImageOutputStream createImageOutputStream(OutputStream output) throws IOException {
        return javax.imageio.ImageIO.createImageOutputStream(output);
    }

    public static ImageInputStream createImageInputStream(InputStream input) throws IOException {
        return javax.imageio.ImageIO.createImageInputStream(input);
    }

    public static java.util.Iterator<javax.imageio.ImageWriter> getImageWritersByFormatName(String formatName) {
        return javax.imageio.ImageIO.getImageWritersByFormatName(formatName);
    }

    public static java.util.Iterator<javax.imageio.ImageReader> getImageReaders(javax.imageio.stream.ImageInputStream stream) throws IOException {
        return javax.imageio.ImageIO.getImageReaders(stream);
    }

    private static BufferedImage fromAwt(java.awt.image.BufferedImage b) {
        if (b == null) return null;
        BufferedImage res = new BufferedImage(b.getWidth(), b.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < b.getHeight(); y++) {
            for (int x = 0; x < b.getWidth(); x++) {
                res.setRGB(x, y, b.getRGB(x, y));
            }
        }
        return res;
    }

    private static java.awt.image.BufferedImage toAwt(RenderedImage im) {
        if (im instanceof BufferedImage bi) {
            return AwtImages.toAwtBufferedImage(bi);
        }
        return AwtImages.toAwtBufferedImage(im);
    }
}
