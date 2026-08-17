package swingfx.swing.table;

import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.awt.Font;
import swingfx.swing.Icon;
import swingfx.swing.BorderFactory;
import swingfx.swing.JCheckBox;
import swingfx.swing.JLabel;
import swingfx.swing.JTable;
import swingfx.swing.SwingConstants;
import swingfx.swing.border.Border;
import swingfx.swing.plaf.UIResource;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Date;

/**
 * The standard class for rendering (displaying) individual cells in a JTable.
 */
public class DefaultTableCellRenderer extends JLabel implements TableCellRenderer, Serializable {

    protected static Border noFocusBorder = BorderFactory.createEmptyBorder(1, 2, 1, 2);

    private Color unselectedForeground;
    private Color unselectedBackground;

    public DefaultTableCellRenderer() {
        setOpaque(true);
        setBorder(noFocusBorder);
        setName("Table.cellRenderer");
    }

    @Override
    public void setForeground(Color c) {
        super.setForeground(c);
        unselectedForeground = c;
    }

    @Override
    public void setBackground(Color c) {
        super.setBackground(c);
        unselectedBackground = c;
    }

    @Override
    public void updateUI() {
        super.updateUI();
        setForeground(null);
        setBackground(null);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        Color fg = null;
        Color bg = null;

        if (isSelected) {
            fg = (table != null) ? table.getSelectionForeground() : null;
            bg = (table != null) ? table.getSelectionBackground() : null;
            if (fg == null) fg = Color.WHITE;
            if (bg == null) bg = new Color(0, 120, 215);
        } else {
            fg = (unselectedForeground != null) ? unselectedForeground
                    : ((table != null && table.getForeground() != null) ? table.getForeground() : Color.BLACK);
            bg = (unselectedBackground != null) ? unselectedBackground
                    : ((table != null && table.getBackground() != null) ? table.getBackground() : Color.WHITE);
        }

        super.setForeground(fg);
        super.setBackground(bg);

        Font font = (table != null) ? table.getFont() : null;
        setFont(font);

        if (hasFocus) {
            Border focusBorder = BorderFactory.createLineBorder(new Color(0, 120, 215), 1);
            setBorder(focusBorder);
        } else {
            setBorder(noFocusBorder);
        }

        setValue(value);
        return this;
    }

    /**
     * Sets the String object for the cell being rendered to <code>value</code>.
     * Subclasses can override this method to perform custom value formatting.
     */
    protected void setValue(Object value) {
        setText(value == null ? "" : value.toString());
    }

    /**
     * A subclass of <code>DefaultTableCellRenderer</code> that implements <code>UIResource</code>.
     */
    public static class UIResource extends DefaultTableCellRenderer implements swingfx.swing.plaf.UIResource {
    }

    /**
     * Default renderer for numeric values, aligned to the right.
     */
    public static class NumberRenderer extends UIResource {
        public NumberRenderer() {
            super();
            setHorizontalAlignment(SwingConstants.RIGHT);
        }
    }

    /**
     * Default renderer for floating-point and double values.
     */
    public static class DoubleRenderer extends NumberRenderer {
        private final NumberFormat formatter;

        public DoubleRenderer() {
            super();
            formatter = NumberFormat.getInstance();
        }

        @Override
        protected void setValue(Object value) {
            if (value instanceof Number n) {
                setText(formatter.format(n.doubleValue()));
            } else {
                super.setValue(value);
            }
        }
    }

    /**
     * Default renderer for Date and Java time objects.
     */
    public static class DateRenderer extends UIResource {
        private final DateFormat dateFormat;
        private final DateTimeFormatter localDateFormatter;
        private final DateTimeFormatter localDateTimeFormatter;

        public DateRenderer() {
            super();
            dateFormat = DateFormat.getDateInstance(DateFormat.SHORT);
            localDateFormatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT);
            localDateTimeFormatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT);
        }

        @Override
        protected void setValue(Object value) {
            if (value instanceof Date d) {
                setText(dateFormat.format(d));
            } else if (value instanceof LocalDate ld) {
                setText(localDateFormatter.format(ld));
            } else if (value instanceof LocalDateTime ldt) {
                setText(localDateTimeFormatter.format(ldt));
            } else {
                super.setValue(value);
            }
        }
    }

    /**
     * Default renderer for Icon and ImageIcon objects.
     */
    public static class IconRenderer extends UIResource {
        public IconRenderer() {
            super();
            setHorizontalAlignment(SwingConstants.CENTER);
        }

        @Override
        protected void setValue(Object value) {
            if (value instanceof Icon icon) {
                setIcon(icon);
                setText("");
            } else {
                setIcon(null);
                super.setValue(value);
            }
        }
    }

    /**
     * Default renderer for Boolean values using a centered JCheckBox.
     */
    public static class BooleanRenderer extends JCheckBox implements TableCellRenderer, swingfx.swing.plaf.UIResource {
        private static final Border noFocusBorder = BorderFactory.createEmptyBorder(1, 1, 1, 1);

        public BooleanRenderer() {
            super();
            setHorizontalAlignment(SwingConstants.CENTER);
            setBorderPainted(true);
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            if (isSelected) {
                Color selFg = (table != null) ? table.getSelectionForeground() : null;
                Color selBg = (table != null) ? table.getSelectionBackground() : null;
                setForeground(selFg != null ? selFg : Color.WHITE);
                setBackground(selBg != null ? selBg : new Color(0, 120, 215));
            } else {
                Color unselFg = (table != null && table.getForeground() != null) ? table.getForeground() : Color.BLACK;
                Color unselBg = (table != null && table.getBackground() != null) ? table.getBackground() : Color.WHITE;
                setForeground(unselFg);
                setBackground(unselBg);
            }

            setSelected(Boolean.TRUE.equals(value));

            if (hasFocus) {
                setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 1));
            } else {
                setBorder(noFocusBorder);
            }

            return this;
        }
    }
}
