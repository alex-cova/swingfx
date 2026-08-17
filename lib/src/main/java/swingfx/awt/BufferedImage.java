package swingfx.awt;

import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import swingfx.core.FxGraphics2D;

/**
 * The BufferedImage subclass describes an Image with an accessible buffer of image data.
 */
public class BufferedImage extends Image implements swingfx.awt.image.WritableRenderedImage, Transparency {
    public static final int TYPE_CUSTOM = 0;
    public static final int TYPE_INT_RGB = 1;
    public static final int TYPE_INT_ARGB = 2;
    public static final int TYPE_INT_ARGB_PRE = 3;
    public static final int TYPE_INT_BGR = 4;
    public static final int TYPE_3BYTE_BGR = 5;
    public static final int TYPE_4BYTE_ABGR = 6;
    public static final int TYPE_4BYTE_ABGR_PRE = 7;
    public static final int TYPE_USHORT_565_RGB = 8;
    public static final int TYPE_USHORT_555_RGB = 9;
    public static final int TYPE_BYTE_GRAY = 10;
    public static final int TYPE_USHORT_GRAY = 11;
    public static final int TYPE_BYTE_BINARY = 12;
    public static final int TYPE_BYTE_INDEXED = 13;

    private final int imageType;
    private final WritableImage writableImage;
    private javafx.scene.canvas.Canvas canvas;

    public BufferedImage(int width, int height, int imageType) {
        super(new WritableImage(Math.max(1, width), Math.max(1, height)));
        this.writableImage = (WritableImage) this.fxImage;
        this.imageType = imageType;
    }

    public BufferedImage(WritableImage writableImage) {
        super(writableImage);
        this.writableImage = writableImage;
        this.imageType = TYPE_INT_ARGB;
    }

    public int getType() {
        return imageType;
    }

    public int getRGB(int x, int y) {
        if (writableImage == null) return 0;
        PixelReader reader = writableImage.getPixelReader();
        if (reader == null) return 0;
        return reader.getArgb(x, y);
    }

    public void setRGB(int x, int y, int rgb) {
        if (writableImage == null) return;
        PixelWriter writer = writableImage.getPixelWriter();
        if (writer != null) {
            writer.setArgb(x, y, rgb);
        }
    }

    public int[] getRGB(int startX, int startY, int w, int h, int[] rgbArray, int offset, int scansize) {
        if (rgbArray == null) {
            rgbArray = new int[offset + h * scansize];
        }
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                rgbArray[offset + y * scansize + x] = getRGB(startX + x, startY + y);
            }
        }
        return rgbArray;
    }

    public void setRGB(int startX, int startY, int w, int h, int[] rgbArray, int offset, int scansize) {
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                setRGB(startX + x, startY + y, rgbArray[offset + y * scansize + x]);
            }
        }
    }

    public BufferedImage getSubimage(int x, int y, int w, int h) {
        WritableImage sub = new WritableImage(writableImage.getPixelReader(), x, y, w, h);
        return new BufferedImage(sub);
    }

    public Graphics2D createGraphics() {
        if (canvas == null) {
            canvas = new javafx.scene.canvas.Canvas(getWidth(), getHeight());
        }
        return new FxGraphics2D(canvas.getGraphicsContext2D(), this) {
            @Override
            public void dispose() {
                super.dispose();
                if (canvas != null && writableImage != null) {
                    swingfx.core.SwingFxToolkit.runOnFxThread(() -> {
                        canvas.snapshot(null, writableImage);
                    });
                }
            }
        };
    }

    @Override
    public Graphics getGraphics() {
        return createGraphics();
    }

    public swingfx.awt.image.WritableRaster getRaster() {
        swingfx.awt.image.WritableRaster r = swingfx.awt.image.Raster.createPackedRaster(
                swingfx.awt.image.DataBuffer.TYPE_INT, getWidth(), getHeight(),
                new int[]{0x00ff0000, 0x0000ff00, 0x000000ff, 0xff000000}, null
        );
        for (int y = 0; y < getHeight(); y++) {
            for (int x = 0; x < getWidth(); x++) {
                int rgb = getRGB(x, y);
                r.setPixel(x, y, new int[]{(rgb >> 16) & 0xff, (rgb >> 8) & 0xff, rgb & 0xff, (rgb >> 24) & 0xff});
            }
        }
        return r;
    }

    public swingfx.awt.image.WritableRaster getAlphaRaster() {
        return getRaster();
    }

    @Override public int getMinX() { return 0; }
    @Override public int getMinY() { return 0; }
    @Override public int getNumXTiles() { return 1; }
    @Override public int getNumYTiles() { return 1; }
    @Override public int getMinTileX() { return 0; }
    @Override public int getMinTileY() { return 0; }
    @Override public int getTileWidth() { return getWidth(); }
    @Override public int getTileHeight() { return getHeight(); }
    @Override public int getTileGridXOffset() { return 0; }
    @Override public int getTileGridYOffset() { return 0; }
    @Override public swingfx.awt.image.Raster getData() { return getRaster(); }
    @Override public swingfx.awt.image.Raster getData(Rectangle rect) { return getRaster(); }
    @Override public swingfx.awt.image.Raster getTile(int tileX, int tileY) { return getRaster(); }
    @Override public swingfx.awt.image.ColorModel getColorModel() { return new swingfx.awt.image.DirectColorModel(32, 0x00ff0000, 0x0000ff00, 0x000000ff, 0xff000000); }
    @Override public swingfx.awt.image.SampleModel getSampleModel() { return getRaster().getSampleModel(); }
    @Override public swingfx.awt.image.WritableRaster getWritableTile(int tileX, int tileY) { return getRaster(); }
    @Override public void releaseWritableTile(int tileX, int tileY) {}
    @Override public boolean isTileWritable(int tileX, int tileY) { return true; }
    @Override public Point[] getWritableTileIndices() { return new Point[]{new Point(0, 0)}; }
    @Override public boolean hasTileWriters() { return true; }
    @Override public void addTileObserver(swingfx.awt.image.TileObserver to) {}
    @Override public void removeTileObserver(swingfx.awt.image.TileObserver to) {}
    @Override public void setData(swingfx.awt.image.Raster r) {}
    @Override public int getTransparency() { return Transparency.TRANSLUCENT; }
}
