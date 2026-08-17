package swingfx.awt.image;

import swingfx.awt.Point;
import swingfx.awt.Rectangle;

/**
 * This class extends Raster to provide pixel writing capabilities.
 */
public class WritableRaster extends Raster {

    public WritableRaster(SampleModel sampleModel, Point origin) {
        this(sampleModel, sampleModel.createDataBuffer(), origin);
    }

    public WritableRaster(SampleModel sampleModel, DataBuffer dataBuffer, Point origin) {
        super(sampleModel, dataBuffer, origin);
    }

    public WritableRaster(SampleModel sampleModel, DataBuffer dataBuffer, Rectangle aRegion, Point sampleModelTranslate, Raster parent) {
        super(sampleModel, dataBuffer, aRegion, sampleModelTranslate, parent);
    }

    public void setSample(int x, int y, int b, int s) {
        sampleModel.setSample(x - sampleModelTranslateX, y - sampleModelTranslateY, b, s, dataBuffer);
    }

    public void setPixel(int x, int y, int[] iArray) {
        for (int b = 0; b < numBands && b < iArray.length; b++) {
            setSample(x, y, b, iArray[b]);
        }
    }
}
