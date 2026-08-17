package swingfx.swing.text.html;

import swingfx.swing.text.Document;
import swingfx.swing.text.StyledEditorKit;

/**
 * The Swing JEditorPane text component supports different kinds of content via a plug-in mechanism called an EditorKit.
 * HTMLEditorKit is the default implementation for HTML content.
 */
public class HTMLEditorKit extends StyledEditorKit {

    private StyleSheet defaultStyles;

    public HTMLEditorKit() {}

    @Override
    public String getContentType() {
        return "text/html";
    }

    @Override
    public Document createDefaultDocument() {
        StyleSheet styles = getStyleSheet();
        return new HTMLDocument(styles);
    }

    public StyleSheet getStyleSheet() {
        if (defaultStyles == null) {
            defaultStyles = new StyleSheet();
        }
        return defaultStyles;
    }

    public void setStyleSheet(StyleSheet s) {
        this.defaultStyles = s;
    }
}
