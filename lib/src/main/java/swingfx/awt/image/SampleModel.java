package swingfx.awt.image;

/**
 * This abstract class defines an interface for extracting samples of pixels in an image.
 */
public abstract class SampleModel {
    protected int width;
    protected int height;
    protected int numBands;
    protected int dataType;

    public SampleModel(int dataType, int w, int h, int numBands) {
        this.dataType = dataType;
        this.width = w;
        this.height = h;
        this.numBands = numBands;
    }

    public final int getWidth() {
        return width;
    }

    public final int getHeight() {
        return height;
    }

    public final int getNumBands() {
        return numBands;
    }

    public final int getDataType() {
        return dataType;
    }

    public abstract int getNumDataElements();

    public DataBuffer createDataBuffer() {
        int size = width * height * numBands;
        return switch (dataType) {
            case DataBuffer.TYPE_BYTE -> new DataBufferByte(size);
            case DataBuffer.TYPE_SHORT -> new DataBufferShort(size);
            case DataBuffer.TYPE_USHORT -> new DataBufferUShort(size);
            default -> new DataBufferInt(size);
        };
    }

    public abstract int getSample(int x, int y, int b, DataBuffer data);

    public abstract void setSample(int x, int y, int b, int s, DataBuffer data);
}
