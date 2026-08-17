package swingfx.swing.plaf.synth;

import swingfx.awt.Dimension;
import swingfx.awt.Graphics;
import swingfx.swing.ComboBoxEditor;
import swingfx.swing.JButton;
import swingfx.swing.JComboBox;
import swingfx.swing.JComponent;
import swingfx.swing.ListCellRenderer;
import swingfx.swing.plaf.ComponentUI;
import swingfx.swing.plaf.ComboBoxUI;
import swingfx.swing.plaf.basic.BasicComboPopup;
import swingfx.swing.plaf.basic.ComboPopup;

public class SynthComboBoxUI extends ComboBoxUI {

    public static ComponentUI createUI(JComponent c) {
        return new SynthComboBoxUI();
    }

    protected JComboBox<?> comboBox;
    protected BasicComboPopup popup;
    protected Dimension cachedMinimumSize = new Dimension(0, 0);

    @Override
    public void installUI(JComponent c) {
        super.installUI(c);
        if (c instanceof JComboBox<?> combo) {
            comboBox = combo;
            popup = (BasicComboPopup) createPopup();
        }
    }

    protected ListCellRenderer<?> createRenderer() {
        return null;
    }

    protected ComboPopup createPopup() {
        return comboBox != null ? new BasicComboPopup(comboBox) : null;
    }

    protected ComboBoxEditor createEditor() {
        return new swingfx.swing.plaf.basic.BasicComboBoxEditor.UIResource();
    }

    protected JButton createArrowButton() {
        JButton button = new JButton();
        button.setName("ComboBox.arrowButton");
        return button;
    }

    public void paintBorder(SynthContext context, Graphics g, int x, int y, int w, int h) {
    }

    @Override
    public Object getAccessibleChild(JComboBox<?> combo, int i) {
        return i == 0 ? popup : null;
    }
}
