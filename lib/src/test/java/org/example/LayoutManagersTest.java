package org.example;

import org.junit.jupiter.api.Test;
import swingfx.awt.*;
import swingfx.swing.*;
import static org.junit.jupiter.api.Assertions.*;

class LayoutManagersTest {

    @Test
    void testBorderLayout() {
        Container container = new JPanel(new BorderLayout(5, 5));
        Component north = new JButton("North");
        Component south = new JButton("South");
        Component center = new JButton("Center");

        container.add(north, BorderLayout.NORTH);
        container.add(south, BorderLayout.SOUTH);
        container.add(center, BorderLayout.CENTER);

        container.setBounds(0, 0, 400, 300);
        container.doLayout();

        assertEquals(0, north.getX());
        assertEquals(0, north.getY());
        assertEquals(400, north.getWidth());

        assertEquals(0, south.getX());
        assertEquals(400, south.getWidth());

        assertEquals(0, center.getX());
        assertEquals(400, center.getWidth());
        assertTrue(center.getHeight() > 0);
    }

    @Test
    void testGridLayout() {
        Container container = new JPanel(new GridLayout(2, 2, 10, 10));
        Component b1 = new JButton("1");
        Component b2 = new JButton("2");
        Component b3 = new JButton("3");
        Component b4 = new JButton("4");

        container.add(b1);
        container.add(b2);
        container.add(b3);
        container.add(b4);

        container.setBounds(0, 0, 210, 210);
        container.doLayout();

        assertEquals(100, b1.getWidth());
        assertEquals(100, b1.getHeight());
        assertEquals(0, b1.getX());
        assertEquals(0, b1.getY());

        assertEquals(110, b2.getX());
        assertEquals(0, b2.getY());

        assertEquals(0, b3.getX());
        assertEquals(110, b3.getY());

        assertEquals(110, b4.getX());
        assertEquals(110, b4.getY());
    }

    @Test
    void testFlowLayout() {
        Container container = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        JButton b1 = new JButton("Btn1");
        b1.setPreferredSize(new Dimension(80, 30));
        JButton b2 = new JButton("Btn2");
        b2.setPreferredSize(new Dimension(80, 30));

        container.add(b1);
        container.add(b2);

        container.setBounds(0, 0, 300, 100);
        container.doLayout();

        assertEquals(5, b1.getX());
        assertEquals(90, b2.getX());
    }

    @Test
    void testBoxLayout() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JButton b1 = new JButton("1");
        b1.setPreferredSize(new Dimension(100, 30));
        JButton b2 = new JButton("2");
        b2.setPreferredSize(new Dimension(100, 40));

        panel.add(b1);
        panel.add(b2);

        panel.setBounds(0, 0, 200, 200);
        panel.doLayout();

        assertEquals(0, b1.getY());
        assertEquals(30, b2.getY());
    }
}
