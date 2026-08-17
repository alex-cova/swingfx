package swingfx.awt.image;

/**
 * This class extends DataBuffer and stores data internally as integers.
 */
public class DataBufferInt extends DataBuffer {
    private final int[][] data;

    public DataBufferInt(int size) {
        super(TYPE_INT, size);
        this.data = new int[1][size];
    }

    public DataBufferInt(int[] dataArray, int size) {
        super(TYPE_INT, size);
        this.data = new int[][]{dataArray};
    }

    public DataBufferInt(int[][] dataArray, int size) {
        super(TYPE_INT, size, dataArray.length);
        this.data = dataArray;
    }

    public int[] getData() {
        return data[0];
    }

    public int[] getData(int bank) {
        return data[bank];
    }

    @Override
    public int getElem(int bank, int i) {
        return data[bank][i + offsets[bank]];
    }

    @Override
    public void setElem(int bank, int i, int val) {
        data[bank][i + offsets[bank]] = val;
    }
}
