package org.example;

import org.junit.jupiter.api.Test;
import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.awt.Font;
import swingfx.awt.Graphics;
import swingfx.swing.Icon;
import swingfx.swing.ImageIcon;
import swingfx.swing.*;
import swingfx.swing.table.*;
import java.text.DecimalFormat;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class CustomTableRendererTest {

    @Test
    void testDefaultTableCellRenderer() {
        JTable table = new JTable(new Object[][]{{"Hello"}}, new Object[]{"Col1"});
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();

        Component c = renderer.getTableCellRendererComponent(table, "Hello", false, false, 0, 0);
        assertTrue(c instanceof JLabel);
        JLabel lbl = (JLabel) c;
        assertEquals("Hello", lbl.getText());
        assertEquals(Color.BLACK, lbl.getForeground());
        assertEquals(Color.WHITE, lbl.getBackground());

        // Test selected state
        Component selectedComp = renderer.getTableCellRendererComponent(table, "Hello", true, false, 0, 0);
        JLabel selectedLbl = (JLabel) selectedComp;
        assertEquals(table.getSelectionForeground(), selectedLbl.getForeground());
        assertEquals(table.getSelectionBackground(), selectedLbl.getBackground());
    }

    @Test
    void testBuiltInTypeRenderers() {
        JTable table = new JTable();

        // 1. Number renderer
        TableCellRenderer numRenderer = table.getDefaultRenderer(Number.class);
        assertNotNull(numRenderer);
        Component numComp = numRenderer.getTableCellRendererComponent(table, 12345, false, false, 0, 0);
        assertTrue(numComp instanceof JLabel);
        assertEquals(SwingConstants.RIGHT, ((JLabel) numComp).getHorizontalAlignment());

        // 2. Double renderer
        TableCellRenderer dblRenderer = table.getDefaultRenderer(Double.class);
        assertNotNull(dblRenderer);
        Component dblComp = dblRenderer.getTableCellRendererComponent(table, 1234.56, false, false, 0, 0);
        assertTrue(dblComp instanceof JLabel);
        assertTrue(((JLabel) dblComp).getText().contains("1,234.56") || ((JLabel) dblComp).getText().contains("1234.56"));

        // 3. Boolean renderer
        TableCellRenderer boolRenderer = table.getDefaultRenderer(Boolean.class);
        assertNotNull(boolRenderer);
        Component boolComp = boolRenderer.getTableCellRendererComponent(table, Boolean.TRUE, false, false, 0, 0);
        assertTrue(boolComp instanceof JCheckBox);
        assertTrue(((JCheckBox) boolComp).isSelected());

        // 4. Date renderer
        TableCellRenderer dateRenderer = table.getDefaultRenderer(LocalDate.class);
        assertNotNull(dateRenderer);
        Component dateComp = dateRenderer.getTableCellRendererComponent(table, LocalDate.of(2026, 8, 17), false, false, 0, 0);
        assertTrue(dateComp instanceof JLabel);
        assertFalse(((JLabel) dateComp).getText().isEmpty());

        // 5. Icon renderer
        TableCellRenderer iconRenderer = table.getDefaultRenderer(Icon.class);
        assertNotNull(iconRenderer);
        ImageIcon testIcon = new ImageIcon();
        Component iconComp = iconRenderer.getTableCellRendererComponent(table, testIcon, false, false, 0, 0);
        assertTrue(iconComp instanceof JLabel);
        assertEquals(SwingConstants.CENTER, ((JLabel) iconComp).getHorizontalAlignment());
    }

    @Test
    void testCustomTableCellRendererViaColumn() {
        Object[][] data = {
                {"Alice", 95, "PASSED"},
                {"Bob", 40, "FAILED"}
        };
        Object[] cols = {"Name", "Score", "Status"};
        JTable table = new JTable(data, cols);

        // Custom renderer for Status column with custom colors and tooltips
        TableCellRenderer statusRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String status = (String) value;
                if ("PASSED".equals(status)) {
                    setBackground(new Color(200, 255, 200));
                    setForeground(new Color(0, 100, 0));
                    setToolTipText("Student passed successfully");
                } else {
                    setBackground(new Color(255, 200, 200));
                    setForeground(Color.RED);
                    setToolTipText("Student needs improvement");
                }
                return this;
            }
        };

        // Set renderer via column model
        table.getColumn("Status").setCellRenderer(statusRenderer);
        assertEquals(statusRenderer, table.getCellRenderer(0, 2));
        assertEquals(statusRenderer, table.getCellRenderer(1, 2));

        // Prepare renderer for Row 0 ("PASSED")
        Component passComp = table.prepareRenderer(table.getCellRenderer(0, 2), 0, 2);
        assertTrue(passComp instanceof JLabel);
        JLabel passLbl = (JLabel) passComp;
        assertEquals("PASSED", passLbl.getText());
        assertEquals(new Color(200, 255, 200), passLbl.getBackground());
        assertEquals(new Color(0, 100, 0), passLbl.getForeground());
        assertEquals("Student passed successfully", passLbl.getToolTipText());

        // Prepare renderer for Row 1 ("FAILED")
        Component failComp = table.prepareRenderer(table.getCellRenderer(1, 2), 1, 2);
        JLabel failLbl = (JLabel) failComp;
        assertEquals("FAILED", failLbl.getText());
        assertEquals(new Color(255, 200, 200), failLbl.getBackground());
        assertEquals(Color.RED, failLbl.getForeground());
        assertEquals("Student needs improvement", failLbl.getToolTipText());
    }

    static class Currency {
        final double amount;
        Currency(double amount) { this.amount = amount; }
    }

    @Test
    void testCustomTableCellRendererViaDefaultRendererByClass() {
        JTable table = new JTable(new Object[][]{
                {"Item 1", new Currency(19.99)},
                {"Item 2", new Currency(1499.50)}
        }, new Object[]{"Item", "Price"}) {
            @Override
            public Class<?> getColumnClass(int column) {
                return column == 1 ? Currency.class : String.class;
            }
        };

        DecimalFormat df = new DecimalFormat("$#,##0.00");
        TableCellRenderer currencyRenderer = new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object value) {
                if (value instanceof Currency c) {
                    setText(df.format(c.amount));
                } else {
                    super.setValue(value);
                }
            }
        };

        table.setDefaultRenderer(Currency.class, currencyRenderer);
        assertEquals(currencyRenderer, table.getDefaultRenderer(Currency.class));
        assertEquals(currencyRenderer, table.getCellRenderer(0, 1));

        Component c1 = table.prepareRenderer(table.getCellRenderer(0, 1), 0, 1);
        assertEquals("$19.99", ((JLabel) c1).getText());

        Component c2 = table.prepareRenderer(table.getCellRenderer(1, 1), 1, 1);
        assertEquals("$1,499.50", ((JLabel) c2).getText());
    }

    @Test
    void testOverriddenGetCellRenderer() {
        TableCellRenderer highlightRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setFont(new Font("Dialog", Font.BOLD, 16));
                setBackground(Color.YELLOW);
                return this;
            }
        };

        JTable table = new JTable(new Object[][]{
                {"Normal", 10},
                {"Special", 99}
        }, new Object[]{"Text", "Value"}) {
            @Override
            public TableCellRenderer getCellRenderer(int row, int column) {
                if (row == 1 && column == 0) {
                    return highlightRenderer;
                }
                return super.getCellRenderer(row, column);
            }
        };

        assertEquals(highlightRenderer, table.getCellRenderer(1, 0));
        assertNotEquals(highlightRenderer, table.getCellRenderer(0, 0));

        Component comp = table.prepareRenderer(table.getCellRenderer(1, 0), 1, 0);
        assertEquals(Color.YELLOW, comp.getBackground());
        assertTrue(comp.getFont().isBold());
    }

    @Test
    void testOverriddenPrepareRendererZebraStriping() {
        JTable table = new JTable(new Object[][]{
                {"Row 0"},
                {"Row 1"},
                {"Row 2"}
        }, new Object[]{"Column"}) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240));
                }
                return c;
            }
        };

        Component c0 = table.prepareRenderer(table.getCellRenderer(0, 0), 0, 0);
        assertEquals(Color.WHITE, c0.getBackground());

        Component c1 = table.prepareRenderer(table.getCellRenderer(1, 0), 1, 0);
        assertEquals(new Color(240, 240, 240), c1.getBackground());

        Component c2 = table.prepareRenderer(table.getCellRenderer(2, 0), 2, 0);
        assertEquals(Color.WHITE, c2.getBackground());
    }

    @Test
    void testCustomComponentRendererWithJProgressBar() {
        class ProgressBarRenderer extends JProgressBar implements TableCellRenderer {
            public ProgressBarRenderer() {
                super(0, 100);
                setStringPainted(true);
            }

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                int val = (value instanceof Number n) ? n.intValue() : 0;
                setValue(val);
                setString(val + "%");
                return this;
            }
        }

        JTable table = new JTable(new Object[][]{
                {"Download 1", 75},
                {"Download 2", 100}
        }, new Object[]{"Task", "Progress"});

        ProgressBarRenderer pbr = new ProgressBarRenderer();
        table.getColumn("Progress").setCellRenderer(pbr);

        Component c = table.prepareRenderer(table.getCellRenderer(0, 1), 0, 1);
        assertTrue(c instanceof JProgressBar);
        JProgressBar pb = (JProgressBar) c;
        assertEquals(75, pb.getValue());
        assertEquals("75%", pb.getString());
    }

    @Test
    void testCustomComponentRendererWithCustomPainting() {
        class StarRatingRenderer extends JComponent implements TableCellRenderer {
            private int stars;
            private boolean painted = false;

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                this.stars = (value instanceof Number n) ? n.intValue() : 0;
                return this;
            }

            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                painted = true;
                g.setColor(Color.ORANGE);
                for (int i = 0; i < stars; i++) {
                    g.fillRect(i * 15 + 2, 2, 12, 12);
                }
            }
        }

        StarRatingRenderer starRenderer = new StarRatingRenderer();
        JTable table = new JTable(new Object[][]{{"Hotel", 5}}, new Object[]{"Name", "Rating"});
        table.getColumn("Rating").setCellRenderer(starRenderer);

        Component c = table.prepareRenderer(table.getCellRenderer(0, 1), 0, 1);
        assertSame(starRenderer, c);
        assertEquals(5, starRenderer.stars);
    }

    @Test
    void testCustomJPanelRenderer() {
        class CardCellRenderer extends JPanel implements TableCellRenderer {
            private final JLabel title = new JLabel();
            private final JLabel subtitle = new JLabel();

            public CardCellRenderer() {
                setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
                add(title);
                add(subtitle);
            }

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                title.setText("Title: " + value);
                subtitle.setText("Row #" + row);
                return this;
            }
        }

        CardCellRenderer cardRenderer = new CardCellRenderer();
        JTable table = new JTable(new Object[][]{{"Item A"}}, new Object[]{"Card"});
        table.getColumn("Card").setCellRenderer(cardRenderer);

        Component c = table.prepareRenderer(table.getCellRenderer(0, 0), 0, 0);
        assertSame(cardRenderer, c);
        assertEquals(2, cardRenderer.getComponentCount());
        assertEquals("Title: Item A", cardRenderer.title.getText());
        assertEquals("Row #0", cardRenderer.subtitle.getText());
    }

    @Test
    void testJTableHeaderAndHeaderRenderer() {
        JTable table = new JTable(new Object[][]{{"Data"}}, new Object[]{"Header Title"});
        assertNotNull(table.getTableHeader());
        assertEquals(table, table.getTableHeader().getTable());

        // Custom header renderer
        TableCellRenderer customHeaderRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setText("[" + value + "]");
                setBackground(Color.DARK_GRAY);
                setForeground(Color.CYAN);
                return this;
            }
        };

        table.getColumn("Header Title").setHeaderRenderer(customHeaderRenderer);
        assertEquals(customHeaderRenderer, table.getColumn("Header Title").getHeaderRenderer());

        Component headerComp = customHeaderRenderer.getTableCellRendererComponent(table, "Header Title", false, false, -1, 0);
        assertTrue(headerComp instanceof JLabel);
        assertEquals("[Header Title]", ((JLabel) headerComp).getText());
        assertEquals(Color.DARK_GRAY, headerComp.getBackground());
        assertEquals(Color.CYAN, headerComp.getForeground());
    }
}
