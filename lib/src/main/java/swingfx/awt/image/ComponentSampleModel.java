package swingfx.awt.image;

/**
 * This class represents image data that is stored such that each sample of a pixel occupies one data element of a DataBuffer.
 */
public class ComponentSampleModel extends SampleModel {
    private final int scanlineStride;
    private final int pixelStride;
    private final int[] bandOffsets;
    private final int[] bankIndices;

    public ComponentSampleModel(int dataType, int w, int h, int pixelStride, int scanlineStride, int[] bandOffsets) {
        super(dataType, w, h, bandOffsets.length);
        this.pixelStride = pixelStride;
        this.scanlineStride = scanlineStride;
        this.bandOffsets = bandOffsets.clone();
        this.bankIndices = new int[bandOffsets.length];
    }

    public int getScanlineStride() {
        return scanlineStride;
    }

    public int getPixelStride() {
        return pixelStride;
    }

    public int[] getBandOffsets() {
        return bandOffsets.clone();
    }

    public int[] getBankIndices() {
        return bankIndices.clone();
    }

    @Override
    public int getNumDataElements() {
        return numBands;
    }

    @Override
    public int getSample(int x, int y, int b, DataBuffer data) {
        int idx = y * scanlineStride + x * pixelStride + bandOffsets[b];
        return data.getElem(bankIndices[b], idx);
    }

    @Override
    public void setSample(int x, int y, int b, int s, DataBuffer data) {
        int idx = y * scanlineStride + x * pixelStride + bandOffsets[b];
        data.setElem(bankIndices[b], idx, s);
    }
}
