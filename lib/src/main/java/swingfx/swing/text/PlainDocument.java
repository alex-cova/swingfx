package swingfx.swing.text;

import java.io.Serializable;

/**
 * A plain document that maintains no character attributes.
 */
public class PlainDocument extends AbstractDocument implements Serializable {

    public static final String lineLimitAttribute = "lineLimit";
    public static final String tabSizeAttribute = "tabSize";

    public PlainDocument() {
        super();
    }
}
