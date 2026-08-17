package swingfx.swing.text;

import swingfx.awt.Color;
import swingfx.awt.Font;

/**
 * Interface for a generic styled document.
 */
public interface StyledDocument extends Document {
    Style addStyle(String nm, Style parent);
    void removeStyle(String nm);
    Style getStyle(String nm);
    void setCharacterAttributes(int offset, int length, AttributeSet s, boolean replace);
    void setParagraphAttributes(int offset, int length, AttributeSet s, boolean replace);
    void setLogicalStyle(int pos, Style s);
    Style getLogicalStyle(int p);
    Element getParagraphElement(int pos);
    Element getCharacterElement(int pos);
    Font getFont(AttributeSet attr);
    Color getBackground(AttributeSet attr);
    Color getForeground(AttributeSet attr);
}
