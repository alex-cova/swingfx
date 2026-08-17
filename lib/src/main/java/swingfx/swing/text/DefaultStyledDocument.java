package swingfx.swing.text;

import swingfx.awt.Color;
import swingfx.awt.Font;

/**
 * A document that can be marked up with character and paragraph styles.
 */
public class DefaultStyledDocument extends PlainDocument implements StyledDocument {

    protected StyleContext styles;

    public DefaultStyledDocument() {
        this(new StyleContext());
    }

    public DefaultStyledDocument(StyleContext styles) {
        this.styles = styles != null ? styles : new StyleContext();
    }

    @Override
    public Style addStyle(String nm, Style parent) {
        return styles.addStyle(nm, parent);
    }

    @Override
    public void removeStyle(String nm) {
        styles.removeStyle(nm);
    }

    @Override
    public Style getStyle(String nm) {
        return styles.getStyle(nm);
    }

    @Override
    public void setCharacterAttributes(int offset, int length, AttributeSet s, boolean replace) {
        fireChangedUpdate();
    }

    @Override
    public void setParagraphAttributes(int offset, int length, AttributeSet s, boolean replace) {
        fireChangedUpdate();
    }

    @Override
    public void setLogicalStyle(int pos, Style s) {
        fireChangedUpdate();
    }

    @Override
    public Style getLogicalStyle(int p) {
        return styles.getStyle(StyleContext.DEFAULT_STYLE);
    }

    @Override
    public Element getParagraphElement(int pos) {
        return getDefaultRootElement();
    }

    @Override
    public Element getCharacterElement(int pos) {
        return getDefaultRootElement();
    }

    @Override
    public Font getFont(AttributeSet attr) {
        return styles.getFont(attr);
    }

    @Override
    public Color getBackground(AttributeSet attr) {
        return styles.getBackground(attr);
    }

    @Override
    public Color getForeground(AttributeSet attr) {
        return styles.getForeground(attr);
    }
}
