package org.example;

import org.junit.jupiter.api.Test;
import swingfx.swing.*;
import swingfx.swing.border.Border;
import swingfx.swing.border.LineBorder;
import swingfx.awt.Color;
import java.util.concurrent.atomic.AtomicBoolean;
import static org.junit.jupiter.api.Assertions.*;

class ComponentAndModelTest {

    @Test
    void testButtonAndAction() {
        JButton button = new JButton("Click Me");
        assertEquals("Click Me", button.getText());

        AtomicBoolean clicked = new AtomicBoolean(false);
        button.addActionListener(e -> clicked.set(true));

        button.doClick();
        assertTrue(clicked.get());
    }

    @Test
    void testButtonGroup() {
        ButtonGroup group = new ButtonGroup();
        JRadioButton rb1 = new JRadioButton("Option 1");
        JRadioButton rb2 = new JRadioButton("Option 2");

        group.add(rb1);
        group.add(rb2);

        rb1.setSelected(true);
        assertTrue(rb1.isSelected());
        assertFalse(rb2.isSelected());

        rb2.setSelected(true);
        assertFalse(rb1.isSelected());
        assertTrue(rb2.isSelected());
    }

    @Test
    void testTextFieldAndTextArea() {
        JTextField textField = new JTextField("Initial Text");
        assertEquals("Initial Text", textField.getText());

        textField.setText("New Text");
        assertEquals("New Text", textField.getText());

        JTextArea textArea = new JTextArea();
        textArea.setText("Line 1\n");
        textArea.append("Line 2");
        assertEquals(2, textArea.getLineCount());
    }

    @Test
    void testComboBoxModel() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(new String[]{"Alpha", "Beta", "Gamma"});
        assertEquals(3, model.getSize());
        assertEquals("Alpha", model.getSelectedItem());

        model.setSelectedItem("Beta");
        assertEquals("Beta", model.getSelectedItem());

        model.addElement("Delta");
        assertEquals(4, model.getSize());

        model.removeElement("Alpha");
        assertEquals(3, model.getSize());
    }

    @Test
    void testBorders() {
        Border border = BorderFactory.createLineBorder(Color.BLACK, 2);
        assertTrue(border instanceof LineBorder);
        assertEquals(2, border.getBorderInsets(new JPanel()).top);
    }

    @Test
    void testValidationAndRepaint() {
        JPanel panel = new JPanel();
        JButton button = new JButton("Test");
        panel.add(button);

        assertFalse(panel.isValid());
        panel.validate();
        assertTrue(panel.isValid());

        panel.invalidate();
        assertFalse(panel.isValid());

        panel.revalidate();
        panel.repaint();
        panel.repaint(0, 0, 100, 100);
        panel.updateUI();

        assertEquals("PanelUI", panel.getUIClassID());
        assertEquals("ButtonUI", button.getUIClassID());

        JScrollPane scrollPane = new JScrollPane(panel);
        assertTrue(scrollPane.isValidateRoot());
        assertEquals("ScrollPaneUI", scrollPane.getUIClassID());
    }
}
