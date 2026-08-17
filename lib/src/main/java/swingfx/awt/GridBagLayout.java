package swingfx.awt;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * The GridBagLayout class is a flexible layout manager that aligns components vertically,
 * horizontally or along their baseline without requiring that the components be of the same size.
 */
public class GridBagLayout implements LayoutManager2, Serializable {

    protected Map<Component, GridBagConstraints> comptable = new HashMap<>();
    protected GridBagConstraints defaultConstraints = new GridBagConstraints();

    public int[] columnWidths;
    public int[] rowHeights;
    public double[] columnWeights;
    public double[] rowWeights;

    public GridBagLayout() {}

    public void setConstraints(Component comp, GridBagConstraints constraints) {
        comptable.put(comp, (GridBagConstraints) constraints.clone());
    }

    public GridBagConstraints getConstraints(Component comp) {
        GridBagConstraints constraints = comptable.get(comp);
        if (constraints == null) {
            constraints = (GridBagConstraints) defaultConstraints.clone();
            comptable.put(comp, constraints);
        }
        return (GridBagConstraints) constraints.clone();
    }

    @Override
    public void addLayoutComponent(Component comp, Object constraints) {
        if (constraints instanceof GridBagConstraints gbc) {
            setConstraints(comp, gbc);
        } else if (constraints != null) {
            throw new IllegalArgumentException("cannot add to layout: constraints must be a GridBagConstraint");
        }
    }

    @Override
    public void addLayoutComponent(String name, Component comp) {}

    @Override
    public void removeLayoutComponent(Component comp) {
        comptable.remove(comp);
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        return calculateLayoutSize(parent, true);
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return calculateLayoutSize(parent, false);
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override
    public float getLayoutAlignmentX(Container target) { return 0.5f; }

    @Override
    public float getLayoutAlignmentY(Container target) { return 0.5f; }

    @Override
    public void invalidateLayout(Container target) {}

    private Dimension calculateLayoutSize(Container parent, boolean preferred) {
        int maxRow = 0;
        int maxCol = 0;
        int curX = 0;
        int curY = 0;

        for (int i = 0; i < parent.getComponentCount(); i++) {
            Component comp = parent.getComponent(i);
            if (!comp.isVisible()) continue;
            GridBagConstraints gbc = comptable.getOrDefault(comp, defaultConstraints);
            int gx = gbc.gridx == GridBagConstraints.RELATIVE ? curX : gbc.gridx;
            int gy = gbc.gridy == GridBagConstraints.RELATIVE ? curY : gbc.gridy;
            int gw = Math.max(1, gbc.gridwidth <= 0 ? 1 : gbc.gridwidth);
            int gh = Math.max(1, gbc.gridheight <= 0 ? 1 : gbc.gridheight);

            maxCol = Math.max(maxCol, gx + gw);
            maxRow = Math.max(maxRow, gy + gh);
            curX = gx + gw;
            curY = gy;
        }

        int[] colWidths = new int[Math.max(1, maxCol)];
        int[] rowHeights = new int[Math.max(1, maxRow)];
        curX = 0; curY = 0;

        for (int i = 0; i < parent.getComponentCount(); i++) {
            Component comp = parent.getComponent(i);
            if (!comp.isVisible()) continue;
            GridBagConstraints gbc = comptable.getOrDefault(comp, defaultConstraints);
            int gx = gbc.gridx == GridBagConstraints.RELATIVE ? curX : gbc.gridx;
            int gy = gbc.gridy == GridBagConstraints.RELATIVE ? curY : gbc.gridy;
            Dimension d = preferred ? comp.getPreferredSize() : comp.getMinimumSize();
            Insets insets = gbc.insets != null ? gbc.insets : new Insets(0, 0, 0, 0);
            int w = d.width + insets.left + insets.right + gbc.ipadx;
            int h = d.height + insets.top + insets.bottom + gbc.ipady;

            if (gx < colWidths.length) colWidths[gx] = Math.max(colWidths[gx], w);
            if (gy < rowHeights.length) rowHeights[gy] = Math.max(rowHeights[gy], h);
            curX = gx + 1;
        }

        int totalW = 0, totalH = 0;
        for (int cw : colWidths) totalW += cw;
        for (int rh : rowHeights) totalH += rh;

        Insets insets = parent.getInsets();
        return new Dimension(totalW + insets.left + insets.right, totalH + insets.top + insets.bottom);
    }

    @Override
    public void layoutContainer(Container parent) {
        int ncomponents = parent.getComponentCount();
        if (ncomponents == 0) return;

        int maxRow = 0;
        int maxCol = 0;
        int curX = 0;
        int curY = 0;

        for (int i = 0; i < ncomponents; i++) {
            Component comp = parent.getComponent(i);
            if (!comp.isVisible()) continue;
            GridBagConstraints gbc = comptable.getOrDefault(comp, defaultConstraints);
            int gx = gbc.gridx == GridBagConstraints.RELATIVE ? curX : gbc.gridx;
            int gy = gbc.gridy == GridBagConstraints.RELATIVE ? curY : gbc.gridy;
            int gw = Math.max(1, gbc.gridwidth <= 0 ? 1 : gbc.gridwidth);
            int gh = Math.max(1, gbc.gridheight <= 0 ? 1 : gbc.gridheight);

            maxCol = Math.max(maxCol, gx + gw);
            maxRow = Math.max(maxRow, gy + gh);
            curX = gx + gw;
            curY = gy;
        }

        int[] colWidths = new int[Math.max(1, maxCol)];
        int[] rowHeights = new int[Math.max(1, maxRow)];
        double[] colWeights = new double[Math.max(1, maxCol)];
        double[] rowWeights = new double[Math.max(1, maxRow)];
        curX = 0; curY = 0;

        for (int i = 0; i < ncomponents; i++) {
            Component comp = parent.getComponent(i);
            if (!comp.isVisible()) continue;
            GridBagConstraints gbc = comptable.getOrDefault(comp, defaultConstraints);
            int gx = gbc.gridx == GridBagConstraints.RELATIVE ? curX : gbc.gridx;
            int gy = gbc.gridy == GridBagConstraints.RELATIVE ? curY : gbc.gridy;
            Dimension d = comp.getPreferredSize();
            Insets insets = gbc.insets != null ? gbc.insets : new Insets(0, 0, 0, 0);
            int w = d.width + insets.left + insets.right + gbc.ipadx;
            int h = d.height + insets.top + insets.bottom + gbc.ipady;

            if (gx < colWidths.length) {
                colWidths[gx] = Math.max(colWidths[gx], w);
                colWeights[gx] = Math.max(colWeights[gx], gbc.weightx);
            }
            if (gy < rowHeights.length) {
                rowHeights[gy] = Math.max(rowHeights[gy], h);
                rowWeights[gy] = Math.max(rowWeights[gy], gbc.weighty);
            }
            curX = gx + 1;
        }

        Insets insets = parent.getInsets();
        int availWidth = parent.getWidth() - (insets.left + insets.right);
        int availHeight = parent.getHeight() - (insets.top + insets.bottom);

        int totalW = 0, totalH = 0;
        double totalWeightX = 0, totalWeightY = 0;
        for (int cw : colWidths) totalW += cw;
        for (int rh : rowHeights) totalH += rh;
        for (double wx : colWeights) totalWeightX += wx;
        for (double wy : rowWeights) totalWeightY += wy;

        int extraW = Math.max(0, availWidth - totalW);
        int extraH = Math.max(0, availHeight - totalH);

        for (int c = 0; c < colWidths.length; c++) {
            if (totalWeightX > 0) {
                colWidths[c] += (int) ((colWeights[c] / totalWeightX) * extraW);
            }
        }
        for (int r = 0; r < rowHeights.length; r++) {
            if (totalWeightY > 0) {
                rowHeights[r] += (int) ((rowWeights[r] / totalWeightY) * extraH);
            }
        }

        int[] colX = new int[colWidths.length + 1];
        int[] rowY = new int[rowHeights.length + 1];
        colX[0] = insets.left;
        rowY[0] = insets.top;
        for (int c = 0; c < colWidths.length; c++) colX[c + 1] = colX[c] + colWidths[c];
        for (int r = 0; r < rowHeights.length; r++) rowY[r + 1] = rowY[r] + rowHeights[r];

        curX = 0; curY = 0;
        for (int i = 0; i < ncomponents; i++) {
            Component comp = parent.getComponent(i);
            if (!comp.isVisible()) continue;
            GridBagConstraints gbc = comptable.getOrDefault(comp, defaultConstraints);
            int gx = gbc.gridx == GridBagConstraints.RELATIVE ? curX : gbc.gridx;
            int gy = gbc.gridy == GridBagConstraints.RELATIVE ? curY : gbc.gridy;
            int gw = Math.max(1, gbc.gridwidth <= 0 ? 1 : gbc.gridwidth);
            int gh = Math.max(1, gbc.gridheight <= 0 ? 1 : gbc.gridheight);

            int cellX = colX[Math.min(gx, colWidths.length)];
            int cellY = rowY[Math.min(gy, rowHeights.length)];
            int cellW = colX[Math.min(gx + gw, colWidths.length)] - cellX;
            int cellH = rowY[Math.min(gy + gh, rowHeights.length)] - cellY;

            Insets in = gbc.insets != null ? gbc.insets : new Insets(0, 0, 0, 0);
            int innerX = cellX + in.left;
            int innerY = cellY + in.top;
            int innerW = Math.max(0, cellW - in.left - in.right);
            int innerH = Math.max(0, cellH - in.top - in.bottom);

            Dimension pref = comp.getPreferredSize();
            int compW = (gbc.fill == GridBagConstraints.BOTH || gbc.fill == GridBagConstraints.HORIZONTAL) ? innerW : Math.min(pref.width + gbc.ipadx, innerW);
            int compH = (gbc.fill == GridBagConstraints.BOTH || gbc.fill == GridBagConstraints.VERTICAL) ? innerH : Math.min(pref.height + gbc.ipady, innerH);

            int compX = innerX;
            int compY = innerY;

            switch (gbc.anchor) {
                case GridBagConstraints.CENTER -> {
                    compX = innerX + (innerW - compW) / 2;
                    compY = innerY + (innerH - compH) / 2;
                }
                case GridBagConstraints.NORTH -> {
                    compX = innerX + (innerW - compW) / 2;
                }
                case GridBagConstraints.SOUTH -> {
                    compX = innerX + (innerW - compW) / 2;
                    compY = innerY + (innerH - compH);
                }
                case GridBagConstraints.EAST -> {
                    compX = innerX + (innerW - compW);
                    compY = innerY + (innerH - compH) / 2;
                }
                case GridBagConstraints.WEST -> {
                    compY = innerY + (innerH - compH) / 2;
                }
            }

            comp.setBounds(compX, compY, compW, compH);
            curX = gx + gw;
            curY = gy;
        }
    }
}
