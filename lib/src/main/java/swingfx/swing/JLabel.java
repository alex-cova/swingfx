package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import swingfx.awt.Component;
import swingfx.awt.Dimension;
import swingfx.awt.Font;
import swingfx.swing.Icon;
import swingfx.swing.ImageIcon;
import swingfx.core.SwingFxToolkit;

/**
 * A display area for a short text string or an image, or both.
 */
public class JLabel extends JComponent implements SwingConstants {

    private String text = "";
    private Icon defaultIcon;
    private Component labelFor;
    private int iconTextGap = 4;
    private int horizontalAlignment = LEADING;
    private int verticalAlignment = CENTER;
    private int horizontalTextPosition = TRAILING;
    private int verticalTextPosition = CENTER;

    public JLabel() {
        this("", null, LEADING);
    }

    public JLabel(String text) {
        this(text, null, LEADING);
    }

    public JLabel(Icon image) {
        this(null, image, CENTER);
    }

    public JLabel(String text, int horizontalAlignment) {
        this(text, null, horizontalAlignment);
    }

    public JLabel(Icon image, int horizontalAlignment) {
        this(null, image, horizontalAlignment);
    }

    public JLabel(String text, Icon icon, int horizontalAlignment) {
        setText(text);
        setIcon(icon);
        setHorizontalAlignment(horizontalAlignment);
    }

    @Override
    protected Node createFxNode() {
        Label lbl = new Label();
        return lbl;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        String old = this.text;
        this.text = text != null ? text : "";
        changeSupport.firePropertyChange("text", old, this.text);
        if (fxNode instanceof Label lbl) {
            SwingFxToolkit.runOnFxThread(() -> lbl.setText(this.text));
        }
        revalidate();
        repaint();
    }

    public Icon getIcon() {
        return defaultIcon;
    }

    public void setIcon(Icon icon) {
        Icon old = this.defaultIcon;
        this.defaultIcon = icon;
        changeSupport.firePropertyChange("icon", old, icon);
        if (fxNode instanceof Label lbl) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (icon instanceof ImageIcon ii && ii.getImage() != null && ii.getImage().getFxImage() != null) {
                    lbl.setGraphic(new ImageView(ii.getImage().getFxImage()));
                } else {
                    lbl.setGraphic(null);
                }
            });
        }
        revalidate();
        repaint();
    }

    public int getHorizontalAlignment() { return horizontalAlignment; }
    public void setHorizontalAlignment(int horizontalAlignment) { this.horizontalAlignment = horizontalAlignment; }

    public int getVerticalAlignment() { return verticalAlignment; }
    public void setVerticalAlignment(int verticalAlignment) { this.verticalAlignment = verticalAlignment; }

    public int getHorizontalTextPosition() { return horizontalTextPosition; }
    public void setHorizontalTextPosition(int horizontalTextPosition) { this.horizontalTextPosition = horizontalTextPosition; }

    public int getVerticalTextPosition() { return verticalTextPosition; }
    public void setVerticalTextPosition(int verticalTextPosition) { this.verticalTextPosition = verticalTextPosition; }

    public int getIconTextGap() { return iconTextGap; }
    public void setIconTextGap(int iconTextGap) { this.iconTextGap = iconTextGap; }

    public Component getLabelFor() { return labelFor; }
    public void setLabelFor(Component c) { this.labelFor = c; }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        Font f = getFont();
        int charW = f != null ? (int) (f.getSize2D() * 0.6) : 8;
        int charH = f != null ? (int) (f.getSize2D() * 1.4) : 18;
        int iconW = defaultIcon != null ? defaultIcon.getIconWidth() + iconTextGap : 0;
        int iconH = defaultIcon != null ? defaultIcon.getIconHeight() : 0;
        int w = text.length() * charW + iconW + 4;
        int h = Math.max(charH, iconH) + 4;
        return new Dimension(w, h);
    }

    @Override
    public String getUIClassID() {
        return "LabelUI";
    }
}
