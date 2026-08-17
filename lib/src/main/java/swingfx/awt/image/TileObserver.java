package swingfx.awt.image;

/**
 * An interface for objects that wish to be informed when tiles of a WritableRenderedImage
 * become modifiable by some writer.
 */
@FunctionalInterface
public interface TileObserver {
    void tileUpdate(WritableRenderedImage source, int tileX, int tileY, boolean willBeWritable);
}
