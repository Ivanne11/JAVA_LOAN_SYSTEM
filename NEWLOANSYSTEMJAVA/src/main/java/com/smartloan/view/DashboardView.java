package com.smartloan.view;

import com.formdev.flatlaf.FlatDarkLaf;
import com.smartloan.controller.DashboardController;
import com.smartloan.model.Transaction;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * DashboardView - Main dashboard with sidebar navigation and analytics.
 */
public class DashboardView extends JFrame {
    private static final long serialVersionUID = 1L;

    public static final String MENU_DASHBOARD = "Dashboard";
    public static final String MENU_BORROWERS = "Borrowers";
    public static final String MENU_LOANS = "Loans";
    public static final String MENU_TRANSACTIONS = "Transactions";
    public static final String MENU_ANALYTICS = "Analytics";
    public static final String MENU_SETTINGS = "Settings";
    public static final String MENU_LOGOUT = "Logout";

    private static final Color BG = new Color(11, 18, 32);
    private static final Color SURFACE = new Color(17, 25, 40);
    private static final Color SURFACE_2 = new Color(24, 34, 52);
    private static final Color BORDER = new Color(45, 59, 82);
    private static final Color TEXT = new Color(229, 236, 246);
    private static final Color MUTED = new Color(148, 163, 184);
    private static final Color ACCENT = new Color(45, 212, 191);
    private static final Color BLUE = new Color(96, 165, 250);
    private static final Color GREEN = new Color(74, 222, 128);
    private static final Color ORANGE = new Color(251, 191, 36);
    private static final Color RED = new Color(248, 113, 113);

    private final DecimalFormat moneyFormat = new DecimalFormat("$#,##0.00");
    private transient DashboardController controller;
    private transient User currentUser;
    private JPanel bodyPanel;
    private JLabel titleLabel;

    @SuppressWarnings("this-escape")
    public DashboardView() {
        initializeUI();
    }

    @SuppressWarnings("this-escape")
    public DashboardView(DashboardController controller, User currentUser) {
        this.controller = controller;
        this.currentUser = currentUser;
        initializeUI();
    }

    private void initializeUI() {
        FlatDarkLaf.setup();
        UIManager.put("Button.arc", 8);
        UIManager.put("Component.arc", 8);

        setTitle("Smart Loan - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1100, 720));
        setSize(1280, 820);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        add(createSidebar(), BorderLayout.WEST);
        add(createContentShell(), BorderLayout.CENTER);
        showDashboard();
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBackground(new Color(8, 13, 24));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER));

        JLabel logoLabel = new JLabel("Smart Loan");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logoLabel.setForeground(TEXT);
        logoLabel.setBorder(new EmptyBorder(26, 24, 16, 24));
        sidebar.add(logoLabel, BorderLayout.NORTH);

        JPanel navPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        navPanel.setOpaque(false);
        navPanel.setBorder(new EmptyBorder(10, 14, 10, 14));

        String[] menuItems = {MENU_DASHBOARD, MENU_BORROWERS, MENU_LOANS, MENU_TRANSACTIONS,
                MENU_ANALYTICS, MENU_SETTINGS, MENU_LOGOUT};
        for (String item : menuItems) {
            JButton navButton = createNavButton(item);
            navButton.addActionListener(e -> handleNavigation(item));
            navPanel.add(navButton);
        }
        sidebar.add(navPanel, BorderLayout.CENTER);

        JLabel userLabel = new JLabel("Signed in: " + (currentUser != null ? currentUser.getUsername() : "Admin"));
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        userLabel.setForeground(MUTED);
        userLabel.setBorder(new EmptyBorder(12, 20, 24, 20));
        sidebar.add(userLabel, BorderLayout.SOUTH);

        return sidebar;
    }

    private JButton createNavButton(String text) {
        JButton button = new JButton(text);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(TEXT);
        button.setBackground(SURFACE);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                new EmptyBorder(12, 14, 12, 14)
        ));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JPanel createContentShell() {
        JPanel shell = new JPanel(new BorderLayout());
        shell.setBackground(BG);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG);
        header.setBorder(new EmptyBorder(24, 28, 14, 28));

        titleLabel = new JLabel(MENU_DASHBOARD);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titleLabel.setForeground(TEXT);
        header.add(titleLabel, BorderLayout.WEST);

        JLabel dateLabel = new JLabel(java.time.LocalDate.now().toString());
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateLabel.setForeground(MUTED);
        header.add(dateLabel, BorderLayout.EAST);

        bodyPanel = new JPanel(new BorderLayout());
        bodyPanel.setBackground(BG);
        bodyPanel.setBorder(new EmptyBorder(0, 28, 28, 28));

        shell.add(header, BorderLayout.NORTH);
        shell.add(bodyPanel, BorderLayout.CENTER);
        return shell;
    }

    private void setBody(String title, JComponent component) {
        titleLabel.setText(title);
        bodyPanel.removeAll();
        bodyPanel.add(component, BorderLayout.CENTER);
        bodyPanel.revalidate();
        bodyPanel.repaint();
    }

    private void showDashboard() {
        JPanel page = new JPanel(new BorderLayout(16, 16));
        page.setBackground(BG);
        page.add(createStatisticsPanel(), BorderLayout.NORTH);
        page.add(createChartsPanel(), BorderLayout.CENTER);
        setBody(MENU_DASHBOARD, page);
    }

    private JPanel createStatisticsPanel() {
        Map<String, Object> stats = getStatsSafely();
        JPanel panel = new JPanel(new GridLayout(1, 4, 14, 0));
        panel.setOpaque(false);

        panel.add(createStatCard("Total Borrowers", String.valueOf(stats.getOrDefault("totalBorrowers", 0)), BLUE));
        panel.add(createStatCard("Active Loans", String.valueOf(stats.getOrDefault("activeLoans", 0)), GREEN));
        panel.add(createStatCard("Total Revenue", moneyFormat.format(asDouble(stats.get("totalRevenue"))), ORANGE));
        panel.add(createStatCard("Default Rate", String.format("%.2f%%", controller != null ? controller.getDefaultRate() : 0.0), RED));

        return panel;
    }

    private Map<String, Object> getStatsSafely() {
        try {
            return controller != null ? controller.getDashboardStatistics() : Map.of();
        } catch (Exception e) {
            return Map.of();
        }
    }

    private double asDouble(Object value) {
        return value instanceof Number number ? number.doubleValue() : 0.0;
    }

    private JPanel createStatCard(String title, String value, Color accent) {
        JPanel card = createCard(new BorderLayout());
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        titleLabel.setForeground(MUTED);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        valueLabel.setForeground(accent);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private JPanel createChartsPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 16, 0));
        panel.setOpaque(false);
        panel.add(createPiePanel("Loan Type Distribution", getLoanTypeDataset(), new Color[]{BLUE, GREEN, ORANGE}));
        panel.add(createPiePanel("Risk Level Distribution", getRiskDataset(), new Color[]{GREEN, ORANGE, RED}));
        return panel;
    }

    private DefaultPieDataset<String> getLoanTypeDataset() {
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        Map<String, Integer> values = controller != null ? controller.getLoanTypeDistribution() : Map.of();
        dataset.setValue("Personal Loan", values.getOrDefault("Personal Loan", 0));
        dataset.setValue("Business Loan", values.getOrDefault("Business Loan", 0));
        dataset.setValue("Home Loan", values.getOrDefault("Home Loan", 0));
        return dataset;
    }

    private DefaultPieDataset<String> getRiskDataset() {
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        Map<String, Integer> values = controller != null ? controller.getRiskLevelDistribution() : Map.of();
        dataset.setValue("Low", values.getOrDefault("Low", 0));
        dataset.setValue("Medium", values.getOrDefault("Medium", 0));
        dataset.setValue("High", values.getOrDefault("High", 0));
        return dataset;
    }

    @SuppressWarnings("unchecked")
    private JPanel createPiePanel(String title, DefaultPieDataset<String> dataset, Color[] colors) {
        JPanel panel = createCard(new BorderLayout());
        panel.add(createPanelTitle(title), BorderLayout.NORTH);

        JFreeChart chart = ChartFactory.createPieChart("", dataset, true, true, false);
        chart.setBackgroundPaint(SURFACE);
        chart.getLegend().setBackgroundPaint(SURFACE);
        chart.getLegend().setItemPaint(TEXT);
        PiePlot<String> plot = (PiePlot<String>) chart.getPlot();
        plot.setBackgroundPaint(SURFACE);
        plot.setOutlineVisible(false);
        plot.setLabelPaint(TEXT);
        plot.setLabelBackgroundPaint(SURFACE_2);
        int i = 0;
        for (Comparable<String> key : dataset.getKeys()) {
            plot.setSectionPaint(key, colors[i % colors.length]);
            i++;
        }

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setOpaque(false);
        panel.add(chartPanel, BorderLayout.CENTER);
        return panel;
    }

    private void showTransactions() {
        JPanel page = createCard(new BorderLayout());
        page.add(createPanelTitle("Recent Transactions"), BorderLayout.NORTH);

        String[] columns = {"ID", "Loan ID", "Type", "Amount", "Date", "Description"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        List<Transaction> transactions = controller != null ? controller.getAllTransactions() : List.of();
        for (Transaction transaction : transactions) {
            model.addRow(new Object[]{
                    transaction.getTransactionId(),
                    transaction.getLoanId(),
                    transaction.getTransactionType(),
                    moneyFormat.format(transaction.getAmount()),
                    transaction.getTransactionDate().format(formatter),
                    transaction.getDescription()
            });
        }

        JTable table = new JTable(model);
        table.setRowHeight(34);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(TEXT);
        table.setBackground(SURFACE);
        table.setGridColor(BORDER);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setForeground(TEXT);
        table.getTableHeader().setBackground(SURFACE_2);
        table.setDefaultRenderer(Object.class, createTableRenderer());

        page.add(new JScrollPane(table), BorderLayout.CENTER);
        setBody(MENU_TRANSACTIONS, page);
    }

    private DefaultTableCellRenderer createTableRenderer() {
        return new DefaultTableCellRenderer() {
            private static final long serialVersionUID = 1L;

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                component.setForeground(TEXT);
                component.setBackground(isSelected ? new Color(15, 118, 110) : (row % 2 == 0 ? SURFACE : SURFACE_2));
                setBorder(new EmptyBorder(0, 10, 0, 10));
                return component;
            }
        };
    }

    private void showAnalytics() {
        JPanel page = new JPanel(new GridLayout(2, 2, 16, 16));
        page.setOpaque(false);
        page.add(createPiePanel("Loan Status", getStatusDataset(), new Color[]{GREEN, BLUE, RED, ORANGE}));
        page.add(createLinePanel("Monthly Revenue", getMonthlyRevenueDataset()));
        page.add(createPiePanel("Loan Types", getLoanTypeDataset(), new Color[]{BLUE, GREEN, ORANGE}));
        page.add(createPiePanel("Borrower Risk", getRiskDataset(), new Color[]{GREEN, ORANGE, RED}));
        setBody(MENU_ANALYTICS, page);
    }

    private DefaultPieDataset<String> getStatusDataset() {
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        Map<String, Integer> values = controller != null ? controller.getLoanStatusDistribution() : Map.of();
        for (String status : List.of("Active", "Paid Off", "Defaulted", "Late")) {
            dataset.setValue(status, values.getOrDefault(status, 0));
        }
        return dataset;
    }

    private DefaultCategoryDataset getMonthlyRevenueDataset() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Map<String, Double> values = controller != null ? controller.getMonthlyRevenue() : Map.of();
        for (Map.Entry<String, Double> entry : values.entrySet()) {
            dataset.addValue(entry.getValue(), "Revenue", entry.getKey());
        }
        return dataset;
    }

    private JPanel createLinePanel(String title, DefaultCategoryDataset dataset) {
        JPanel panel = createCard(new BorderLayout());
        panel.add(createPanelTitle(title), BorderLayout.NORTH);

        JFreeChart chart = ChartFactory.createLineChart("", "Month", "Revenue", dataset);
        chart.setBackgroundPaint(SURFACE);
        chart.getLegend().setBackgroundPaint(SURFACE);
        chart.getLegend().setItemPaint(TEXT);
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(SURFACE);
        plot.setRangeGridlinePaint(BORDER);
        plot.setDomainGridlinePaint(BORDER);

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setOpaque(false);
        panel.add(chartPanel, BorderLayout.CENTER);
        return panel;
    }

    private void showSettings() {
        JPanel page = createCard(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;

        page.add(createPanelTitle("System Settings"), gbc);
        gbc.gridy++;
        page.add(createInfoRow("Theme", "Dark mode is the default visual style for the dashboard."), gbc);
        gbc.gridy++;
        page.add(createInfoRow("Database", "Uses src/main/resources/config.properties for MySQL connection settings."), gbc);
        gbc.gridy++;
        page.add(createInfoRow("Default users", "admin, manager, and officer use password admin123 when seeded from schema.sql."), gbc);
        gbc.gridy++;

        JButton refreshButton = createActionButton("Refresh Dashboard Data");
        refreshButton.addActionListener(e -> showDashboard());
        page.add(refreshButton, gbc);

        setBody(MENU_SETTINGS, page);
    }

    private JPanel createInfoRow(String label, String value) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);
        JLabel labelView = new JLabel(label);
        labelView.setForeground(ACCENT);
        labelView.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JLabel valueView = new JLabel(value);
        valueView.setForeground(TEXT);
        valueView.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        row.add(labelView, BorderLayout.WEST);
        row.add(valueView, BorderLayout.CENTER);
        return row;
    }

    private JButton createActionButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(new Color(3, 7, 18));
        button.setBackground(ACCENT);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 14, 10, 14));
        return button;
    }

    private JPanel createCard(LayoutManager layout) {
        JPanel card = new JPanel(layout);
        card.setBackground(SURFACE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                new EmptyBorder(18, 18, 18, 18)
        ));
        return card;
    }

    private JLabel createPanelTitle(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(TEXT);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setBorder(new EmptyBorder(0, 0, 14, 0));
        return label;
    }

    private void handleNavigation(String menuItem) {
        if (controller != null) {
            controller.handleNavigation(menuItem);
        }

        switch (menuItem) {
            case MENU_DASHBOARD -> showDashboard();
            case MENU_TRANSACTIONS -> showTransactions();
            case MENU_ANALYTICS -> showAnalytics();
            case MENU_SETTINGS -> showSettings();
            case MENU_LOGOUT -> {
                dispose();
                if (controller != null) {
                    controller.handleLogout();
                }
            }
            default -> {
            }
        }
    }

    public void setController(DashboardController controller) {
        this.controller = controller;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public static class User {
        private final String username;

        public User(String username) {
            this.username = username;
        }

        public String getUsername() {
            return username;
        }
    }
}
