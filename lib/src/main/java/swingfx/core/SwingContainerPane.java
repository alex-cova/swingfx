package swingfx.core;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import swingfx.awt.Container;
import swingfx.awt.Dimension;
import swingfx.awt.Graphics2D;

/**
 * A JavaFX Pane subclass that delegates all sizing and layout logic to a Swing Container and its LayoutManager,
 * and maintains an underlying Canvas for custom Swing painting (paintComponent, paintBorder).
 */
public class SwingContainerPane extends Pane {

    private final Container container;
    private final Canvas canvas = new Canvas();

    public SwingContainerPane(Container container) {
        this.container = container;
        setManaged(true);
        canvas.setManaged(false);
        getChildren().add(0, canvas);

        widthProperty().addListener((obs, oldV, newV) -> {
            canvas.setWidth(newV.doubleValue());
            repaintCanvas();
        });
        heightProperty().addListener((obs, oldV, newV) -> {
            canvas.setHeight(newV.doubleValue());
            repaintCanvas();
        });
    }

    public Container getContainer() {
        return container;
    }

    public Canvas getCanvas() {
        return canvas;
    }

    public void repaintCanvas() {
        if (container == null) return;
        double w = canvas.getWidth();
        double h = canvas.getHeight();
        if (w <= 0 || h <= 0) return;

        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, w, h);
        Graphics2D g2 = new FxGraphics2D(gc);
        container.paint(g2);
        g2.dispose();
    }

    @Override
    protected void layoutChildren() {
        double w = getWidth();
        double h = getHeight();
        if (w > 0 && h > 0) {
            if (canvas.getWidth() != w) canvas.setWidth(w);
            if (canvas.getHeight() != h) canvas.setHeight(h);
            repaintCanvas();
        }
        if (container != null) {
            container.doLayout();
        }
    }

    @Override
    protected double computePrefWidth(double height) {
        if (container != null) {
            Dimension d = container.getPreferredSize();
            if (d != null) return d.width;
        }
        return super.computePrefWidth(height);
    }

    @Override
    protected double computePrefHeight(double width) {
        if (container != null) {
            Dimension d = container.getPreferredSize();
            if (d != null) return d.height;
        }
        return super.computePrefHeight(width);
    }

    @Override
    protected double computeMinWidth(double height) {
        if (container != null) {
            Dimension d = container.getMinimumSize();
            if (d != null) return d.width;
        }
        return super.computeMinWidth(height);
    }

    @Override
    protected double computeMinHeight(double width) {
        if (container != null) {
            Dimension d = container.getMinimumSize();
            if (d != null) return d.height;
        }
        return super.computeMinHeight(width);
    }
}
