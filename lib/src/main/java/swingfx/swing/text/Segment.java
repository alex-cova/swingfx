package swingfx.swing.text;

import java.text.CharacterIterator;

/**
 * A segment of a character array representing a fragment of text.
 */
public class Segment implements Cloneable, CharacterIterator, CharSequence {
    public char[] array;
    public int offset;
    public int count;

    public Segment() {
        this(null, 0, 0);
    }

    public Segment(char[] array, int offset, int count) {
        this.array = array;
        this.offset = offset;
        this.count = count;
    }

    @Override public int length() { return count; }
    @Override public char charAt(int index) { return array[offset + index]; }
    @Override public CharSequence subSequence(int start, int end) {
        return new Segment(array, offset + start, end - start);
    }
    @Override public char first() { return count > 0 ? array[offset] : DONE; }
    @Override public char last() { return count > 0 ? array[offset + count - 1] : DONE; }
    @Override public char current() { return count > 0 ? array[offset] : DONE; }
    @Override public char next() { return DONE; }
    @Override public char previous() { return DONE; }
    @Override public char setIndex(int position) { return DONE; }
    @Override public int getBeginIndex() { return 0; }
    @Override public int getEndIndex() { return count; }
    @Override public int getIndex() { return 0; }
    @Override public Object clone() {
        return new Segment(array, offset, count);
    }
    @Override public String toString() {
        return (array != null && count > 0) ? new String(array, offset, count) : "";
    }
}
