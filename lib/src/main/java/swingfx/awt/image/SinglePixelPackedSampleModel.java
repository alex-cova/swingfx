package swingfx.awt.image;

/**
 * This class represents pixel data packed into single pixels where each band is stored in a subset of the pixel bits.
 */
public class SinglePixelPackedSampleModel extends SampleModel {
    private final int scanlineStride;
    private final int[] bitMasks;
    private final int[] bitOffsets;

    public SinglePixelPackedSampleModel(int dataType, int w, int h, int scanlineStride, int[] bitMasks) {
        super(dataType, w, h, bitMasks.length);
        this.scanlineStride = scanlineStride;
        this.bitMasks = bitMasks.clone();
        this.bitOffsets = new int[bitMasks.length];
        for (int i = 0; i < bitMasks.length; i++) {
            this.bitOffsets[i] = Integer.numberOfTrailingZeros(bitMasks[i]);
        }
    }

    public SinglePixelPackedSampleModel(int dataType, int w, int h, int[] bitMasks) {
        this(dataType, w, h, w, bitMasks);
    }

    public int getScanlineStride() {
        return scanlineStride;
    }

    public int[] getBitMasks() {
        return bitMasks.clone();
    }

    public int[] getBitOffsets() {
        return bitOffsets.clone();
    }

    @Override
    public int getNumDataElements() {
        return 1;
    }

    @Override
    public int getSample(int x, int y, int b, DataBuffer data) {
        int pixel = data.getElem(y * scanlineStride + x);
        return (pixel & bitMasks[b]) >>> bitOffsets[b];
    }

    @Override
    public void setSample(int x, int y, int b, int s, DataBuffer data) {
        int idx = y * scanlineStride + x;
        int pixel = data.getElem(idx);
        pixel &= ~bitMasks[b];
        pixel |= (s << bitOffsets[b]) & bitMasks[b];
        data.setElem(idx, pixel);
    }
}
