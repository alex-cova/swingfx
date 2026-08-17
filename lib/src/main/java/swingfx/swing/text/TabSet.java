package swingfx.swing.text;

import java.io.Serializable;

/**
 * A TabSet is comprised of many TabStops.
 */
public class TabSet implements Serializable {
    private final TabStop[] tabs;

    public TabSet(TabStop[] tabs) {
        if (tabs != null) {
            this.tabs = tabs.clone();
        } else {
            this.tabs = new TabStop[0];
        }
    }

    public int getTabCount() {
        return tabs.length;
    }

    public TabStop getTab(int index) {
        return tabs[index];
    }

    public TabStop getTabAfter(float location) {
        for (TabStop tab : tabs) {
            if (tab.getPosition() > location) {
                return tab;
            }
        }
        return null;
    }

    public int getTab振兴Index(TabStop tab) {
        for (int i = 0; i < tabs.length; i++) {
            if (tabs[i] == tab) return i;
        }
        return -1;
    }
}
