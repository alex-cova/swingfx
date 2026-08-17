package swingfx.awt;

/**
 * A class that implements a menu which can be dynamically popped up at a specified position within a component.
 */
public class PopupMenu extends Menu {

    public PopupMenu() {
        super("");
    }

    public PopupMenu(String label) {
        super(label);
    }

    public void show(Component origin, int x, int y) {
        // Can be shown over component
    }
}
