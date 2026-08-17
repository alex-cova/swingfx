package swingfx.awt.image;

/**
 * This class extends DataBuffer and stores data internally as unsigned shorts.
 */
public class DataBufferUShort extends DataBuffer {
    private final short[][] data;

    public DataBufferUShort(int size) {
        super(TYPE_USHORT, size);
        this.data = new short[1][size];
    }

    public DataBufferUShort(short[] dataArray, int size) {
        super(TYPE_USHORT, size);
        this.data = new short[][]{dataArray};
    }

    public short[] getData() {
        return data[0];
    }

    @Override
    public int getElem(int bank, int i) {
        return data[bank][i + offsets[bank]] & 0xffff;
    }

    @Override
    public void setElem(int bank, int i, int val) {
        data[bank][i + offsets[bank]] = (short) (val & 0xffff);
    }
}
