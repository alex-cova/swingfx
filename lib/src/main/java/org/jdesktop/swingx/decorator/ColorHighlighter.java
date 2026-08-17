package org.jdesktop.swingx.decorator;

import swingfx.awt.Color;

/**
 * A Highlighter that applies a color to the foreground or background.
 */
public class ColorHighlighter implements Highlighter {

    private Color background;
    private Color foreground;
    private Color selectedBackground;
    private Color selectedForeground;

    public ColorHighlighter() {}

    public ColorHighlighter(Color background, Color foreground) {
        this.background = background;
        this.foreground = foreground;
    }

    public ColorHighlighter(Color background, Color foreground, Color selectedBackground, Color selectedForeground) {
        this.background = background;
        this.foreground = foreground;
        this.selectedBackground = selectedBackground;
        this.selectedForeground = selectedForeground;
    }

    public Color getBackground() { return background; }
    public void setBackground(Color background) { this.background = background; }
    public Color getForeground() { return foreground; }
    public void setForeground(Color foreground) { this.foreground = foreground; }
    public Color getSelectedBackground() { return selectedBackground; }
    public void setSelectedBackground(Color selectedBackground) { this.selectedBackground = selectedBackground; }
    public Color getSelectedForeground() { return selectedForeground; }
    public void setSelectedForeground(Color selectedForeground) { this.selectedForeground = selectedForeground; }
}
