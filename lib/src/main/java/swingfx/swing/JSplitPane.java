package swingfx.swing;

import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.SplitPane;
import swingfx.awt.Component;
import swingfx.core.SwingFxToolkit;

/**
 * JSplitPane is used to divide two (and only two) Components.
 */
public class JSplitPane extends JComponent {
    public static final int HORIZONTAL_SPLIT = 1;
    public static final int VERTICAL_SPLIT = 0;
    public static final String LEFT = "left";
    public static final String RIGHT = "right";
    public static final String TOP = "top";
    public static final String BOTTOM = "bottom";

    private int orientation = HORIZONTAL_SPLIT;
    private Component leftComponent;
    private Component rightComponent;
    private int dividerLocation = -1;
    private double resizeWeight = 0.5;
    private boolean oneTouchExpandable = false;

    public JSplitPane() {
        this(HORIZONTAL_SPLIT, false, new JButton("Left"), new JButton("Right"));
    }

    public JSplitPane(int newOrientation) {
        this(newOrientation, false, null, null);
    }

    public JSplitPane(int newOrientation, boolean newContinuousLayout) {
        this(newOrientation, newContinuousLayout, null, null);
    }

    public JSplitPane(int newOrientation, Component newLeftComponent, Component newRightComponent) {
        this(newOrientation, false, newLeftComponent, newRightComponent);
    }

    public JSplitPane(int newOrientation, boolean newContinuousLayout, Component newLeftComponent, Component newRightComponent) {
        this.orientation = newOrientation;
        setLeftComponent(newLeftComponent);
        setRightComponent(newRightComponent);
    }

    @Override
    protected Node createFxNode() {
        SplitPane sp = new SplitPane();
        sp.setOrientation(orientation == VERTICAL_SPLIT ? Orientation.VERTICAL : Orientation.HORIZONTAL);
        return sp;
    }

    public int getOrientation() { return orientation; }
    public void setOrientation(int orientation) {
        this.orientation = orientation;
        if (fxNode instanceof SplitPane sp) {
            SwingFxToolkit.runOnFxThread(() ->
                    sp.setOrientation(orientation == VERTICAL_SPLIT ? Orientation.VERTICAL : Orientation.HORIZONTAL));
        }
    }

    public void setLeftComponent(Component comp) {
        if (leftComponent != null) remove(leftComponent);
        this.leftComponent = comp;
        if (comp != null) add(comp);
        syncFxSplitItems();
    }

    public Component getLeftComponent() { return leftComponent; }

    public void setRightComponent(Component comp) {
        if (rightComponent != null) remove(rightComponent);
        this.rightComponent = comp;
        if (comp != null) add(comp);
        syncFxSplitItems();
    }

    public Component getRightComponent() { return rightComponent; }

    public void setTopComponent(Component comp) { setLeftComponent(comp); }
    public Component getTopComponent() { return getLeftComponent(); }

    public void setBottomComponent(Component comp) { setRightComponent(comp); }
    public Component getBottomComponent() { return getRightComponent(); }

    public void setDividerLocation(double proportionalLocation) {
        if (fxNode instanceof SplitPane sp) {
            SwingFxToolkit.runOnFxThread(() -> sp.setDividerPositions(proportionalLocation));
        }
    }

    public void setDividerLocation(int location) {
        this.dividerLocation = location;
        if (fxNode instanceof SplitPane sp && getWidth() > 0) {
            double prop = (double) location / (double) (orientation == HORIZONTAL_SPLIT ? getWidth() : getHeight());
            SwingFxToolkit.runOnFxThread(() -> sp.setDividerPositions(prop));
        }
    }

    public int getDividerLocation() {
        if (fxNode instanceof SplitPane sp && sp.getDividerPositions().length > 0) {
            double prop = sp.getDividerPositions()[0];
            return (int) Math.round(prop * (orientation == HORIZONTAL_SPLIT ? getWidth() : getHeight()));
        }
        return dividerLocation;
    }

    public double getResizeWeight() { return resizeWeight; }
    public void setResizeWeight(double value) { this.resizeWeight = value; }

    public boolean isOneTouchExpandable() { return oneTouchExpandable; }
    public void setOneTouchExpandable(boolean b) { this.oneTouchExpandable = b; }

    private void syncFxSplitItems() {
        if (fxNode instanceof SplitPane sp) {
            SwingFxToolkit.runOnFxThread(() -> {
                sp.getItems().clear();
                if (leftComponent != null && leftComponent.getFxNode() != null) {
                    sp.getItems().add(leftComponent.getFxNode());
                }
                if (rightComponent != null && rightComponent.getFxNode() != null) {
                    sp.getItems().add(rightComponent.getFxNode());
                }
            });
        }
    }
}
