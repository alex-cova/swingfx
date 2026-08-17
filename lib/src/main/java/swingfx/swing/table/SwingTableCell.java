package swingfx.swing.table;

import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableCell;
import javafx.scene.control.Tooltip;
import javafx.scene.image.ImageView;
import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.awt.Container;
import swingfx.awt.Font;
import swingfx.awt.Graphics;
import swingfx.swing.Icon;
import swingfx.swing.ImageIcon;
import swingfx.awt.Insets;
import swingfx.core.FxGraphics2D;
import swingfx.swing.AbstractButton;
import swingfx.swing.JCheckBox;
import swingfx.swing.JComponent;
import swingfx.swing.JLabel;
import swingfx.swing.JProgressBar;
import swingfx.swing.JTable;
import swingfx.swing.SwingConstants;
import swingfx.swing.border.Border;
import swingfx.swing.border.LineBorder;

/**
 * A JavaFX TableCell implementation that connects to Swing TableCellRenderer instances
 * and renders Swing components seamlessly within JavaFX TableView.
 */
public class SwingTableCell extends TableCell<ObservableList<Object>, Object> {

    private final JTable jTable;
    private final int viewColumnIndex;
    private Canvas customCanvas;
    private CheckBox fxCheckBox;
    private ProgressBar fxProgressBar;

    public SwingTableCell(JTable jTable, int viewColumnIndex) {
        this.jTable = jTable;
        this.viewColumnIndex = viewColumnIndex;
    }

    @Override
    protected void updateItem(Object item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || getIndex() < 0 || jTable == null || getIndex() >= jTable.getRowCount()) {
            setText(null);
            setGraphic(null);
            setStyle(null);
            setTooltip(null);
            return;
        }

        int row = getIndex();
        int col = viewColumnIndex;

        TableCellRenderer renderer = jTable.getCellRenderer(row, col);
        if (renderer == null) {
            renderer = jTable.getDefaultRenderer(Object.class);
        }

        Component comp = jTable.prepareRenderer(renderer, row, col);
        renderComponent(comp, row, col);
    }

    private void renderComponent(Component comp, int row, int col) {
        if (comp == null) {
            setText(null);
            setGraphic(null);
            setStyle(null);
            setTooltip(null);
            return;
        }

        if (hasCustomPainting(comp)) {
            renderCanvas(comp, row, col);
        } else if (comp instanceof JCheckBox cb) {
            renderCheckBox(cb, row, col);
        } else if (comp instanceof JProgressBar pb) {
            renderProgressBar(pb, row, col);
        } else if (comp instanceof JLabel lbl) {
            renderLabel(lbl, row, col);
        } else if (comp instanceof AbstractButton btn) {
            renderButton(btn, row, col);
        } else {
            renderCanvas(comp, row, col);
        }
    }

    private void renderLabel(JLabel label, int row, int col) {
        setText(label.getText());

        Icon icon = label.getIcon();
        if (icon instanceof ImageIcon ii && ii.getImage() != null && ii.getImage().getFxImage() != null) {
            setGraphic(new ImageView(ii.getImage().getFxImage()));
            setContentDisplay(label.getText() != null && !label.getText().isEmpty()
                    ? ContentDisplay.LEFT : ContentDisplay.CENTER);
        } else if (icon != null) {
            int iw = Math.max(1, icon.getIconWidth());
            int ih = Math.max(1, icon.getIconHeight());
            Canvas iconCanvas = new Canvas(iw, ih);
            GraphicsContext igc = iconCanvas.getGraphicsContext2D();
            FxGraphics2D ig2 = new FxGraphics2D(igc);
            icon.paintIcon(label, ig2, 0, 0);
            ig2.dispose();
            setGraphic(iconCanvas);
            setContentDisplay(label.getText() != null && !label.getText().isEmpty()
                    ? ContentDisplay.LEFT : ContentDisplay.CENTER);
        } else {
            setGraphic(null);
            setContentDisplay(ContentDisplay.TEXT_ONLY);
        }

        int hAlign = label.getHorizontalAlignment();
        int vAlign = label.getVerticalAlignment();
        setAlignment(mapAlignment(hAlign, vAlign));

        StringBuilder style = new StringBuilder();

        if (label.isOpaque() && label.getBackground() != null) {
            Color bg = label.getBackground();
            style.append(String.format("-fx-background-color: rgba(%d,%d,%d,%f); ",
                    bg.getRed(), bg.getGreen(), bg.getBlue(), bg.getAlpha() / 255.0));
        } else if (!label.isOpaque()) {
            style.append("-fx-background-color: transparent; ");
        }

        if (label.getForeground() != null) {
            Color fg = label.getForeground();
            style.append(String.format("-fx-text-fill: rgba(%d,%d,%d,%f); ",
                    fg.getRed(), fg.getGreen(), fg.getBlue(), fg.getAlpha() / 255.0));
        }

        Font font = label.getFont();
        if (font != null) {
            style.append(String.format("-fx-font-family: '%s'; -fx-font-size: %dpt; ",
                    font.getFamily(), font.getSize()));
            if (font.isBold()) {
                style.append("-fx-font-weight: bold; ");
            }
            if (font.isItalic()) {
                style.append("-fx-font-style: italic; ");
            }
        }

        Border border = label.getBorder();
        if (border != null) {
            Insets insets = border.getBorderInsets(label);
            if (insets != null) {
                style.append(String.format("-fx-padding: %dpx %dpx %dpx %dpx; ",
                        insets.top, insets.right, insets.bottom, insets.left));
            }
            if (border instanceof LineBorder lb) {
                Color lc = lb.getLineColor();
                int thick = lb.getThickness();
                if (lc != null) {
                    style.append(String.format("-fx-border-color: rgba(%d,%d,%d,%f); -fx-border-width: %dpx; ",
                            lc.getRed(), lc.getGreen(), lc.getBlue(), lc.getAlpha() / 255.0, thick));
                }
            }
        } else {
            style.append("-fx-padding: 2px 5px 2px 5px; ");
        }

        setStyle(style.toString());

        String tt = label.getToolTipText();
        if (tt != null && !tt.isEmpty()) {
            if (getTooltip() == null || !tt.equals(getTooltip().getText())) {
                setTooltip(new Tooltip(tt));
            }
        } else {
            setTooltip(null);
        }
    }

    private void renderCheckBox(JCheckBox cb, int row, int col) {
        setText(cb.getText());
        if (fxCheckBox == null) {
            fxCheckBox = new CheckBox();
            fxCheckBox.setMouseTransparent(true);
        }
        fxCheckBox.setSelected(cb.isSelected());
        fxCheckBox.setDisable(!cb.isEnabled());
        setGraphic(fxCheckBox);
        setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        setAlignment(Pos.CENTER);

        StringBuilder style = new StringBuilder();
        if (cb.isOpaque() && cb.getBackground() != null) {
            Color bg = cb.getBackground();
            style.append(String.format("-fx-background-color: rgba(%d,%d,%d,%f); ",
                    bg.getRed(), bg.getGreen(), bg.getBlue(), bg.getAlpha() / 255.0));
        } else if (!cb.isOpaque()) {
            style.append("-fx-background-color: transparent; ");
        }
        style.append("-fx-padding: 2px 5px 2px 5px; ");
        setStyle(style.toString());

        String tt = cb.getToolTipText();
        if (tt != null && !tt.isEmpty()) {
            setTooltip(new Tooltip(tt));
        } else {
            setTooltip(null);
        }
    }

    private void renderProgressBar(JProgressBar pb, int row, int col) {
        if (fxProgressBar == null) {
            fxProgressBar = new ProgressBar();
            fxProgressBar.setMaxWidth(Double.MAX_VALUE);
        }
        fxProgressBar.setProgress(pb.getPercentComplete());
        setGraphic(fxProgressBar);
        setText(pb.isStringPainted() ? pb.getString() : null);
        setContentDisplay(pb.isStringPainted() ? ContentDisplay.TEXT_ONLY : ContentDisplay.GRAPHIC_ONLY);
        setAlignment(Pos.CENTER);
        setStyle("-fx-padding: 2px 5px 2px 5px; ");
    }

    private void renderButton(AbstractButton btn, int row, int col) {
        setText(btn.getText());
        setAlignment(Pos.CENTER);
        StringBuilder style = new StringBuilder();
        if (btn.isOpaque() && btn.getBackground() != null) {
            Color bg = btn.getBackground();
            style.append(String.format("-fx-background-color: rgba(%d,%d,%d,%f); ",
                    bg.getRed(), bg.getGreen(), bg.getBlue(), bg.getAlpha() / 255.0));
        }
        if (btn.getForeground() != null) {
            Color fg = btn.getForeground();
            style.append(String.format("-fx-text-fill: rgba(%d,%d,%d,%f); ",
                    fg.getRed(), fg.getGreen(), fg.getBlue(), fg.getAlpha() / 255.0));
        }
        style.append("-fx-padding: 2px 5px 2px 5px; ");
        setStyle(style.toString());
        setGraphic(null);
    }

    private void renderCanvas(Component comp, int row, int col) {
        if (customCanvas == null) {
            customCanvas = new Canvas();
        }
        double w = getWidth();
        double h = getHeight();
        if (w <= 0 && getTableColumn() != null) {
            w = getTableColumn().getWidth();
        }
        if (w <= 0) w = 100;
        if (h <= 0) h = jTable.getRowHeight() > 0 ? jTable.getRowHeight() : 22;

        paintOnCanvas(comp, w, h);

        setGraphic(customCanvas);
        setText(null);
        setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        setStyle("-fx-padding: 0; -fx-background-color: transparent;");
    }

    private void paintOnCanvas(Component comp, double w, double h) {
        if (customCanvas == null) customCanvas = new Canvas();
        customCanvas.setWidth(w);
        customCanvas.setHeight(h);

        comp.setBounds(0, 0, (int) w, (int) h);
        comp.validate();
        if (comp instanceof Container container) {
            container.doLayout();
        }

        GraphicsContext gc = customCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, w, h);
        FxGraphics2D g2 = new FxGraphics2D(gc);
        comp.paint(g2);
        g2.dispose();
    }

    @Override
    protected void layoutChildren() {
        super.layoutChildren();
        if (getGraphic() == customCanvas && customCanvas != null) {
            double w = getWidth();
            double h = getHeight();
            if (w > 0 && h > 0 && (customCanvas.getWidth() != w || customCanvas.getHeight() != h)) {
                int row = getIndex();
                int col = viewColumnIndex;
                if (row >= 0 && row < jTable.getRowCount()) {
                    TableCellRenderer renderer = jTable.getCellRenderer(row, col);
                    if (renderer != null) {
                        Component comp = jTable.prepareRenderer(renderer, row, col);
                        paintOnCanvas(comp, w, h);
                    }
                }
            }
        }
    }

    private Pos mapAlignment(int hAlign, int vAlign) {
        boolean isLeft = (hAlign == SwingConstants.LEFT || hAlign == SwingConstants.LEADING);
        boolean isRight = (hAlign == SwingConstants.RIGHT || hAlign == SwingConstants.TRAILING);
        boolean isTop = (vAlign == SwingConstants.TOP);
        boolean isBottom = (vAlign == SwingConstants.BOTTOM);

        if (isTop) {
            if (isLeft) return Pos.TOP_LEFT;
            if (isRight) return Pos.TOP_RIGHT;
            return Pos.TOP_CENTER;
        } else if (isBottom) {
            if (isLeft) return Pos.BOTTOM_LEFT;
            if (isRight) return Pos.BOTTOM_RIGHT;
            return Pos.BOTTOM_CENTER;
        } else {
            if (isLeft) return Pos.CENTER_LEFT;
            if (isRight) return Pos.CENTER_RIGHT;
            return Pos.CENTER;
        }
    }

    private static boolean hasCustomPainting(Component comp) {
        if (comp == null) return false;
        Class<?> clazz = comp.getClass();
        if (clazz == DefaultTableCellRenderer.class ||
            clazz == DefaultTableCellRenderer.UIResource.class ||
            clazz == DefaultTableCellRenderer.NumberRenderer.class ||
            clazz == DefaultTableCellRenderer.DoubleRenderer.class ||
            clazz == DefaultTableCellRenderer.DateRenderer.class ||
            clazz == DefaultTableCellRenderer.IconRenderer.class ||
            clazz == DefaultTableCellRenderer.BooleanRenderer.class ||
            clazz == JLabel.class) {
            return false;
        }
        if (comp instanceof Container container && container.getComponentCount() > 0) {
            return true;
        }

        try {
            clazz.getDeclaredMethod("paintComponent", Graphics.class);
            return true;
        } catch (NoSuchMethodException ignored) {}
        try {
            clazz.getDeclaredMethod("paint", Graphics.class);
            return true;
        } catch (NoSuchMethodException ignored) {}

        Class<?> cur = clazz.getSuperclass();
        while (cur != null && cur != JComponent.class && cur != JLabel.class && cur != Component.class) {
            try {
                cur.getDeclaredMethod("paintComponent", Graphics.class);
                return true;
            } catch (NoSuchMethodException ignored) {}
            try {
                cur.getDeclaredMethod("paint", Graphics.class);
                return true;
            } catch (NoSuchMethodException ignored) {}
            cur = cur.getSuperclass();
        }
        return false;
    }
}
