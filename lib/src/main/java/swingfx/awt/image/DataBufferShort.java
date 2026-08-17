package swingfx.awt.image;

/**
 * This class extends DataBuffer and stores data internally as shorts.
 */
public class DataBufferShort extends DataBuffer {
    private final short[][] data;

    public DataBufferShort(int size) {
        super(TYPE_SHORT, size);
        this.data = new short[1][size];
    }

    public DataBufferShort(short[] dataArray, int size) {
        super(TYPE_SHORT, size);
        this.data = new short[][]{dataArray};
    }

    public short[] getData() {
        return data[0];
    }

    @Override
    public int getElem(int bank, int i) {
        return data[bank][i + offsets[bank]];
    }

    @Override
    public void setElem(int bank, int i, int val) {
        data[bank][i + offsets[bank]] = (short) val;
    }
}
