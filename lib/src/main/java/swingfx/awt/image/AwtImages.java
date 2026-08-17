package swingfx.awt.image;

/**
 * Utilities for converting between SwingFx images and standard AWT images.
 */
public final class AwtImages {

    private AwtImages() {}

    public static java.awt.image.BufferedImage toAwtBufferedImage(swingfx.awt.image.BufferedImage image) {
        if (image == null) {
            return null;
        }
        java.awt.image.BufferedImage awtImage = new java.awt.image.BufferedImage(
                image.getWidth(), image.getHeight(), java.awt.image.BufferedImage.TYPE_INT_ARGB
        );
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                awtImage.setRGB(x, y, image.getRGB(x, y));
            }
        }
        return awtImage;
    }

    public static java.awt.image.BufferedImage toAwtBufferedImage(RenderedImage image) {
        if (image instanceof swingfx.awt.image.BufferedImage bufferedImage) {
            return toAwtBufferedImage(bufferedImage);
        }
        if (image == null) {
            return null;
        }
        java.awt.image.BufferedImage awtImage = new java.awt.image.BufferedImage(
                image.getWidth(), image.getHeight(), java.awt.image.BufferedImage.TYPE_INT_ARGB
        );
        return awtImage;
    }

    public static swingfx.awt.image.BufferedImage fromAwtBufferedImage(java.awt.image.BufferedImage image) {
        if (image == null) {
            return null;
        }
        swingfx.awt.image.BufferedImage res = new swingfx.awt.image.BufferedImage(
                image.getWidth(), image.getHeight(), swingfx.awt.image.BufferedImage.TYPE_INT_ARGB
        );
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                res.setRGB(x, y, image.getRGB(x, y));
            }
        }
        return res;
    }
}
