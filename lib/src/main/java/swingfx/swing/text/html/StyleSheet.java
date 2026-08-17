package swingfx.swing.text.html;

import swingfx.swing.text.Style;
import swingfx.swing.text.StyleContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Support for defining the rule based styling for HTML views.
 */
public class StyleSheet extends StyleContext implements Serializable {

    private final List<String> rules = new ArrayList<>();

    public StyleSheet() {
        super();
    }

    public void addRule(String rule) {
        if (rule != null && !rule.trim().isEmpty()) {
            rules.add(rule);
        }
    }

    public String[] getRules() {
        return rules.toArray(new String[0]);
    }

    public Style getRule(String selector) {
        return getStyle(selector);
    }
}
