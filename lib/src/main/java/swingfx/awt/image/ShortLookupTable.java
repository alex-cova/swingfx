package swingfx.awt.image;

/**
 * This class defines a lookup table object for short data.
 */
public class ShortLookupTable extends LookupTable {
    private final short[][] data;

    public ShortLookupTable(int offset, short[][] data) {
        super(offset, data.length);
        this.data = new short[data.length][];
        for (int i = 0; i < data.length; i++) {
            this.data[i] = data[i].clone();
        }
    }

    public ShortLookupTable(int offset, short[] data) {
        super(offset, 1);
        this.data = new short[1][];
        this.data[0] = data.clone();
    }

    public final short[][] getTable() {
        return data;
    }

    @Override
    public int[] lookupPixel(int[] src, int[] dest) {
        if (dest == null) dest = new int[src.length];
        int offset = getOffset();
        if (data.length == 1) {
            for (int i = 0; i < src.length; i++) {
                int s = src[i] - offset;
                dest[i] = (s >= 0 && s < data[0].length) ? (data[0][s] & 0xffff) : src[i];
            }
        } else {
            for (int i = 0; i < src.length && i < data.length; i++) {
                int s = src[i] - offset;
                dest[i] = (s >= 0 && s < data[i].length) ? (data[i][s] & 0xffff) : src[i];
            }
        }
        return dest;
    }
}
