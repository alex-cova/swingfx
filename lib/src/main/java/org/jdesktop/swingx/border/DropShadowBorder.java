package org.jdesktop.swingx.border;

import swingfx.awt.*;
import swingfx.swing.border.AbstractBorder;

/**
 * A border that adds a drop shadow effect around a component.
 * Drop-in replacement for org.jdesktop.swingx.border.DropShadowBorder.
 * <p>
 * Note: In the SwingFx environment, this renders as a simple empty border
 * with shadow insets. The visual shadow effect is decorative and may differ
 * from the original SwingX implementation.
 */
public class DropShadowBorder extends AbstractBorder {

    private Color shadowColor = new Color(0, 0, 0, 50);
    private int shadowSize = 5;
    private float shadowOpacity = 0.5f;
    private int cornerSize = 12;
    private boolean showTopShadow = true;
    private boolean showLeftShadow = true;
    private boolean showBottomShadow = true;
    private boolean showRightShadow = true;

    public DropShadowBorder() {
    }

    public DropShadowBorder(Color shadowColor, int shadowSize) {
        this.shadowColor = shadowColor;
        this.shadowSize = shadowSize;
    }

    public Color getShadowColor() {
        return shadowColor;
    }

    public void setShadowColor(Color shadowColor) {
        this.shadowColor = shadowColor;
    }

    public int getShadowSize() {
        return shadowSize;
    }

    public void setShadowSize(int shadowSize) {
        this.shadowSize = shadowSize;
    }

    public float getShadowOpacity() {
        return shadowOpacity;
    }

    public void setShadowOpacity(float shadowOpacity) {
        this.shadowOpacity = shadowOpacity;
    }

    public int getCornerSize() {
        return cornerSize;
    }

    public void setCornerSize(int cornerSize) {
        this.cornerSize = cornerSize;
    }

    public boolean isShowTopShadow() {
        return showTopShadow;
    }

    public void setShowTopShadow(boolean showTopShadow) {
        this.showTopShadow = showTopShadow;
    }

    public boolean isShowLeftShadow() {
        return showLeftShadow;
    }

    public void setShowLeftShadow(boolean showLeftShadow) {
        this.showLeftShadow = showLeftShadow;
    }

    public boolean isShowBottomShadow() {
        return showBottomShadow;
    }

    public void setShowBottomShadow(boolean showBottomShadow) {
        this.showBottomShadow = showBottomShadow;
    }

    public boolean isShowRightShadow() {
        return showRightShadow;
    }

    public void setShowRightShadow(boolean showRightShadow) {
        this.showRightShadow = showRightShadow;
    }

    @Override
    public Insets getBorderInsets(Component c) {
        int top = showTopShadow ? shadowSize : 0;
        int left = showLeftShadow ? shadowSize : 0;
        int bottom = showBottomShadow ? shadowSize : 0;
        int right = showRightShadow ? shadowSize : 0;
        return new Insets(top, left, bottom, right);
    }
}
