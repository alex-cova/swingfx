package swingfx.swing.text;

import swingfx.awt.Color;
import swingfx.awt.Font;
import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ChangeListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A pool of styles and their associated resources.
 */
public class StyleContext implements Serializable {

    public static final String DEFAULT_STYLE = "default";
    private static StyleContext defaultContext;

    private final Map<String, Style> styles = new HashMap<>();

    public static StyleContext getDefaultStyleContext() {
        if (defaultContext == null) {
            defaultContext = new StyleContext();
        }
        return defaultContext;
    }

    public StyleContext() {
        addStyle(DEFAULT_STYLE, null);
    }

    public Style addStyle(String nm, Style parent) {
        NamedStyle style = new NamedStyle(nm, parent);
        if (nm != null) {
            styles.put(nm, style);
        }
        return style;
    }

    public void removeStyle(String nm) {
        styles.remove(nm);
    }

    public Style getStyle(String nm) {
        return styles.get(nm);
    }

    public AttributeSet addAttribute(AttributeSet old, Object key, Object value) {
        SimpleAttributeSet result = old != null ? new SimpleAttributeSet(old) : new SimpleAttributeSet();
        result.addAttribute(key, value);
        return result;
    }

    public Font getFont(AttributeSet attr) {
        String family = StyleConstants.getFontFamily(attr);
        int size = StyleConstants.getFontSize(attr);
        int style = Font.PLAIN;
        if (StyleConstants.isBold(attr)) style |= Font.BOLD;
        if (StyleConstants.isItalic(attr)) style |= Font.ITALIC;
        return new Font(family, style, size);
    }

    public Color getForeground(AttributeSet attr) {
        return StyleConstants.getForeground(attr);
    }

    public Color getBackground(AttributeSet attr) {
        return StyleConstants.getBackground(attr);
    }

    public static class NamedStyle extends SimpleAttributeSet implements Style {
        private final String name;
        private final List<ChangeListener> changeListeners = new ArrayList<>();

        public NamedStyle(String name, Style parent) {
            this.name = name;
            if (parent != null) {
                setResolveParent(parent);
            }
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public void addChangeListener(ChangeListener l) {
            if (l != null) changeListeners.add(l);
        }

        @Override
        public void removeChangeListener(ChangeListener l) {
            changeListeners.remove(l);
        }

        protected void fireStateChanged() {
            ChangeEvent e = new ChangeEvent(this);
            for (ChangeListener l : new ArrayList<>(changeListeners)) {
                l.stateChanged(e);
            }
        }
    }
}
