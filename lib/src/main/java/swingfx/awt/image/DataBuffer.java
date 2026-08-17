package swingfx.awt.image;

/**
 * This class is used to wrap one or more data arrays. Each data array is termed a bank in a DataBuffer.
 */
public abstract class DataBuffer {
    public static final int TYPE_BYTE = 0;
    public static final int TYPE_USHORT = 1;
    public static final int TYPE_SHORT = 2;
    public static final int TYPE_INT = 3;
    public static final int TYPE_FLOAT = 4;
    public static final int TYPE_DOUBLE = 5;
    public static final int TYPE_UNDEFINED = 32;

    protected int dataType;
    protected int banks;
    protected int offset;
    protected int size;
    protected int[] offsets;

    protected DataBuffer(int dataType, int size) {
        this(dataType, size, 1, 0);
    }

    protected DataBuffer(int dataType, int size, int numBanks) {
        this(dataType, size, numBanks, 0);
    }

    protected DataBuffer(int dataType, int size, int numBanks, int offset) {
        this.dataType = dataType;
        this.size = size;
        this.banks = numBanks;
        this.offset = offset;
        this.offsets = new int[numBanks];
        for (int i = 0; i < numBanks; i++) {
            this.offsets[i] = offset;
        }
    }

    public int getDataType() {
        return dataType;
    }

    public int getSize() {
        return size;
    }

    public int getOffset() {
        return offset;
    }

    public int getNumBanks() {
        return banks;
    }

    public int getElem(int i) {
        return getElem(0, i);
    }

    public abstract int getElem(int bank, int i);

    public void setElem(int i, int val) {
        setElem(0, i, val);
    }

    public abstract void setElem(int bank, int i, int val);
}
