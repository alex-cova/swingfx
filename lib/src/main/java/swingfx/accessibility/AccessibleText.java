package swingfx.accessibility;

import swingfx.awt.Point;
import swingfx.awt.Rectangle;

public interface AccessibleText {
    public static final int CHARACTER = 1;
    public static final int WORD = 2;
    public static final int SENTENCE = 3;

    int getIndexAtPoint(Point p);
    Rectangle getCharacterBounds(int i);
    int getCharCount();
    int getCaretPosition();
    String getAtIndex(int part, int index);
    String getAfterIndex(int part, int index);
    String getBeforeIndex(int part, int index);
    String getSelectedText();
    int getSelectionStart();
    int getSelectionEnd();
}
