package swingfx.swing.plaf.basic;

import swingfx.awt.event.KeyListener;
import swingfx.awt.event.MouseListener;
import swingfx.awt.event.MouseMotionListener;
import swingfx.swing.JComboBox;
import swingfx.swing.JList;
import swingfx.swing.JPopupMenu;

/**
 * Implementation of ComboPopup for the Basic Look and Feel.
 */
public class BasicComboPopup extends JPopupMenu implements ComboPopup {

    protected JComboBox<?> comboBox;
    protected JList<?> list = new JList<>();

    public BasicComboPopup(JComboBox<?> combo) {
        super();
        this.comboBox = combo;
    }

    @Override
    public void show() {
        if (comboBox != null) {
            show(comboBox, 0, comboBox.getHeight());
        }
    }

    @Override
    public void hide() {
        setVisible(false);
    }

    protected swingfx.awt.Rectangle computePopupBounds(int px, int py, int pw, int ph) {
        return new swingfx.awt.Rectangle(px, py, pw, ph);
    }

    @Override
    public JList<?> getList() {
        return list;
    }

    @Override
    public MouseListener getMouseListener() {
        return null;
    }

    @Override
    public MouseMotionListener getMouseMotionListener() {
        return null;
    }

    @Override
    public KeyListener getKeyListener() {
        return null;
    }

    @Override
    public void uninstallingUI() {}
}
