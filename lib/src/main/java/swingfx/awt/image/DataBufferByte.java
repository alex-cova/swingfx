package swingfx.awt.image;

/**
 * This class extends DataBuffer and stores data internally as bytes.
 */
public class DataBufferByte extends DataBuffer {
    private final byte[][] data;

    public DataBufferByte(int size) {
        super(TYPE_BYTE, size);
        this.data = new byte[1][size];
    }

    public DataBufferByte(byte[] dataArray, int size) {
        super(TYPE_BYTE, size);
        this.data = new byte[][]{dataArray};
    }

    public DataBufferByte(byte[][] dataArray, int size) {
        super(TYPE_BYTE, size, dataArray.length);
        this.data = dataArray;
    }

    public byte[] getData() {
        return data[0];
    }

    public byte[] getData(int bank) {
        return data[bank];
    }

    @Override
    public int getElem(int bank, int i) {
        return data[bank][i + offsets[bank]] & 0xff;
    }

    @Override
    public void setElem(int bank, int i, int val) {
        data[bank][i + offsets[bank]] = (byte) (val & 0xff);
    }
}
