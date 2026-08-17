package org.example;

import org.junit.jupiter.api.Test;
import swingfx.awt.*;
import swingfx.awt.geom.*;
import static org.junit.jupiter.api.Assertions.*;

class GeometryAndAwtTest {

    @Test
    void testPointAndDimension() {
        Point p = new Point(10, 20);
        assertEquals(10, p.x);
        assertEquals(20, p.y);
        p.translate(5, -5);
        assertEquals(15, p.x);
        assertEquals(15, p.y);

        Dimension d = new Dimension(100, 200);
        assertEquals(100, d.width);
        assertEquals(200, d.height);
        d.setSize(300, 400);
        assertEquals(300, d.width);
        assertEquals(400, d.height);
    }

    @Test
    void testRectangleAndInsets() {
        Rectangle r = new Rectangle(10, 10, 50, 50);
        assertTrue(r.contains(20, 20));
        assertFalse(r.contains(5, 5));
        assertTrue(r.intersects(40, 40, 30, 30));

        Insets insets = new Insets(5, 10, 15, 20);
        assertEquals(5, insets.top);
        assertEquals(10, insets.left);
        assertEquals(15, insets.bottom);
        assertEquals(20, insets.right);
    }

    @Test
    void testColorConversions() {
        Color red = Color.RED;
        assertEquals(255, red.getRed());
        assertEquals(0, red.getGreen());
        assertEquals(0, red.getBlue());
        assertEquals(255, red.getAlpha());

        javafx.scene.paint.Color fxRed = red.toFxColor();
        assertNotNull(fxRed);
        assertEquals(1.0, fxRed.getRed(), 0.001);

        Color converted = Color.fromFxColor(fxRed);
        assertEquals(red.getRGB(), converted.getRGB());

        Color transparentBlue = new Color(0, 0, 255, 128);
        assertEquals(128, transparentBlue.getAlpha());
    }

    @Test
    void testFont() {
        Font font = new Font("Arial", Font.BOLD | Font.ITALIC, 16);
        assertEquals("Arial", font.getName());
        assertEquals(16, font.getSize());
        assertTrue(font.isBold());
        assertTrue(font.isItalic());

        Font derived = font.deriveFont(Font.PLAIN, 24.0f);
        assertEquals(24, derived.getSize());
        assertFalse(derived.isBold());
        assertFalse(derived.isItalic());
    }

    @Test
    void testGeomPrimitives() {
        Point2D.Double p1 = new Point2D.Double(0.0, 0.0);
        Point2D.Double p2 = new Point2D.Double(3.0, 4.0);
        assertEquals(5.0, p1.distance(p2), 0.0001);

        Line2D.Double line = new Line2D.Double(0, 0, 10, 10);
        Rectangle2D.Double rect = new Rectangle2D.Double(2, 2, 4, 4);
        assertTrue(rect.intersectsLine(line));

        Ellipse2D.Double ellipse = new Ellipse2D.Double(0, 0, 10, 10);
        assertTrue(ellipse.contains(5, 5));
        assertFalse(ellipse.contains(0, 0));
    }
}
