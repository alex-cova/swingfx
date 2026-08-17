package swingfx.awt;

import java.util.ArrayList;
import java.util.List;

/**
 * A Menu object is a pull-down menu component that is deployed from a menu bar or another menu.
 */
public class Menu extends MenuItem {

    protected final List<MenuItem> items = new ArrayList<>();

    public Menu() {
        this("");
    }

    public Menu(String label) {
        super(label);
    }

    public int getItemCount() {
        return items.size();
    }

    public MenuItem getItem(int index) {
        return items.get(index);
    }

    public MenuItem add(MenuItem mi) {
        items.add(mi);
        return mi;
    }

    public void add(String label) {
        add(new MenuItem(label));
    }

    public void addSeparator() {
        add(new MenuItem("-"));
    }

    public void remove(int index) {
        items.remove(index);
    }

    public void remove(MenuItem item) {
        items.remove(item);
    }

    public void removeAll() {
        items.clear();
    }
}
