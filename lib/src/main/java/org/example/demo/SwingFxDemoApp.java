package org.example.demo;

import swingfx.awt.*;
import swingfx.awt.event.*;
import swingfx.swing.*;
import swingfx.swing.border.Border;
import swingfx.swing.table.*;
import swingfx.swing.tree.DefaultMutableTreeNode;
import swingfx.swing.tree.DefaultTreeModel;

/**
 * A comprehensive Swing application demonstrating drop-in compatibility with SwingFx!
 * Notice that ONLY imports are from swingfx.swing.* and swingfx.awt.* - all other code is 100% standard Swing.
 */
public class SwingFxDemoApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    public static JFrame createAndShowGUI() {
        JFrame frame = new JFrame("SwingFx Showcase - 100% Swing API on JavaFX Backend");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 650);

        // --- Menu Bar ---
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem openItem = new JMenuItem("Open File...");
        openItem.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int res = chooser.showOpenDialog(frame);
            if (res == JFileChooser.APPROVE_OPTION) {
                JOptionPane.showMessageDialog(frame, "Selected: " + chooser.getSelectedFile().getName());
            }
        });

        JMenuItem colorItem = new JMenuItem("Pick Color...");
        colorItem.addActionListener(e -> {
            Color c = JColorChooser.showDialog(frame, "Choose Theme Color", Color.BLUE);
            if (c != null) {
                JOptionPane.showMessageDialog(frame, "Chosen RGB: " + c.getRed() + ", " + c.getGreen() + ", " + c.getBlue());
            }
        });

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> frame.dispose());

        fileMenu.add(openItem);
        fileMenu.add(colorItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu viewMenu = new JMenu("View");
        JCheckBoxMenuItem toggleGridItem = new JCheckBoxMenuItem("Show Grid Lines", true);
        JRadioButtonMenuItem lightTheme = new JRadioButtonMenuItem("Light Mode", true);
        JRadioButtonMenuItem darkTheme = new JRadioButtonMenuItem("Dark Mode", false);
        ButtonGroup themeGroup = new ButtonGroup();
        themeGroup.add(lightTheme);
        themeGroup.add(darkTheme);

        viewMenu.add(toggleGridItem);
        viewMenu.addSeparator();
        viewMenu.add(lightTheme);
        viewMenu.add(darkTheme);

        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        frame.setJMenuBar(menuBar);

        // --- Toolbar ---
        JToolBar toolBar = new JToolBar();
        JButton btnAddRow = new JButton("Add Data Row");
        JButton btnDialog = new JButton("Show Dialog");
        JButton btnWorker = new JButton("Run SwingWorker");
        toolBar.add(btnAddRow);
        toolBar.add(btnDialog);
        toolBar.addSeparator();
        toolBar.add(btnWorker);

        // --- Main Tabs ---
        JTabbedPane tabbedPane = new JTabbedPane();

        // 1. Controls Tab
        JPanel controlsPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        controlsPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        controlsPanel.add(new JLabel("Username:"));
        JTextField txtUser = new JTextField("Alex_Developer");
        controlsPanel.add(txtUser);

        controlsPanel.add(new JLabel("Password:"));
        JPasswordField txtPass = new JPasswordField("SecretPass123");
        controlsPanel.add(txtPass);

        controlsPanel.add(new JLabel("Options:"));
        JPanel optPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JCheckBox chkRemember = new JCheckBox("Remember Me", true);
        JRadioButton rb1 = new JRadioButton("Option A", true);
        JRadioButton rb2 = new JRadioButton("Option B");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rb1);
        bg.add(rb2);
        optPanel.add(chkRemember);
        optPanel.add(rb1);
        optPanel.add(rb2);
        controlsPanel.add(optPanel);

        controlsPanel.add(new JLabel("Drop-down Choice:"));
        JComboBox<String> combo = new JComboBox<>(new String[]{"Development", "Staging", "Production"});
        controlsPanel.add(combo);

        controlsPanel.add(new JLabel("Slider & Spinner:"));
        JPanel numPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JSlider slider = new JSlider(0, 100, 45);
        JSpinner spinner = new JSpinner(new SpinnerNumberModel(45, 0, 100, 1));
        slider.addChangeListener(e -> spinner.setValue(slider.getValue()));
        numPanel.add(slider);
        numPanel.add(spinner);
        controlsPanel.add(numPanel);

        controlsPanel.add(new JLabel("Progress Bar:"));
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(45);
        controlsPanel.add(progressBar);

        tabbedPane.addTab("Standard Controls", controlsPanel);

        // 2. Table Tab with Custom Renderers
        String[] columns = {"ID", "Module", "Health", "Progress", "Active", "Rating"};
        Object[][] data = {
                {"MOD-001", "Core Bridge", "Ready", 100, true, 5},
                {"MOD-002", "Event Dispatcher", "Active", 85, true, 4},
                {"MOD-003", "Custom Graphics2D", "Ready", 95, true, 5},
                {"MOD-004", "Swing Layouts", "Ready", 90, true, 4},
                {"MOD-005", "Custom Renderers", "Testing", 75, true, 5},
                {"MOD-006", "Legacy Migration", "Pending", 30, false, 3}
        };
        DefaultTableModel tableModel = new DefaultTableModel(data, columns) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return switch (columnIndex) {
                    case 3 -> Integer.class;
                    case 4 -> Boolean.class;
                    case 5 -> Integer.class;
                    default -> String.class;
                };
            }
        };

        JTable table = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (!isRowSelected(row) && column != 2) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
                }
                return c;
            }
        };
        table.setRowHeight(28);

        // Custom Status Badge Renderer
        table.getColumn("Health").setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(SwingConstants.CENTER);
                setFont(new Font("Dialog", Font.BOLD, 11));
                String status = value != null ? value.toString() : "";
                if ("Ready".equalsIgnoreCase(status)) {
                    setBackground(new Color(46, 204, 113));
                    setForeground(Color.WHITE);
                } else if ("Active".equalsIgnoreCase(status) || "Testing".equalsIgnoreCase(status)) {
                    setBackground(new Color(52, 152, 219));
                    setForeground(Color.WHITE);
                } else {
                    setBackground(new Color(243, 156, 18));
                    setForeground(Color.WHITE);
                }
                setToolTipText("Module status: " + status);
                return this;
            }
        });

        // Custom JProgressBar Renderer
        class ProgressCellRenderer extends JProgressBar implements TableCellRenderer {
            public ProgressCellRenderer() {
                super(0, 100);
                setStringPainted(true);
            }
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                int p = (value instanceof Number n) ? n.intValue() : 0;
                setValue(p);
                setString(p + "%");
                return this;
            }
        }
        table.getColumn("Progress").setCellRenderer(new ProgressCellRenderer());

        // Custom Star Rating Component Renderer with paintComponent
        class StarRatingRenderer extends JComponent implements TableCellRenderer {
            private int rating = 0;
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                this.rating = (value instanceof Number n) ? n.intValue() : 0;
                return this;
            }
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                for (int i = 0; i < 5; i++) {
                    g2.setColor(i < rating ? new Color(241, 196, 15) : new Color(220, 220, 220));
                    g2.fillOval(i * 16 + 6, 6, 12, 12);
                }
            }
        }
        table.getColumn("Rating").setCellRenderer(new StarRatingRenderer());

        JScrollPane scrollTable = new JScrollPane(table);
        tabbedPane.addTab("JTable & Custom Renderers", scrollTable);

        btnAddRow.addActionListener(e -> {
            int nextId = tableModel.getRowCount() + 1;
            tableModel.addRow(new Object[]{"MOD-00" + nextId, "Dynamic Row #" + nextId, "Testing", 60, true, 4});
        });

        // 3. Tree Tab
        DefaultMutableTreeNode rootNode = new DefaultMutableTreeNode("SwingFx Root Workspace");
        DefaultMutableTreeNode swingNode = new DefaultMutableTreeNode("swingfx.swing");
        swingNode.add(new DefaultMutableTreeNode("JButton"));
        swingNode.add(new DefaultMutableTreeNode("JTextField"));
        swingNode.add(new DefaultMutableTreeNode("JTable"));
        swingNode.add(new DefaultMutableTreeNode("JTree"));
        DefaultMutableTreeNode awtNode = new DefaultMutableTreeNode("swingfx.awt");
        awtNode.add(new DefaultMutableTreeNode("Component"));
        awtNode.add(new DefaultMutableTreeNode("Container"));
        awtNode.add(new DefaultMutableTreeNode("Graphics2D"));
        awtNode.add(new DefaultMutableTreeNode("Color / Font"));
        rootNode.add(swingNode);
        rootNode.add(awtNode);

        JTree tree = new JTree(new DefaultTreeModel(rootNode));
        JScrollPane scrollTree = new JScrollPane(tree);
        tabbedPane.addTab("JTree Hierarchy", scrollTree);

        // 4. Custom Graphics2D Painting Canvas Tab
        JPanel customPaintPanel = new JPanel() {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                // Background gradient / rectangle
                g2.setColor(new Color(245, 247, 250));
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Antialiasing and shapes
                g2.setColor(new Color(41, 128, 185));
                g2.setStroke(new BasicStroke(3.0f));
                g2.drawRoundRect(30, 30, 200, 120, 20, 20);

                g2.setColor(new Color(52, 152, 219, 180));
                g2.fillRoundRect(30, 30, 200, 120, 20, 20);

                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 16));
                g2.drawString("JavaFX Graphics2D", 50, 95);

                // Polygons and Lines
                g2.setColor(new Color(231, 76, 60));
                g2.fillOval(280, 40, 100, 100);

                g2.setColor(new Color(46, 204, 113));
                g2.setStroke(new BasicStroke(4.0f));
                g2.drawLine(430, 40, 530, 140);
                g2.drawLine(530, 40, 430, 140);

                g2.setColor(Color.DARK_GRAY);
                g2.setFont(new Font("Monospaced", Font.PLAIN, 14));
                g2.drawString("Native custom painting bridge via swingfx.core.FxGraphics2D", 30, 200);
            }
        };
        customPaintPanel.setPreferredSize(new Dimension(600, 300));
        tabbedPane.addTab("Custom Graphics2D Painting", customPaintPanel);

        // --- Dialog Actions ---
        btnDialog.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(frame, "Are you enjoying the seamless SwingFx replacement?",
                    "Confirmation", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(frame, "Great! 100% Swing compatibility achieved.");
            }
        });

        // --- SwingWorker Execution ---
        btnWorker.addActionListener(e -> {
            btnWorker.setEnabled(false);
            SwingWorker<Void, Integer> worker = new SwingWorker<>() {
                @Override
                protected Void doInBackground() throws Exception {
                    for (int p = 0; p <= 100; p += 10) {
                        Thread.sleep(100);
                        publish(p);
                    }
                    return null;
                }

                @Override
                protected void process(java.util.List<Integer> chunks) {
                    int last = chunks.get(chunks.size() - 1);
                    progressBar.setValue(last);
                }

                @Override
                protected void done() {
                    btnWorker.setEnabled(true);
                    JOptionPane.showMessageDialog(frame, "Background SwingWorker task completed!");
                }
            };
            worker.execute();
        });

        // Assemble Content Pane
        JPanel content = new JPanel(new BorderLayout());
        content.add(toolBar, BorderLayout.NORTH);
        content.add(tabbedPane, BorderLayout.CENTER);

        frame.setContentPane(content);
        frame.setLocationRelativeTo(null);
        return frame;
    }
}
