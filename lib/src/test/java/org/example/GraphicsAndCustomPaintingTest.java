package org.example;

import org.junit.jupiter.api.Test;
import swingfx.awt.*;
import swingfx.awt.geom.*;
import swingfx.swing.*;
import swingfx.swing.border.Border;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import static org.junit.jupiter.api.Assertions.*;

class GraphicsAndCustomPaintingTest {

    @Test
    void testCustomPaintComponentExecution() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean paintComponentCalled = new AtomicBoolean(false);
        AtomicBoolean paintBorderCalled = new AtomicBoolean(false);
        AtomicBoolean paintChildrenCalled = new AtomicBoolean(false);

        JPanel parentPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                paintComponentCalled.set(true);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(Color.BLUE);
                g2.fillRect(0, 0, 100, 100);
            }

            @Override
            protected void paintBorder(Graphics g) {
                super.paintBorder(g);
                paintBorderCalled.set(true);
            }

            @Override
            protected void paintChildren(Graphics g) {
                super.paintChildren(g);
                paintChildrenCalled.set(true);
            }
        };

        parentPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        JButton childBtn = new JButton("Child");
        parentPanel.add(childBtn);

        parentPanel.setBounds(0, 0, 200, 200);

        SwingUtilities.invokeLater(() -> {
            BufferedImage img = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = img.createGraphics();
            parentPanel.paint(g2);
            g2.dispose();
            latch.countDown();
        });

        assertTrue(latch.await(5, TimeUnit.SECONDS));
        assertTrue(paintComponentCalled.get(), "paintComponent must be called");
        assertTrue(paintBorderCalled.get(), "paintBorder must be called");
        assertTrue(paintChildrenCalled.get(), "paintChildren must be called");
    }

    @Test
    void testGraphics2DShapesAndGradients() {
        BufferedImage image = new BufferedImage(300, 300, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        assertNotNull(g2);

        // Test GradientPaint
        GradientPaint gp = new GradientPaint(0, 0, Color.RED, 300, 300, Color.BLUE, true);
        g2.setPaint(gp);
        assertEquals(gp, g2.getPaint());
        g2.fillRect(0, 0, 300, 300);

        // Test BasicStroke with dashes
        BasicStroke stroke = new BasicStroke(3.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_BEVEL, 10.0f, new float[]{5.0f, 5.0f}, 0.0f);
        g2.setStroke(stroke);
        assertEquals(stroke, g2.getStroke());

        // Test Path2D & Shapes
        Path2D.Double path = new Path2D.Double();
        path.moveTo(50, 50);
        path.lineTo(150, 50);
        path.lineTo(100, 150);
        path.closePath();

        g2.setColor(Color.YELLOW);
        g2.fill(path);
        g2.setColor(Color.GREEN);
        g2.draw(path);

        // Test RoundRectangle, Ellipse, Arc
        g2.draw(new RoundRectangle2D.Double(10, 10, 80, 40, 10, 10));
        g2.fill(new Ellipse2D.Double(200, 50, 60, 60));
        g2.fill(new Arc2D.Double(200, 150, 60, 60, 0, 90, Arc2D.PIE));

        // Test AlphaComposite
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
        assertEquals(0.5f, ((AlphaComposite) g2.getComposite()).getAlpha(), 0.001);

        // Test Transformations
        g2.translate(50, 50);
        g2.rotate(Math.PI / 4);
        g2.scale(1.2, 1.2);
        g2.drawString("Transformed Graphics2D", 0, 0);

        // Test Sub-graphics creation and clipping
        Graphics subG = g2.create(10, 10, 100, 100);
        assertNotNull(subG);
        assertNotNull(subG.getClip());
        subG.dispose();

        g2.dispose();
    }

    @Test
    void testLinearAndRadialGradients() {
        BufferedImage image = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();

        LinearGradientPaint lgp = new LinearGradientPaint(0, 0, 200, 200,
                new float[]{0.0f, 0.5f, 1.0f},
                new Color[]{Color.RED, Color.GREEN, Color.BLUE});
        g2.setPaint(lgp);
        g2.fillRect(0, 0, 200, 200);

        RadialGradientPaint rgp = new RadialGradientPaint(100, 100, 50,
                new float[]{0.0f, 1.0f},
                new Color[]{Color.WHITE, Color.BLACK});
        g2.setPaint(rgp);
        g2.fillOval(50, 50, 100, 100);

        g2.dispose();
    }
}
