package swingfx.swing.text.html;

import swingfx.swing.text.DefaultStyledDocument;
import swingfx.swing.text.Element;
import java.net.URL;

/**
 * A document that models HTML.
 */
public class HTMLDocument extends DefaultStyledDocument {

    private URL base;
    private StyleSheet styleSheet;

    public HTMLDocument() {
        this(new StyleSheet());
    }

    public HTMLDocument(StyleSheet styles) {
        super(styles);
        this.styleSheet = styles;
    }

    public StyleSheet getStyleSheet() {
        return styleSheet;
    }

    public URL getBase() {
        return base;
    }

    public void setBase(URL u) {
        this.base = u;
    }

    public Element getElement(String id) {
        return getDefaultRootElement();
    }
}
