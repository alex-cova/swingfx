package swingfx.awt;

import java.io.Serializable;

/**
 * The abstract class MenuComponent is the superclass of all menu-related components.
 */
public abstract class MenuComponent implements Serializable {
    private String name;
    private Font font;

    public MenuComponent() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Font getFont() {
        return font;
    }

    public void setFont(Font font) {
        this.font = font;
    }

    @Override
    public String toString() {
        return getClass().getName() + "[name=" + name + "]";
    }
}
