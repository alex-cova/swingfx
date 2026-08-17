package swingfx.awt.color;

import java.io.Serializable;

/**
 * This abstract class is used to serve as a color space tag to identify the specific color space of a Color object.
 */
public abstract class ColorSpace implements Serializable {

    public static final int TYPE_XYZ = 0;
    public static final int TYPE_Lab = 1;
    public static final int TYPE_Luv = 2;
    public static final int TYPE_YCbCr = 3;
    public static final int TYPE_Yxy = 4;
    public static final int TYPE_RGB = 5;
    public static final int TYPE_GRAY = 6;
    public static final int TYPE_HSV = 11;
    public static final int TYPE_HLS = 12;
    public static final int TYPE_CMYK = 9;
    public static final int TYPE_CMY = 11;
    public static final int TYPE_2CLR = 12;
    public static final int TYPE_3CLR = 13;

    public static final int CS_sRGB = 1000;
    public static final int CS_CIEXYZ = 1001;
    public static final int CS_PYCC = 1002;
    public static final int CS_GRAY = 1003;
    public static final int CS_LINEAR_RGB = 1004;

    private final int type;
    private final int numComponents;

    protected ColorSpace(int type, int numcomponents) {
        this.type = type;
        this.numComponents = numcomponents;
    }

    public static ColorSpace getInstance(int cspace) {
        if (cspace == CS_GRAY) {
            return new ColorSpace(TYPE_GRAY, 1) {
                @Override public float[] toRGB(float[] colorvalue) { return new float[]{colorvalue[0], colorvalue[0], colorvalue[0]}; }
                @Override public float[] fromRGB(float[] rgbvalue) { return new float[]{(rgbvalue[0] + rgbvalue[1] + rgbvalue[2]) / 3f}; }
                @Override public float[] toCIEXYZ(float[] colorvalue) { return toRGB(colorvalue); }
                @Override public float[] fromCIEXYZ(float[] colorvalue) { return fromRGB(colorvalue); }
            };
        }
        return new ColorSpace(TYPE_RGB, 3) {
            @Override public float[] toRGB(float[] colorvalue) { return colorvalue; }
            @Override public float[] fromRGB(float[] rgbvalue) { return rgbvalue; }
            @Override public float[] toCIEXYZ(float[] colorvalue) { return colorvalue; }
            @Override public float[] fromCIEXYZ(float[] colorvalue) { return colorvalue; }
        };
    }

    public boolean isCS_sRGB() {
        return type == TYPE_RGB;
    }

    public abstract float[] toRGB(float[] colorvalue);

    public abstract float[] fromRGB(float[] rgbvalue);

    public abstract float[] toCIEXYZ(float[] colorvalue);

    public abstract float[] fromCIEXYZ(float[] colorvalue);

    public int getType() {
        return type;
    }

    public int getNumComponents() {
        return numComponents;
    }

    public String getName(int idx) {
        return "Component " + idx;
    }
}
