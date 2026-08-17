package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.Container;
import swingfx.awt.Graphics;
import swingfx.awt.Rectangle;

/**
 * This code is used to render cell contents inside Tables, Trees, and Lists.
 */
public class CellRendererPane extends Container {

    public CellRendererPane() {
        super();
        setLayout((swingfx.awt.LayoutManager) null);
        setVisible(false);
    }

    public void paintComponent(Graphics g, Component c, Container p, int x, int y, int w, int h, boolean shouldValidate) {
        if (c == null) return;
        if (c.getParent() != this) {
            this.add(c);
        }
        c.setBounds(x, y, w, h);
        if (shouldValidate) {
            c.validate();
        }
        Graphics cg = g.create(x, y, w, h);
        try {
            c.paint(cg);
        } finally {
            cg.dispose();
        }
        c.setBounds(-w, -h, 0, 0);
    }

    public void paintComponent(Graphics g, Component c, Container p, int x, int y, int w, int h) {
        paintComponent(g, c, p, x, y, w, h, false);
    }

    public void paintComponent(Graphics g, Component c, Container p, Rectangle r) {
        paintComponent(g, c, p, r.x, r.y, r.width, r.height);
    }
}
