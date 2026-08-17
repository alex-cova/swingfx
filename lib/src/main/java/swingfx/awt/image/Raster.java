package swingfx.awt.image;

import swingfx.awt.Point;
import swingfx.awt.Rectangle;

/**
 * A class representing a rectangular array of pixels.
 */
public class Raster {
    protected SampleModel sampleModel;
    protected DataBuffer dataBuffer;
    protected int minX;
    protected int minY;
    protected int width;
    protected int height;
    protected int sampleModelTranslateX;
    protected int sampleModelTranslateY;
    protected int numBands;
    protected int numDataElements;

    public Raster(SampleModel sampleModel, DataBuffer dataBuffer, Point origin) {
        this(sampleModel, dataBuffer, new Rectangle(origin != null ? origin.x : 0, origin != null ? origin.y : 0,
                sampleModel.getWidth(), sampleModel.getHeight()), origin, null);
    }

    public Raster(SampleModel sampleModel, DataBuffer dataBuffer, Rectangle aRegion, Point sampleModelTranslate, Raster parent) {
        this.sampleModel = sampleModel;
        this.dataBuffer = dataBuffer;
        this.minX = aRegion.x;
        this.minY = aRegion.y;
        this.width = aRegion.width;
        this.height = aRegion.height;
        this.sampleModelTranslateX = sampleModelTranslate != null ? sampleModelTranslate.x : 0;
        this.sampleModelTranslateY = sampleModelTranslate != null ? sampleModelTranslate.y : 0;
        this.numBands = sampleModel.getNumBands();
        this.numDataElements = sampleModel.getNumDataElements();
    }

    public static WritableRaster createPackedRaster(int dataType, int w, int h, int[] bandMasks, Point location) {
        DataBuffer d = (dataType == DataBuffer.TYPE_BYTE) ? new DataBufferByte(w * h) : new DataBufferInt(w * h);
        SampleModel sm = new SinglePixelPackedSampleModel(dataType, w, h, bandMasks);
        return new WritableRaster(sm, d, location != null ? location : new Point(0, 0));
    }

    public static WritableRaster createInterleavedRaster(int dataType, int w, int h, int bands, Point location) {
        DataBuffer d = (dataType == DataBuffer.TYPE_BYTE) ? new DataBufferByte(w * h * bands) : new DataBufferInt(w * h * bands);
        int[] bandOffsets = new int[bands];
        for (int i = 0; i < bands; i++) bandOffsets[i] = i;
        SampleModel sm = new ComponentSampleModel(dataType, w, h, bands, w * bands, bandOffsets);
        return new WritableRaster(sm, d, location != null ? location : new Point(0, 0));
    }

    public int getMinX() {
        return minX;
    }

    public int getMinY() {
        return minY;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getNumBands() {
        return numBands;
    }

    public int getNumDataElements() {
        return numDataElements;
    }

    public SampleModel getSampleModel() {
        return sampleModel;
    }

    public DataBuffer getDataBuffer() {
        return dataBuffer;
    }

    public int getSample(int x, int y, int b) {
        return sampleModel.getSample(x - sampleModelTranslateX, y - sampleModelTranslateY, b, dataBuffer);
    }

    public int[] getPixel(int x, int y, int[] iArray) {
        if (iArray == null) iArray = new int[numBands];
        for (int b = 0; b < numBands; b++) {
            iArray[b] = getSample(x, y, b);
        }
        return iArray;
    }

    public WritableRaster createCompatibleWritableRaster() {
        return new WritableRaster(sampleModel, new DataBufferInt(width * height * Math.max(1, numBands)), new Point(minX, minY));
    }

    public Object getDataElements(int x, int y, int w, int h, Object outData) {
        // Returns pixel data as a byte array for the specified rectangle
        int size = w * h * numDataElements;
        byte[] result;
        if (outData instanceof byte[] existing && existing.length >= size) {
            result = existing;
        } else {
            result = new byte[size];
        }
        int idx = 0;
        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                int px = x + col;
                int py = y + row;
                for (int b = 0; b < numDataElements; b++) {
                    result[idx++] = (byte) getSample(px, py, b);
                }
            }
        }
        return result;
    }

    public Object getDataElements(int x, int y, Object outData) {
        return getDataElements(x, y, 1, 1, outData);
    }
}
