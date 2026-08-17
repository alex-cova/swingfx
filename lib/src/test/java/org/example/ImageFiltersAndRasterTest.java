package org.example;

import org.junit.jupiter.api.Test;
import swingfx.awt.BufferedImage;
import swingfx.awt.Color;
import swingfx.awt.geom.AffineTransform;
import swingfx.awt.image.*;

import static org.junit.jupiter.api.Assertions.*;

public class ImageFiltersAndRasterTest {

    @Test
    public void testKernelAndConvolveOp() {
        float[] blurData = {
                1f/9f, 1f/9f, 1f/9f,
                1f/9f, 1f/9f, 1f/9f,
                1f/9f, 1f/9f, 1f/9f
        };
        Kernel kernel = new Kernel(3, 3, blurData);
        assertEquals(3, kernel.getWidth());
        assertEquals(3, kernel.getHeight());
        assertEquals(1, kernel.getXOrigin());
        assertEquals(1, kernel.getYOrigin());

        ConvolveOp op = new ConvolveOp(kernel, ConvolveOp.EDGE_NO_OP, null);
        BufferedImage src = new BufferedImage(10, 10, BufferedImage.TYPE_INT_ARGB);
        src.setRGB(5, 5, 0xffffffff);

        BufferedImage dst = op.filter(src, null);
        assertNotNull(dst);
        assertEquals(10, dst.getWidth());
        assertEquals(10, dst.getHeight());
    }

    @Test
    public void testLookupOpAndByteTable() {
        byte[] invert = new byte[256];
        for (int i = 0; i < 256; i++) {
            invert[i] = (byte) (255 - i);
        }
        ByteLookupTable table = new ByteLookupTable(0, invert);
        LookupOp op = new LookupOp(table, null);

        BufferedImage src = new BufferedImage(4, 4, BufferedImage.TYPE_INT_ARGB);
        src.setRGB(0, 0, new Color(100, 150, 200).getRGB());

        BufferedImage dst = op.filter(src, null);
        int outRgb = dst.getRGB(0, 0);
        int r = (outRgb >> 16) & 0xff;
        int g = (outRgb >> 8) & 0xff;
        int b = outRgb & 0xff;

        assertEquals(155, r);
        assertEquals(105, g);
        assertEquals(55, b);
    }

    @Test
    public void testRescaleOp() {
        RescaleOp op = new RescaleOp(1.5f, 10f, null);
        BufferedImage src = new BufferedImage(2, 2, BufferedImage.TYPE_INT_ARGB);
        src.setRGB(0, 0, new Color(50, 50, 50).getRGB());

        BufferedImage dst = op.filter(src, null);
        int outRgb = dst.getRGB(0, 0);
        int r = (outRgb >> 16) & 0xff;
        assertEquals(85, r); // 50 * 1.5 + 10 = 85
    }

    @Test
    public void testAffineTransformOp() {
        AffineTransform tx = AffineTransform.getScaleInstance(2.0, 2.0);
        AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);

        BufferedImage src = new BufferedImage(10, 10, BufferedImage.TYPE_INT_ARGB);
        BufferedImage dst = op.filter(src, null);

        assertEquals(20, dst.getWidth());
        assertEquals(20, dst.getHeight());
    }

    @Test
    public void testRasterAndDataBuffers() {
        WritableRaster raster = Raster.createPackedRaster(DataBuffer.TYPE_INT, 8, 8,
                new int[]{0x00ff0000, 0x0000ff00, 0x000000ff, 0xff000000}, null);

        assertEquals(8, raster.getWidth());
        assertEquals(8, raster.getHeight());
        assertEquals(4, raster.getNumBands());

        raster.setPixel(2, 2, new int[]{120, 200, 255, 255});
        int[] pixel = raster.getPixel(2, 2, null);
        assertEquals(120, pixel[0]);
        assertEquals(200, pixel[1]);
        assertEquals(255, pixel[2]);
        assertEquals(255, pixel[3]);
    }
}
