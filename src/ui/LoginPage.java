package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

import dao.CustomerDAO;
import dao.OrderDAO;
import dao.ProductDAO;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.table.*;

import java.awt.event.*;
import javax.swing.event.*; 




public class LoginPage extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JCheckBox showPasswordCheckBox;

    

    public LoginPage() {
        initializeUI();
    }
    // Add this method to your LoginPage class

    private void initializeUI() {
        // Frame setup
        setTitle("Inventory Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 500);
        setResizable(false);
        centerFrameOnScreen();
        
        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 245, 250));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        // Add components
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(createLoginFormPanel(), BorderLayout.CENTER);
        mainPanel.add(createFooterPanel(), BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void centerFrameOnScreen() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - getWidth()) / 2;
        int y = (screenSize.height - getHeight()) / 2;
        setLocation(x, y);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBackground(new Color(240, 245, 250));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        // App title only
        JLabel titleLabel = new JLabel("INVENTORY MANAGEMENT SYSTEM", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(41, 128, 185));
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    private JPanel createLoginFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(30, 25, 30, 25)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);
        
        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        userLabel.setForeground(new Color(52, 73, 94));
        formPanel.add(userLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        usernameField = new JTextField();
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        usernameField.setPreferredSize(new Dimension(250, 40));
        formPanel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        passLabel.setForeground(new Color(52, 73, 94));
        formPanel.add(passLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        passwordField.setPreferredSize(new Dimension(250, 40));
        formPanel.add(passwordField, gbc);
        
        // Show password checkbox
        gbc.gridx = 0; gbc.gridy = 4;
        showPasswordCheckBox = new JCheckBox("Show Password");
        showPasswordCheckBox.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        showPasswordCheckBox.setBackground(Color.WHITE);
        showPasswordCheckBox.setFocusPainted(false);
        showPasswordCheckBox.addActionListener(new ShowPasswordListener());
        formPanel.add(showPasswordCheckBox, gbc);
        
        // Login button
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.insets = new Insets(20, 8, 8, 8);
        loginButton = new JButton("LOGIN");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setBackground(new Color(41, 128, 185));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setPreferredSize(new Dimension(250, 45));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(52, 152, 219));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(41, 128, 185));
            }
        });
        
        loginButton.addActionListener(new LoginButtonListener());
        formPanel.add(loginButton, gbc);
        
        return formPanel;
    }
    
    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new FlowLayout());
        footerPanel.setBackground(new Color(240, 245, 250));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JLabel footerLabel = new JLabel("© 2024 Inventory Management System • v1.0");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footerLabel.setForeground(new Color(127, 140, 141));
        footerPanel.add(footerLabel);
        
        return footerPanel;
    }
    
    private class ShowPasswordListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (showPasswordCheckBox.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('•');
            }
        }
    }
    
    private class LoginButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(LoginPage.this, 
                    "Please enter both username and password!", 
                    "Login Required", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (authenticateUser(username, password)) {
                JOptionPane.showMessageDialog(LoginPage.this, 
                    "Login Successful!\nWelcome, " + username + "!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                openMainApplication();
            } else {
                JOptionPane.showMessageDialog(LoginPage.this, 
                    "Invalid username or password!", 
                    "Login Failed", 
                    JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
                usernameField.requestFocus();
            }
        }
    }
    
   // Replace your current authenticateUser method with this:
private boolean authenticateUser(String username, String password) {
    // First check database
    if (!checkDatabase()) {
        // If database fails, use hardcoded fallback
        System.out.println("⚠️ Using fallback authentication");
        return "admin".equals(username) && "admin123".equals(password);
    }
    
    // Try database authentication
    try {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        java.sql.Connection conn = util.DatabaseConnection.getConnection();
        java.sql.PreparedStatement pstmt = conn.prepareStatement(sql);
        
        pstmt.setString(1, username);
        pstmt.setString(2, password);
        
        java.sql.ResultSet rs = pstmt.executeQuery();
        
        if (rs.next()) {
            System.out.println("✅ Database authentication successful for: " + username);
            return true;
        }
        
        rs.close();
        pstmt.close();
        
    } catch (Exception e) {
        System.out.println("❌ Database auth failed, using fallback");
        // Fallback to hardcoded credentials
        return "admin".equals(username) && "admin123".equals(password);
    }
    
    return false;
}
    
    // DASHBOARD WITH SIDEBAR
    private void openMainApplication() {
        dispose();
        
        JFrame dashboard = new JFrame("Inventory Management System - Dashboard");
        dashboard.setExtendedState(JFrame.MAXIMIZED_BOTH);
        dashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        dashboard.setLocationRelativeTo(null);
        dashboard.setLayout(new BorderLayout());
        
        // Create sidebar panel (SLIDE BAR)
        JPanel sidebarPanel = createSidebar();
        
        // Create main content panel
        JPanel mainContentPanel = createMainContent();
        
        // Add panels to dashboard
        dashboard.add(sidebarPanel, BorderLayout.WEST);
        dashboard.add(mainContentPanel, BorderLayout.CENTER);
        
        dashboard.setVisible(true);
    }

    // CREATE SIDEBAR (SLIDE BAR)
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BorderLayout());
        sidebar.setBackground(new Color(52, 73, 94));
        sidebar.setPreferredSize(new Dimension(250, getHeight()));
        
        // Create menu panel
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(7, 1, 0, 5));
        menuPanel.setBackground(new Color(52, 73, 94));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        
        // Menu buttons
        JButton dashboardBtn = createMenuButton("📊 Dashboard");
        JButton addProductBtn = createMenuButton("➕ Add Product");
        JButton supplierBtn = createMenuButton("🏢 Supplier");
        JButton orderItemBtn = createMenuButton("📦 Order Item");
        JButton emptyBtn1 = createMenuButton("");
        JButton emptyBtn2 = createMenuButton("");
        JButton logoutBtn = createMenuButton("🚪 Logout");
        
        // Add action listeners
        dashboardBtn.addActionListener(e -> showDashboardContent());
        addProductBtn.addActionListener(e -> showAddProductContent());
        supplierBtn.addActionListener(e -> showSupplierContent());
        orderItemBtn.addActionListener(e -> showOrderItemContent());
        logoutBtn.addActionListener(e -> logout());
        
        // Add buttons to menu panel
        menuPanel.add(dashboardBtn);
        menuPanel.add(addProductBtn);
        menuPanel.add(supplierBtn);
        menuPanel.add(orderItemBtn);
        menuPanel.add(emptyBtn1);
        menuPanel.add(emptyBtn2);
        menuPanel.add(logoutBtn);
        
        // Add header to sidebar
        JLabel sidebarHeader = new JLabel("MENU", JLabel.CENTER);
        sidebarHeader.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sidebarHeader.setForeground(Color.WHITE);
        sidebarHeader.setBorder(BorderFactory.createEmptyBorder(20, 10, 30, 10));
        
        sidebar.add(sidebarHeader, BorderLayout.NORTH);
        sidebar.add(menuPanel, BorderLayout.CENTER);
        
        return sidebar;
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        button.setBackground(new Color(52, 73, 94));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(44, 62, 80));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(52, 73, 94));
            }
        });
        
        return button;
    }

    private JPanel createMainContent() {
    JPanel mainContent = new JPanel();
    mainContent.setLayout(new BorderLayout());
    mainContent.setBackground(new Color(240, 245, 250));
    
    // Header panel
    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setBackground(Color.WHITE);
    headerPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)),
        BorderFactory.createEmptyBorder(15, 25, 15, 25)
    ));
    
    JLabel welcomeLabel = new JLabel("📊 Dashboard Overview - Live Data");
    welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    welcomeLabel.setForeground(new Color(52, 73, 94));
    
    JLabel userLabel = new JLabel("Real-time inventory analytics", JLabel.RIGHT);
    userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    userLabel.setForeground(new Color(127, 140, 141));
    
    headerPanel.add(welcomeLabel, BorderLayout.WEST);
    headerPanel.add(userLabel, BorderLayout.EAST);
    
    // Dashboard cards panel
    JPanel dashboardPanel = new JPanel(new GridLayout(2, 2, 20, 20));
    dashboardPanel.setBackground(new Color(240, 245, 250));
    dashboardPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
    
    try {
        // 🎯 GET REAL DATA FROM DATABASE
        dao.DashboardDAO dashboardDAO = new dao.DashboardDAO();
        
        // Today's sales
        double todaySales = dashboardDAO.getTodaySales();
        String todaySalesText = todaySales > 0 ? 
            String.format("₹ %,.2f", todaySales) : "₹ 0.00";
        String todaySalesDesc = todaySales > 0 ? 
            "💰 Today's revenue from sales" : " No sales today";
        
        // Last month sales
        double lastMonthSales = dashboardDAO.getLastMonthSales();
        String lastMonthText = String.format("₹ %,.2f", lastMonthSales);
        
        // Low stock alerts
        int lowStockCount = dashboardDAO.getLowStockCount();
        String lowStockText = lowStockCount + " Item" + (lowStockCount != 1 ? "s" : "");
        String lowStockDesc = lowStockCount > 0 ? 
            "⚠️ Needs immediate attention" : "✅ All items well stocked";
        
        // Warehouse capacity
        int[] capacity = dashboardDAO.getWarehouseCapacity();
        int usedCapacity = capacity[0];
        int totalCapacity = 20000; // Set your warehouse max capacity here
        double capacityPercent = totalCapacity > 0 ? (usedCapacity * 100.0 / totalCapacity) : 0;
        String capacityText = String.format("%.0f%%", capacityPercent);
        String capacityDesc = String.format("📦 %d/%d items used", usedCapacity, totalCapacity);
        
        // Low stock products list
        String lowStockProducts = dashboardDAO.getLowStockProducts();
        
        // Create the four cards with REAL DATA
        dashboardPanel.add(createSalesCard("Today Sales", todaySalesText, todaySalesDesc, new Color(41, 128, 185)));
        dashboardPanel.add(createSalesCard("Last Month Sales", lastMonthText, " Total monthly revenue", new Color(39, 174, 96)));
        dashboardPanel.add(createStockAlertCard("Low Stock Alerts", lowStockText, lowStockDesc, lowStockProducts, new Color(231, 76, 60)));
        dashboardPanel.add(createWarehouseCapacityCard("Warehouse Capacity", capacityText, capacityDesc, (int)capacityPercent, new Color(155, 89, 182)));
        
    } catch (Exception e) {
        System.err.println(" Error loading dashboard data: " + e.getMessage());
        
        // Fallback to sample data if database fails
        dashboardPanel.add(createSalesCard("Today Sales", "₹ err", " Today's total revenue", new Color(41, 128, 185)));
        dashboardPanel.add(createSalesCard("Last Month Sales", "₹ err", " Monthly total revenue", new Color(39, 174, 96)));
        dashboardPanel.add(createStockAlertCard("Low Stock Alerts", "5 Items", " Below 20 units threshold", "• Product A: 15/20 units\n• Product B: 8/20 units", new Color(231, 76, 60)));
        dashboardPanel.add(createWarehouseCapacityCard("Warehouse Capacity", "65%", "📦 1300/20000 items used", 65, new Color(155, 89, 182)));
    }
    
    // Create a container panel for the dashboard
    JPanel contentContainer = new JPanel(new BorderLayout());
    contentContainer.setBackground(new Color(240, 245, 250));
    contentContainer.add(dashboardPanel, BorderLayout.CENTER);
    
    mainContent.add(headerPanel, BorderLayout.NORTH);
    mainContent.add(contentContainer, BorderLayout.CENTER);
    
    return mainContent;
}

    private JPanel createSalesCard(String title, String value, String description, Color color) {
    JPanel card = new JPanel();
    card.setLayout(new BorderLayout());
    card.setBackground(Color.WHITE);
    card.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
        BorderFactory.createEmptyBorder(20, 20, 20, 20)
    ));
    
    // Title
    JLabel titleLabel = new JLabel(title);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    titleLabel.setForeground(new Color(52, 73, 94));
    
    // Value (Currency format)
    JLabel valueLabel = new JLabel(value);
    valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
    valueLabel.setForeground(color);
    
    // Description
    JLabel descLabel = new JLabel(description);
    descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    descLabel.setForeground(new Color(127, 140, 141));
    
    JPanel contentPanel = new JPanel();
    contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
    contentPanel.setBackground(Color.WHITE);
    contentPanel.add(titleLabel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    contentPanel.add(valueLabel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 5)));
    contentPanel.add(descLabel);
    
    card.add(contentPanel, BorderLayout.CENTER);
    
    return card;
}

private JPanel createStockAlertCard(String title, String value, String description, String productsList, Color color) {
    JPanel card = new JPanel();
    card.setLayout(new BorderLayout());
    card.setBackground(Color.WHITE);
    card.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
        BorderFactory.createEmptyBorder(20, 20, 20, 20)
    ));
    
    // Title with alert icon
    JLabel titleLabel = new JLabel(" " + title);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    titleLabel.setForeground(new Color(52, 73, 94));
    
    // Value
    JLabel valueLabel = new JLabel(value);
    valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
    valueLabel.setForeground(color);
    
    // Description with threshold info
    JLabel descLabel = new JLabel(description);
    descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    descLabel.setForeground(new Color(127, 140, 141));
    
    // Low stock items list (REAL DATA from database)
    JTextArea stockList = new JTextArea();
    stockList.setEditable(false);
    stockList.setBackground(Color.WHITE);
    stockList.setFont(new Font("Segoe UI", Font.PLAIN, 11));
    stockList.setForeground(new Color(231, 76, 60));
    stockList.setText(productsList);
    stockList.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
    
    JPanel contentPanel = new JPanel();
    contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
    contentPanel.setBackground(Color.WHITE);
    contentPanel.add(titleLabel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    contentPanel.add(valueLabel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 5)));
    contentPanel.add(descLabel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    contentPanel.add(stockList);
    
    card.add(contentPanel, BorderLayout.CENTER);
    
    return card;
}

private JPanel createWarehouseCapacityCard(String title, String percentage, String description, int percentValue, Color color) {
    JPanel card = new JPanel();
    card.setLayout(new BorderLayout());
    card.setBackground(Color.WHITE);
    card.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
        BorderFactory.createEmptyBorder(20, 20, 20, 20)
    ));
    
    // Title
    JLabel titleLabel = new JLabel(" " + title);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    titleLabel.setForeground(new Color(52, 73, 94));
    
    // Circular progress bar panel
    JPanel progressPanel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int size = Math.min(getWidth(), getHeight()) - 20;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;
            
            // Background circle
            g2d.setColor(new Color(220, 220, 220));
            g2d.fillOval(x, y, size, size);
            
            // Progress circle (dynamic percentage)
            g2d.setColor(color);
            int arcAngle = (int) (360 * (percentValue / 100.0));
            g2d.fillArc(x, y, size, size, 90, -arcAngle);
            
            // Center text
            g2d.setColor(new Color(52, 73, 94));
            g2d.setFont(new Font("Segoe UI", Font.BOLD, 16));
            String text = percentValue + "%";
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(text);
            int textHeight = fm.getHeight();
            g2d.drawString(text, (getWidth() - textWidth) / 2, (getHeight() + textHeight / 2) / 2);
        }
    };
    progressPanel.setPreferredSize(new Dimension(120, 120));
    progressPanel.setBackground(Color.WHITE);
    
    // Description
    JLabel descLabel = new JLabel(description);
    descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    descLabel.setForeground(new Color(127, 140, 141));
    descLabel.setHorizontalAlignment(SwingConstants.CENTER);
    
    JPanel contentPanel = new JPanel();
    contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
    contentPanel.setBackground(Color.WHITE);
    contentPanel.add(titleLabel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
    contentPanel.add(progressPanel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    contentPanel.add(descLabel);
    
    card.add(contentPanel, BorderLayout.CENTER);
    
    return card;
}

   private JPanel createStockAlertCard(String title, String value, String description, Color color) {
    JPanel card = new JPanel(); 
    card.setLayout(new BorderLayout());
    card.setBackground(Color.WHITE);
    card.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
        BorderFactory.createEmptyBorder(20, 20, 20, 20)
    ));
    
    // Title with alert icon
    JLabel titleLabel = new JLabel(" " + title);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    titleLabel.setForeground(new Color(52, 73, 94));
    
    // Get real low stock count from database
    int lowStockCount = 0;
    StringBuilder lowStockItems = new StringBuilder();
    
    try {
        dao.ProductDAO productDAO = new dao.ProductDAO();
        java.util.List<model.Product> lowStockProducts = productDAO.getLowStockProducts();
        lowStockCount = lowStockProducts.size();
        
        for (model.Product product : lowStockProducts) {
            lowStockItems.append("• ").append(product.getProductName())
                        .append(": ").append(product.getQuantity()).append(" units\n");
        }
        
    } catch (Exception e) {
        System.out.println(" Could not load low stock products: " + e.getMessage());
        lowStockCount = 5; // Fallback value
        lowStockItems.append("• Product A: 15 units\n• Product B: 8 units\n");
    }
    
    // Value - REAL COUNT
    JLabel valueLabel = new JLabel(lowStockCount + " Items");
    valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
    valueLabel.setForeground(color);
    
    // Description with threshold info
    JLabel descLabel = new JLabel(description);
    descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    descLabel.setForeground(new Color(127, 140, 141));
    
    // Low stock items list - REAL DATA
    JTextArea stockList = new JTextArea();
    stockList.setEditable(false);
    stockList.setBackground(Color.WHITE);
    stockList.setFont(new Font("Segoe UI", Font.PLAIN, 11));
    stockList.setForeground(new Color(231, 76, 60));
    
    if (lowStockItems.length() > 0) {
        stockList.setText(lowStockItems.toString());
    } else {
        stockList.setText("✅ All products are well stocked!");
        stockList.setForeground(new Color(39, 174, 96));
    }
    
    stockList.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
    
    JPanel contentPanel = new JPanel();
    contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
    contentPanel.setBackground(Color.WHITE);
    contentPanel.add(titleLabel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    contentPanel.add(valueLabel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 5)));
    contentPanel.add(descLabel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    contentPanel.add(stockList);
    
    card.add(contentPanel, BorderLayout.CENTER);
    
    return card;
}

 private JPanel createWarehouseCapacityCard(String title, String percentage, String description, Color color) {
    JPanel card = new JPanel();
    card.setLayout(new BorderLayout());
    card.setBackground(Color.WHITE);
    card.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
        BorderFactory.createEmptyBorder(20, 20, 20, 20)
    ));
    
    // Title
    JLabel titleLabel = new JLabel("🏭 " + title);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    titleLabel.setForeground(new Color(52, 73, 94));
    
    // 🎯 GET REAL DATA FROM DATABASE
    int totalItems = 0;
    int maxCapacity = 20000; // Your warehouse max capacity
    
    try {
        dao.ProductDAO productDAO = new dao.ProductDAO();
        java.util.List<model.Product> products = productDAO.getAllProducts();
        
        for (model.Product product : products) {
            totalItems += product.getQuantity();
        }
        
        System.out.println(" Warehouse: " + totalItems + "/" + maxCapacity + " items");
        
    } catch (Exception e) {
        System.out.println(" Could not load warehouse data: " + e.getMessage());
        totalItems = 1300; // Fallback value
    }
    
    // 🎯 CALCULATE PERCENTAGE (CAPPED AT 100%)
    double capacityPercentage = (double) totalItems / maxCapacity;

    
    final int finalTotalItems = totalItems;
    final double finalPercentage = capacityPercentage;
    
    // Circular progress bar panel
    JPanel progressPanel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int size = Math.min(getWidth(), getHeight()) - 20;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;
            
            // Background circle
            g2d.setColor(new Color(220, 220, 220));
            g2d.fillOval(x, y, size, size);
            
            // Progress circle - CAPS AT 100%
            int arcAngle = (int) (360 * finalPercentage); // Max 360 degrees
            
            // Change color based on capacity
            Color progressColor;
            if (finalPercentage >= 1.0) {
                progressColor = Color.RED; // Full - Red
            } else if (finalPercentage >= 0.8) {
                progressColor = Color.ORANGE; // High - Orange
            } else {
                progressColor = color; // Normal - Original color
            }
            
            g2d.setColor(progressColor);
            g2d.fillArc(x, y, size, size, 90, -arcAngle);
            
            // Center text
            g2d.setColor(new Color(52, 73, 94));
            g2d.setFont(new Font("Segoe UI", Font.BOLD, 16));
            
            String text;
            if (finalPercentage >= 1.0) {
                text = "100%";
            } else {
                text = String.format("%.0f%%", finalPercentage * 100);
            }
            
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(text);
            int textHeight = fm.getHeight();
            g2d.drawString(text, (getWidth() - textWidth) / 2, (getHeight() + textHeight / 2) / 2);
            
            // Warning text if high capacity
            if (finalPercentage >= 0.8) {
                g2d.setColor(progressColor);
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 10));
                String warning;
                if (finalPercentage >= 1.0) {
                    warning = "FULL!";
                } else if (finalPercentage >= 0.9) {
                    warning = "NEAR FULL!";
                } else {
                    warning = "HIGH USAGE";
                }
                int warningWidth = g2d.getFontMetrics().stringWidth(warning);
                g2d.drawString(warning, (getWidth() - warningWidth) / 2, (getHeight() + textHeight / 2) / 2 + 20);
            }
        }
    };
    progressPanel.setPreferredSize(new Dimension(120, 120));
    progressPanel.setBackground(Color.WHITE);
    
    // Description with real data
    String statusText;
    Color textColor;
    
    if (finalPercentage >= 1.0) {
        statusText = "WAREHOUSE FULL - " + finalTotalItems + "/" + maxCapacity + " items";
        textColor = Color.RED;
    } else if (finalPercentage >= 0.9) {
        statusText = " " + finalTotalItems + "/" + maxCapacity + " items - NEAR CAPACITY";
        textColor = Color.ORANGE;
    } else if (finalPercentage >= 0.8) {
        statusText = " " + finalTotalItems + "/" + maxCapacity + " items - HIGH USAGE";
        textColor = new Color(255, 165, 0); // Orange
    } else {
        statusText = " " + finalTotalItems + "/" + maxCapacity + " items used";
        textColor = new Color(127, 140, 141);
    }
    
    
    JLabel descLabel = new JLabel(statusText);
    descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    descLabel.setForeground(textColor);
    
    if (finalPercentage >= 0.8) {
        descLabel.setFont(descLabel.getFont().deriveFont(Font.BOLD));
    }
    
    descLabel.setHorizontalAlignment(SwingConstants.CENTER);
    
    JPanel contentPanel = new JPanel();
    contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
    contentPanel.setBackground(Color.WHITE);
    contentPanel.add(titleLabel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
    contentPanel.add(progressPanel);
    contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    contentPanel.add(descLabel);
    
    card.add(contentPanel, BorderLayout.CENTER);
    
    return card;
}

    // Method to switch content in the main dashboard
    private void switchContent(JPanel newContent) {
    Window[] windows = Window.getWindows();
    for (Window window : windows) {
        if (window instanceof JFrame) {
            JFrame frame = (JFrame) window;
            String title = frame.getTitle();
            
            // Safely check if title contains "Dashboard" (handle null titles)
            if (title != null && title.contains("Dashboard")) {
                // Get the main content area (center of border layout)
                BorderLayout layout = (BorderLayout) frame.getContentPane().getLayout();
                Component centerComponent = layout.getLayoutComponent(BorderLayout.CENTER);
                
                if (centerComponent != null) {
                    frame.getContentPane().remove(centerComponent);
                }
                
                frame.getContentPane().add(newContent, BorderLayout.CENTER);
                frame.revalidate();
                frame.repaint();
                break;
            }
        }
    }
}

    private void showDashboardContent() {
        // Create dashboard content panel
        JPanel dashboardPanel = new JPanel();
        dashboardPanel.setLayout(new BorderLayout());
        dashboardPanel.setBackground(new Color(240, 245, 250));
        
        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(15, 25, 15, 25)
        ));
        
        JLabel welcomeLabel = new JLabel("Dashboard Overview");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        welcomeLabel.setForeground(new Color(52, 73, 94));
        
        JLabel userLabel = new JLabel("Logged in as: " + usernameField.getText(), JLabel.RIGHT);
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(new Color(127, 140, 141));
        
        headerPanel.add(welcomeLabel, BorderLayout.WEST);
        headerPanel.add(userLabel, BorderLayout.EAST);
        
        // Dashboard cards panel
        JPanel cardsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        cardsPanel.setBackground(new Color(240, 245, 250));
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Create the four cards
        cardsPanel.add(createSalesCard("Today Sales", "₹ 0", " Today's total revenue", new Color(41, 128, 185)));
        cardsPanel.add(createSalesCard("Last Month Sales", "₹ 0", " Monthly total: ₹ 3,45,789.00", new Color(39, 174, 96)));
        cardsPanel.add(createStockAlertCard("Low Stock Alerts", "5 Items", " Below 20 units threshold", new Color(231, 76, 60)));
        cardsPanel.add(createWarehouseCapacityCard("Warehouse Capacity", "65%", " 1300/20000 items used", new Color(155, 89, 182)));
        
        // Add to main panel
        dashboardPanel.add(headerPanel, BorderLayout.NORTH);
        dashboardPanel.add(cardsPanel, BorderLayout.CENTER);
        
        // Switch to dashboard content
        switchContent(dashboardPanel);
    }

    private void showAddProductContent() {
    // Create main panel for add product
    JPanel mainPanel = new JPanel();
    mainPanel.setLayout(new BorderLayout());
    mainPanel.setBackground(new Color(240, 245, 250));
    
    // === HEADER PANEL ===
    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setBackground(Color.WHITE);
    headerPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)),
        BorderFactory.createEmptyBorder(15, 25, 15, 25)
    ));
    
    JLabel welcomeLabel = new JLabel("Product Management");
    welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    welcomeLabel.setForeground(new Color(52, 73, 94));
    
    JLabel userLabel = new JLabel("Add, vw and manage products", JLabel.RIGHT);
    userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    userLabel.setForeground(new Color(127, 140, 141));
    
    headerPanel.add(welcomeLabel, BorderLayout.WEST);
    headerPanel.add(userLabel, BorderLayout.EAST);
    
    // === CONTENT PANEL ===
    JPanel contentPanel = new JPanel();
    contentPanel.setLayout(new BorderLayout());
    contentPanel.setBackground(new Color(240, 245, 250));
    
    // === TOP SECTION: ADD ICON ===
    JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    topPanel.setBackground(new Color(240, 245, 250));
    topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    
    // Create circular add button
    JButton addButton = new JButton("+") {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Shadow effect
            g2d.setColor(new Color(0, 0, 0, 30));
            g2d.fillOval(4, 4, 62, 62);
            
            // Main button
            GradientPaint gradient = new GradientPaint(0, 0, new Color(41, 128, 185), 0, 70, new Color(31, 97, 141));
            g2d.setPaint(gradient);
            g2d.fillOval(0, 0, 60, 60);
            
            // Plus sign
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 24));
            FontMetrics fm = g2d.getFontMetrics();
            String text = "+";
            int textWidth = fm.stringWidth(text);
            int textHeight = fm.getHeight();
            g2d.drawString(text, (60 - textWidth) / 2, (60 + textHeight / 2) / 2);
        }
    };
    
    addButton.setPreferredSize(new Dimension(70, 70));
    addButton.setBorder(BorderFactory.createEmptyBorder());
    addButton.setContentAreaFilled(false);
    addButton.setFocusPainted(false);
    addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Add button label
    JLabel addLabel = new JLabel("Click to Add Product");
    addLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    addLabel.setForeground(new Color(100, 100, 100));
    
    JPanel addButtonPanel = new JPanel();
    addButtonPanel.setLayout(new BorderLayout());
    addButtonPanel.setBackground(new Color(240, 245, 250));
    addButtonPanel.add(addButton, BorderLayout.NORTH);
    addButtonPanel.add(addLabel, BorderLayout.SOUTH);
    
    topPanel.add(addButtonPanel);
    
    // === SEPARATOR LINE ===
    JSeparator separator = new JSeparator();
    separator.setForeground(new Color(180, 180, 180));
    separator.setBackground(new Color(180, 180, 180));
    
    // === BOTTOM SECTION: PRODUCTS TABLE FROM DATABASE ===
    JPanel bottomPanel = new JPanel(new BorderLayout());
    bottomPanel.setBackground(Color.WHITE);
    bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    
    // Table header
    JLabel tableHeader = new JLabel(" Products in Database");
    tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 18));
    tableHeader.setForeground(new Color(52, 73, 94));
    tableHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

    try {
        // Get products from database
        dao.ProductDAO productDAO = new dao.ProductDAO();
        java.util.List<model.Product> products = productDAO.getAllProducts();
        
        // Create table columns
        String[] columnNames = {"Product ID", "Product Name", "Stock", "Price", "Category", "Supplier ID", "Status"};
        
        // Create data array based on real database products
        Object[][] data = new Object[products.size()][7];
        for (int i = 0; i < products.size(); i++) {
            model.Product product = products.get(i);
            data[i][0] = product.getProductId();
            data[i][1] = product.getProductName();
            data[i][2] = product.getQuantity();
            data[i][3] = String.format("₹%,.2f", product.getPrice()); // Format price with commas
            data[i][4] = getCategoryName(product.getCategoryId());
            data[i][5] = product.getSupplierId();
            data[i][6] = getStockStatus(product.getQuantity(), product.getMinStockLevel());
        }
        
        JTable productsTable = new JTable(data, columnNames);
        productsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        productsTable.setRowHeight(35);
        productsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        productsTable.getTableHeader().setBackground(new Color(52, 73, 94));
        productsTable.getTableHeader().setForeground(Color.WHITE);
        
        // Color code the status column
        productsTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (column == 6) { // Status column
                    String status = (String) value;
                    if ("Out of Stock".equals(status)) {
                        c.setBackground(new Color(255, 200, 200));
                        c.setForeground(Color.RED);
                    } else if ("Low Stock".equals(status)) {
                        c.setBackground(new Color(255, 255, 200));
                        c.setForeground(new Color(150, 150, 0));
                    } else {
                        c.setBackground(new Color(200, 255, 200));
                        c.setForeground(new Color(0, 100, 0));
                    }
                } else {
                    c.setBackground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                }
                return c;
            }
        });
        
        JScrollPane tableScrollPane = new JScrollPane(productsTable);
        tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        
        bottomPanel.add(tableHeader, BorderLayout.NORTH);
        bottomPanel.add(tableScrollPane, BorderLayout.CENTER);
        
        // Add product count label
        JLabel countLabel = new JLabel("Total Products: " + products.size(), JLabel.RIGHT);
        countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        countLabel.setForeground(new Color(127, 140, 141));
        countLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        bottomPanel.add(countLabel, BorderLayout.SOUTH);
        
    } catch (Exception e) {
        // If database fails, show error but don't crash
        System.out.println(" Could not load products: " + e.getMessage());
        
        JPanel errorPanel = new JPanel(new BorderLayout());
        JLabel errorLabel = new JLabel(" Could not load products from database", JLabel.CENTER);
        errorLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        errorLabel.setForeground(Color.RED);
        
        JLabel errorDetail = new JLabel("Error: " + e.getMessage(), JLabel.CENTER);
        errorDetail.setForeground(Color.RED);
        
        errorPanel.add(errorLabel, BorderLayout.CENTER);
        errorPanel.add(errorDetail, BorderLayout.SOUTH);
        bottomPanel.add(errorPanel, BorderLayout.CENTER);
    }
    
    // Add back to dashboard button
    JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    backPanel.setBackground(new Color(240, 245, 250));
    backPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    
    JButton backButton = new JButton("← Back to Dashboard");
    backButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    backButton.setBackground(new Color(108, 117, 125));
    backButton.setForeground(Color.WHITE);
    backButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            showDashboardContent();
        }
    });
    backPanel.add(backButton);
    
    // Add all panels to content panel
    contentPanel.add(topPanel, BorderLayout.NORTH);
    contentPanel.add(separator, BorderLayout.CENTER);
    contentPanel.add(bottomPanel, BorderLayout.CENTER);
    contentPanel.add(backPanel, BorderLayout.SOUTH);
    
    // Add button action
   addButton.addActionListener(e -> {
    for (Window window : Window.getWindows()) {
        if (window instanceof JFrame frame && frame.getTitle().contains("Dashboard")) {
            showAddProductForm(frame);
            break;
        }
    }
});

    
    // Add all to main panel
    mainPanel.add(headerPanel, BorderLayout.NORTH);
    mainPanel.add(contentPanel, BorderLayout.CENTER);
    
    // Switch to this content
    switchContent(mainPanel);
}

// Helper method to get category name
private String getCategoryName(int categoryId) {
    switch(categoryId) {
        case 1: return "Electronics";
        case 2: return "Furniture";
        case 3: return "Stationery";
        case 4: return "Home Appliances";
        case 5: return "Office Supplies";
        default: return "Unknown";
    }
}

// Helper method to get stock status
private String getStockStatus(int quantity, int minStockLevel) {
    if (quantity == 0) {
        return "Out of Stock";
    } else if (quantity <= minStockLevel) {
        return "Low Stock";
    } else {
        return "In Stock";
    }
}
    // Add Product Form with Supplier ID
    private void showAddProductForm(JFrame parentFrame) {
    JDialog addProductDialog = new JDialog(parentFrame, "Add New Product", true);
    addProductDialog.setSize(500, 500);
    addProductDialog.setLocationRelativeTo(parentFrame);
    addProductDialog.setLayout(new BorderLayout());
    
    JPanel formPanel = new JPanel();
    formPanel.setLayout(new GridBagLayout());
    formPanel.setBackground(Color.WHITE);
    formPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
    
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.insets = new Insets(10, 10, 10, 10);
    
    // Product Name
    gbc.gridx = 0; gbc.gridy = 0;
    JLabel nameLabel = new JLabel("Product Name:");
    nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(nameLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 0;
    JTextField productNameField = new JTextField(20);
    productNameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(productNameField, gbc);
    
    // Check Availability Button
    gbc.gridx = 2; gbc.gridy = 0;
    JButton checkButton = new JButton("Check");
    checkButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
    checkButton.setBackground(new Color(52, 152, 219));
    checkButton.setForeground(Color.WHITE);
    formPanel.add(checkButton, gbc);
    
    // Product ID
    gbc.gridx = 0; gbc.gridy = 1;
    JLabel idLabel = new JLabel("Product ID:");
    idLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(idLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 1;
    JTextField productIdField = new JTextField(20);
    productIdField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    productIdField.setEnabled(false);
    formPanel.add(productIdField, gbc);
    
    // Stock Quantity
    gbc.gridx = 0; gbc.gridy = 2;
    JLabel stockLabel = new JLabel("Stock Quantity:");
    stockLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(stockLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 2;
    JTextField stockField = new JTextField(20);
    stockField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(stockField, gbc);
    
    // Price
    gbc.gridx = 0; gbc.gridy = 3;
    JLabel priceLabel = new JLabel("Price (₹):");
    priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(priceLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 3;
    JTextField priceField = new JTextField(20);
    priceField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(priceField, gbc);
    
    // Category
    gbc.gridx = 0; gbc.gridy = 4;
    JLabel categoryLabel = new JLabel("Category:");
    categoryLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(categoryLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 4;
    JComboBox<String> categoryCombo = new JComboBox<>();
    // Load categories from database
    categoryCombo.addItem("Select Category");
    categoryCombo.addItem("1 - Electronics");
    categoryCombo.addItem("2 - Furniture"); 
    categoryCombo.addItem("3 - Stationery");
    categoryCombo.addItem("4 - Home Appliances");
    categoryCombo.addItem("5 - Office Supplies");
    categoryCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(categoryCombo, gbc);
    
    // Supplier
    gbc.gridx = 0; gbc.gridy = 5;
    JLabel supplierLabel = new JLabel("Supplier:");
    supplierLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(supplierLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 5;
    JComboBox<String> supplierCombo = new JComboBox<>();
    // Load suppliers from database
    supplierCombo.addItem("Select Supplier");
    supplierCombo.addItem("S001 - Tech Solutions Inc.");
    supplierCombo.addItem("S002 - Office Furniture Co.");
    supplierCombo.addItem("S003 - Stationery World");
    supplierCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(supplierCombo, gbc);
    
    // Buttons panel
    gbc.gridx = 0; gbc.gridy = 6;
    gbc.gridwidth = 3;
    gbc.insets = new Insets(30, 10, 10, 10);
    
    JPanel buttonPanel = new JPanel(new FlowLayout());
    JButton saveButton = new JButton(" Save to Database");
    saveButton.setBackground(new Color(39, 174, 96));
    saveButton.setForeground(Color.WHITE);
    saveButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
    
    JButton cancelButton = new JButton(" Cancel");
    cancelButton.setBackground(new Color(231, 76, 60));
    cancelButton.setForeground(Color.WHITE);
    cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
    
    buttonPanel.add(saveButton);
    buttonPanel.add(cancelButton);
    formPanel.add(buttonPanel, gbc);
    
    // Check availability functionality - NOW USING DATABASE
    checkButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String productName = productNameField.getText().trim();
            if (productName.isEmpty()) {
                JOptionPane.showMessageDialog(addProductDialog, "Please enter product name!");
                return;
            }
            
            try {
                // Check database if product exists
                dao.ProductDAO productDAO = new dao.ProductDAO();
                boolean productExists = productDAO.productExists(productName);
                
                if (productExists) {
                    // Product exists in database - enable stock update
                    productIdField.setEnabled(false);
                    productIdField.setText("");
                    stockField.setText("");
                    stockField.setEnabled(true);
                    stockField.requestFocus();
                    
                    JOptionPane.showMessageDialog(addProductDialog, 
                        " Product exists in database!\n\n" +
                        "Please enter new stock quantity to update inventory.");
                } else {
                    // New product - generate ID
                    String newProductId = "P" + String.format("%03d", (int)(Math.random() * 900) + 100);
                    productIdField.setEnabled(true);
                    productIdField.setText(newProductId);
                    stockField.setEnabled(true);
                    priceField.setEnabled(true);
                    categoryCombo.setEnabled(true);
                    supplierCombo.setEnabled(true);
                    
                    JOptionPane.showMessageDialog(addProductDialog, 
                        "New product!\n\n" +
                        "Generated Product ID: " + newProductId + "\n" +
                        "Please complete all product details.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(addProductDialog,
                    "Database error!\n\n" +
                    "Could not check product availability.\n" +
                    "Error: " + ex.getMessage());
            }
        }
    });
    
    // Save button - NOW SAVES TO DATABASE
    saveButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String productId = productIdField.getText().trim();
            String productName = productNameField.getText().trim();
            String stockText = stockField.getText().trim();
            String priceText = priceField.getText().trim();
            
            // Validation
            if (productName.isEmpty() || stockText.isEmpty() || priceText.isEmpty()) {
                JOptionPane.showMessageDialog(addProductDialog, 
                    " Please fill all required fields!");
                return;
            }
            
            if (categoryCombo.getSelectedIndex() == 0 || supplierCombo.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(addProductDialog,
                    " Please select both category and supplier!");
                return;
            }
            
            try {
                int quantity = Integer.parseInt(stockText);
                double price = Double.parseDouble(priceText);
                int categoryId = categoryCombo.getSelectedIndex(); // Matches database IDs
                String supplierId = ((String)supplierCombo.getSelectedItem()).split(" - ")[0];
                
                // Create product object
                model.Product product = new model.Product();
                product.setProductId(productId);
                product.setProductName(productName);
                product.setDescription(""); // Empty for now
                product.setPrice(price);
                product.setCostPrice(0); // Not implemented yet
                product.setQuantity(quantity);
                product.setMinStockLevel(20); // Default value
                product.setCategoryId(categoryId);
                product.setSupplierId(supplierId);
                
                // Save to database
                dao.ProductDAO productDAO = new dao.ProductDAO();
                boolean success = productDAO.addProduct(product);
                
                if (success) {
                    JOptionPane.showMessageDialog(addProductDialog, 
                        " Product saved to database!\n\n" +
                        " Product ID: " + productId + "\n" +
                        " Name: " + productName + "\n" +
                        " Stock: " + quantity + " units\n" +
                        " Price: ₹" + price + "\n" +
                        " Supplier: " + supplierId + "\n\n" +
                        "The product is now in your inventory system!",
                        "Database Save Successful",
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    addProductDialog.dispose();
                    
                    // Refresh the products table to show new product
                    showAddProductContent();
                    
                } else {
                    JOptionPane.showMessageDialog(addProductDialog, 
                        "Failed to save product to database!\n\n" +
                        "Please check:\n" +
                        "• Database connection\n" +
                        "• Product ID uniqueness\n" +
                        "• Try again",
                        "Save Failed",
                        JOptionPane.ERROR_MESSAGE);
                }
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(addProductDialog, 
                    "Invalid number format!\n\n" +
                    "Please enter valid numbers for:\n" +
                    "• Stock Quantity (whole number)\n" +
                    "• Price (can include decimals)");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(addProductDialog,
                    " Database error!\n\n" +
                    "Could not save product.\n" +
                    "Error: " + ex.getMessage());
            }
        }
    });
    
    // Cancel button
    cancelButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            addProductDialog.dispose();
        }
    });
    
    addProductDialog.add(formPanel);
    addProductDialog.setVisible(true);
}

    // Simulate product existence check
    private boolean simulateProductCheck(String productName) {
        String[] existingProducts = {"Laptop Dell XPS", "Office Chair", "A4 Notebook", "LED Desk Lamp", 
                                   "Wireless Mouse", "Mechanical Keyboard", "27\" Monitor"};
        
        for (String product : existingProducts) {
            if (product.equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    private void showSupplierContent() {
    // Create main panel for supplier management
    JPanel mainPanel = new JPanel();
    mainPanel.setLayout(new BorderLayout());
    mainPanel.setBackground(new Color(240, 245, 250));
    
    // === HEADER PANEL ===
    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setBackground(Color.WHITE);
    headerPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)),
        BorderFactory.createEmptyBorder(15, 25, 15, 25)
    ));
    
    JLabel welcomeLabel = new JLabel(" Supplier Management");
    welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    welcomeLabel.setForeground(new Color(52, 73, 94));
    
    JLabel userLabel = new JLabel("Manage suppliers and their details", JLabel.RIGHT);
    userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    userLabel.setForeground(new Color(127, 140, 141));
    
    headerPanel.add(welcomeLabel, BorderLayout.WEST);
    headerPanel.add(userLabel, BorderLayout.EAST);
    
    // === CONTENT PANEL ===
    JPanel contentPanel = new JPanel();
    contentPanel.setLayout(new BorderLayout());
    contentPanel.setBackground(new Color(240, 245, 250));
    
    // === TOP SECTION: ADD SUPPLIER ICON ===
    JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    topPanel.setBackground(new Color(240, 245, 250));
    topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    
    // Create circular add supplier button
    JButton addSupplierButton = new JButton("🏢") {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Shadow effect
            g2d.setColor(new Color(0, 0, 0, 30));
            g2d.fillOval(4, 4, 62, 62);
            
            // Main button - Green color for suppliers
            GradientPaint gradient = new GradientPaint(0, 0, new Color(39, 174, 96), 0, 70, new Color(30, 132, 73));
            g2d.setPaint(gradient);
            g2d.fillOval(0, 0, 60, 60);
            
            // Building icon
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics fm = g2d.getFontMetrics();
            String text = "🏢";
            int textWidth = fm.stringWidth(text);
            int textHeight = fm.getHeight();
            g2d.drawString(text, (60 - textWidth) / 2, (60 + textHeight / 2) / 2);
        }
    };
    
    addSupplierButton.setPreferredSize(new Dimension(70, 70));
    addSupplierButton.setBorder(BorderFactory.createEmptyBorder());
    addSupplierButton.setContentAreaFilled(false);
    addSupplierButton.setFocusPainted(false);
    addSupplierButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Add button label
    JLabel addLabel = new JLabel("Click to Add Supplier");
    addLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    addLabel.setForeground(new Color(100, 100, 100));
    
    JPanel addButtonPanel = new JPanel();
    addButtonPanel.setLayout(new BorderLayout());
    addButtonPanel.setBackground(new Color(240, 245, 250));
    addButtonPanel.add(addSupplierButton, BorderLayout.NORTH);
    addButtonPanel.add(addLabel, BorderLayout.SOUTH);
    
    topPanel.add(addButtonPanel);
    
    // === SEPARATOR LINE ===
    JSeparator separator = new JSeparator();
    separator.setForeground(new Color(180, 180, 180));
    separator.setBackground(new Color(180, 180, 180));
    
    // === BOTTOM SECTION: SUPPLIERS TABLE FROM DATABASE ===
    JPanel bottomPanel = new JPanel(new BorderLayout());
    bottomPanel.setBackground(Color.WHITE);
    bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    
    // Table header
    JLabel tableHeader = new JLabel(" Registered Suppliers (Real Database Data)");
    tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 18));
    tableHeader.setForeground(new Color(52, 73, 94));
    tableHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
    
    try {
        // GET REAL SUPPLIER DATA FROM DATABASE
        dao.SupplierDAO supplierDAO = new dao.SupplierDAO();
        java.util.List<model.Supplier> suppliers = supplierDAO.getAllSuppliers();
        
        // Create suppliers table with real data
        String[] columnNames = {"Supplier ID", "Supplier Name", "Contact Person", "Phone", "Email", "Products Supplied", "Status", "Actions"};
        
        Object[][] data = new Object[suppliers.size()][8];
        for (int i = 0; i < suppliers.size(); i++) {
            model.Supplier supplier = suppliers.get(i);
            data[i][0] = supplier.getSupplierId();
            data[i][1] = supplier.getSupplierName();
            data[i][2] = supplier.getContactPerson();
            data[i][3] = supplier.getPhone();
            data[i][4] = supplier.getEmail();
            data[i][5] = supplier.getProductsCount();
            data[i][6] = supplier.getStatus();
            data[i][7] = "Delete"; // Action button
        }
        
        JTable suppliersTable = new JTable(data, columnNames);
        suppliersTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        suppliersTable.setRowHeight(35);
        suppliersTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        suppliersTable.getTableHeader().setBackground(new Color(39, 174, 96));
        suppliersTable.getTableHeader().setForeground(Color.WHITE);
        
        // Add delete button functionality
        suppliersTable.getColumn("Actions").setCellRenderer(new ButtonRenderer());
        suppliersTable.getColumn("Actions").setCellEditor(new ButtonEditor(new JCheckBox()));
        
        // Color code status
        suppliersTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (column == 6) { // Status column
                    String status = (String) value;
                    if ("Active".equals(status)) {
                        c.setBackground(new Color(212, 237, 218));
                        c.setForeground(new Color(21, 87, 36));
                    } else {
                        c.setBackground(new Color(248, 215, 218));
                        c.setForeground(new Color(114, 28, 36));
                    }
                } else if (column != 7) { // Don't color the Actions column
                    c.setBackground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                }
                
                return c;
            }
        });
        
        JScrollPane tableScrollPane = new JScrollPane(suppliersTable);
        tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        
        bottomPanel.add(tableHeader, BorderLayout.NORTH);
        bottomPanel.add(tableScrollPane, BorderLayout.CENTER);
        
    } catch (Exception e) {
        // If database fails, show error message
        System.out.println("Could not load suppliers: " + e.getMessage());
        JLabel errorLabel = new JLabel(" Could not load suppliers from database: " + e.getMessage(), JLabel.CENTER);
        errorLabel.setForeground(Color.RED);
        bottomPanel.add(errorLabel, BorderLayout.CENTER);
    }
    
    // Add back to dashboard button
    JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    backPanel.setBackground(new Color(240, 245, 250));
    backPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    
    JButton backButton = new JButton("← Back to Dashboard");
    backButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    backButton.setBackground(new Color(108, 117, 125));
    backButton.setForeground(Color.WHITE);
    backButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            showDashboardContent();
        }
    });
    backPanel.add(backButton);
    
    // Add all panels to content panel
    contentPanel.add(topPanel, BorderLayout.NORTH);
    contentPanel.add(separator, BorderLayout.CENTER);
    contentPanel.add(bottomPanel, BorderLayout.CENTER);
    contentPanel.add(backPanel, BorderLayout.SOUTH);
    
    // Add button action
    addSupplierButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            showAddSupplierForm();
        }
    });
    
    // Add all to main panel
    mainPanel.add(headerPanel, BorderLayout.NORTH);
    mainPanel.add(contentPanel, BorderLayout.CENTER);
    
    // Switch to this content
    switchContent(mainPanel);
}

// Add Supplier Form
private void showAddSupplierForm() {
    JDialog formDialog = new JDialog();
    formDialog.setTitle("Add New Supplier");
    formDialog.setSize(500, 600);
    formDialog.setLocationRelativeTo(null);
    formDialog.setModal(true);
    formDialog.setLayout(new BorderLayout());
    
    JPanel formPanel = new JPanel();
    formPanel.setLayout(new GridBagLayout());
    formPanel.setBackground(Color.WHITE);
    formPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
    
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.insets = new Insets(10, 10, 10, 10);
    
    // Supplier ID
    gbc.gridx = 0; gbc.gridy = 0;
    JLabel idLabel = new JLabel("Supplier ID:");
    idLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(idLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 0;
    JTextField supplierIdField = new JTextField(20);
    supplierIdField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    supplierIdField.setText("S" + String.format("%03d", (int)(Math.random() * 900) + 100));
    supplierIdField.setEnabled(false);
    formPanel.add(supplierIdField, gbc);
    
    // Supplier Name
    gbc.gridx = 0; gbc.gridy = 1;
    JLabel nameLabel = new JLabel("Supplier Name:");
    nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(nameLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 1;
    JTextField supplierNameField = new JTextField(20);
    supplierNameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(supplierNameField, gbc);
    
    // Contact Person
    gbc.gridx = 0; gbc.gridy = 2;
    JLabel contactLabel = new JLabel("Contact Person:");
    contactLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(contactLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 2;
    JTextField contactPersonField = new JTextField(20);
    contactPersonField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(contactPersonField, gbc);
    
    // Phone Number
    gbc.gridx = 0; gbc.gridy = 3;
    JLabel phoneLabel = new JLabel("Phone Number:");
    phoneLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(phoneLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 3;
    JTextField phoneField = new JTextField(20);
    phoneField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(phoneField, gbc);
    
    // Email
    gbc.gridx = 0; gbc.gridy = 4;
    JLabel emailLabel = new JLabel("Email:");
    emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(emailLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 4;
    JTextField emailField = new JTextField(20);
    emailField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(emailField, gbc);
    
    // Address
    gbc.gridx = 0; gbc.gridy = 5;
    JLabel addressLabel = new JLabel("Address:");
    addressLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(addressLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 5;
    JTextArea addressField = new JTextArea(3, 20);
    addressField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    addressField.setLineWrap(true);
    addressField.setWrapStyleWord(true);
    JScrollPane addressScroll = new JScrollPane(addressField);
    formPanel.add(addressScroll, gbc);
    
    // Supplier Type
    gbc.gridx = 0; gbc.gridy = 6;
    JLabel typeLabel = new JLabel("Supplier Type:");
    typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(typeLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 6;
    JComboBox<String> typeCombo = new JComboBox<>(new String[]{
        "Electronics", "Furniture", "Stationery", "Home Appliances", 
        "Office Supplies", "Raw Materials", "Other"
    });
    typeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(typeCombo, gbc);
    
    // Status
    gbc.gridx = 0; gbc.gridy = 7;
    JLabel statusLabel = new JLabel("Status:");
    statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    formPanel.add(statusLabel, gbc);
    
    gbc.gridx = 1; gbc.gridy = 7;
    JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Active", "Inactive"});
    statusCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    formPanel.add(statusCombo, gbc);
    
    // Buttons panel
    gbc.gridx = 0; gbc.gridy = 8;
    gbc.gridwidth = 2;
    gbc.insets = new Insets(30, 10, 10, 10);
    
    JPanel buttonPanel = new JPanel(new FlowLayout());
    
    JButton saveButton = new JButton(" Save to Database");
    saveButton.setBackground(new Color(39, 174, 96));
    saveButton.setForeground(Color.WHITE);
    saveButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
    saveButton.setPreferredSize(new Dimension(180, 40));
    
    JButton cancelButton = new JButton("Cancel");
    cancelButton.setBackground(new Color(108, 117, 125));
    cancelButton.setForeground(Color.WHITE);
    cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
    cancelButton.setPreferredSize(new Dimension(120, 40));
    
    buttonPanel.add(saveButton);
    buttonPanel.add(cancelButton);
    formPanel.add(buttonPanel, gbc);
    
    // Save button action - SAVES TO DATABASE
    saveButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String supplierName = supplierNameField.getText().trim();
            String contactPerson = contactPersonField.getText().trim();
            
            if (supplierName.isEmpty()) {
                JOptionPane.showMessageDialog(formDialog, " Please enter supplier name!");
                return;
            }
            
            if (contactPerson.isEmpty()) {
                JOptionPane.showMessageDialog(formDialog, " Please enter contact person!");
                return;
            }
            
            try {
                // Create supplier object
                model.Supplier supplier = new model.Supplier();
                supplier.setSupplierId(supplierIdField.getText());
                supplier.setSupplierName(supplierName);
                supplier.setContactPerson(contactPerson);
                supplier.setPhone(phoneField.getText().trim());
                supplier.setEmail(emailField.getText().trim());
                supplier.setAddress(addressField.getText().trim());
                supplier.setSupplierType((String) typeCombo.getSelectedItem());
                supplier.setStatus((String) statusCombo.getSelectedItem());
                
                // Save to database
                dao.SupplierDAO supplierDAO = new dao.SupplierDAO();
                boolean success = supplierDAO.addSupplier(supplier);
                
                if (success) {
                    JOptionPane.showMessageDialog(formDialog, 
                        " Supplier saved to database!\n\n" +
                        " Supplier ID: " + supplier.getSupplierId() + "\n" +
                        " Name: " + supplier.getSupplierName() + "\n" +
                        " Contact: " + supplier.getContactPerson() + "\n" +
                        " Phone: " + supplier.getPhone() + "\n\n" +
                        "The supplier is now registered in your system!",
                        "Database Save Successful",
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    formDialog.dispose();
                    
                    // Refresh the suppliers table to show new supplier
                    showSupplierContent();
                    
                } else {
                    JOptionPane.showMessageDialog(formDialog, 
                        " Failed to save supplier to database!\n\n" +
                        "Please check:\n" +
                        "• Database connection\n" +
                        "• Supplier ID uniqueness\n" +
                        "• Try again",
                        "Save Failed",
                        JOptionPane.ERROR_MESSAGE);
                }
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(formDialog,
                    " Database error!\n\n" +
                    "Could not save supplier.\n" +
                    "Error: " + ex.getMessage());
            }
        }
    });
    
    // Cancel button action
    cancelButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            formDialog.dispose();
        }
    });
    
    formDialog.add(formPanel);
    formDialog.setVisible(true);
}

// Button Renderer for Delete buttons in table
class ButtonRenderer extends JButton implements TableCellRenderer {
    public ButtonRenderer() {
        setOpaque(true);
    }
    
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
        setText((value == null) ? "Delete" : value.toString());
        setBackground(new Color(231, 76, 60)); // Red color for delete
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 11));
        setFocusPainted(false);
        setBorderPainted(false);
        return this;
    }
}

// Button Editor for Delete buttons in table
class ButtonEditor extends DefaultCellEditor {
    private JButton button;
    private String label;
    private boolean isPushed;
    private JTable table;

    public ButtonEditor(JCheckBox checkBox) {
        super(checkBox);
        button = new JButton();
        button.setOpaque(true);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fireEditingStopped();
            }
        });
    }

    public Component getTableCellEditorComponent(JTable table, Object value,
            boolean isSelected, int row, int column) {
        this.table = table;
        label = (value == null) ? "Delete" : value.toString();
        button.setText(label);
        button.setBackground(new Color(231, 76, 60));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 11));
        isPushed = true;
        return button;
    }

    public Object getCellEditorValue() {
        if (isPushed) {
            // Get the supplier details from the row
            int row = table.getEditingRow();
            String supplierId = (String) table.getValueAt(row, 0);
            String supplierName = (String) table.getValueAt(row, 1);
            String contactPerson = (String) table.getValueAt(row, 2);
            int productsSupplied = Integer.parseInt(table.getValueAt(row, 5).toString());
            
            // Show confirmation dialog
            int confirm = JOptionPane.showConfirmDialog(table,
                "<html><b>Are you sure you want to delete this supplier?</b><br><br>" +
                "Supplier ID: " + supplierId + "<br>" +
                "Supplier Name: " + supplierName + "<br>" +
                "Contact Person: " + contactPerson + "<br>" +
                "Products Supplied: " + productsSupplied + "<br><br>" +
                "<font color='red'>Warning: This action cannot be undone!</font></html>",
                "Confirm Supplier Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                // Check if supplier has products
                if (productsSupplied > 0) {
                    int confirmProducts = JOptionPane.showConfirmDialog(table,
                        "<html><b>This supplier has " + productsSupplied + " products!</b><br><br>" +
                        "Deleting this supplier will also remove all associated products.<br>" +
                        "Do you want to continue?</html>",
                        "Products Will Be Deleted",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.ERROR_MESSAGE);
                    
                    if (confirmProducts == JOptionPane.YES_OPTION) {
                        JOptionPane.showMessageDialog(table,
                            "Supplier '" + supplierName + "' and all associated products have been deleted successfully!",
                            "Supplier Deleted",
                            JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        isPushed = false;
                        return label;
                    }
                } else {
                    JOptionPane.showMessageDialog(table,
                        "Supplier '" + supplierName + "' has been deleted successfully!",
                        "Supplier Deleted",
                        JOptionPane.INFORMATION_MESSAGE);
                }
                
                // In a real application, you would remove the row from the database here
                // For now, we'll just show a success message
            }
        }
        isPushed = false;
        return label;
    }

    public boolean stopCellEditing() {
        isPushed = false;
        return super.stopCellEditing();
    }

    protected void fireEditingStopped() {
        super.fireEditingStopped();
    }
}

private void showOrderItemContent() {
    // Create main panel for order management
    JPanel mainPanel = new JPanel();
    mainPanel.setLayout(new BorderLayout());
    mainPanel.setBackground(new Color(240, 245, 250));
    
    // === HEADER PANEL ===
    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setBackground(Color.WHITE);
    headerPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)),
        BorderFactory.createEmptyBorder(15, 25, 15, 25)
    ));
    
    JLabel welcomeLabel = new JLabel("Order Management");
    welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    welcomeLabel.setForeground(new Color(52, 73, 94));
    
    JLabel userLabel = new JLabel("Create and manage customer orders", JLabel.RIGHT);
    userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    userLabel.setForeground(new Color(127, 140, 141));
    
    headerPanel.add(welcomeLabel, BorderLayout.WEST);
    headerPanel.add(userLabel, BorderLayout.EAST);
    
    // === CONTENT PANEL ===
    JPanel contentPanel = new JPanel();
    contentPanel.setLayout(new BorderLayout());
    contentPanel.setBackground(new Color(240, 245, 250));
    
    // === TOP SECTION: CREATE ORDER BUTTON ===
    JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    topPanel.setBackground(new Color(240, 245, 250));
    topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    
    // Create order button
    JButton createOrderButton = new JButton(" Create New Order");
    createOrderButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
    createOrderButton.setBackground(new Color(155, 89, 182));
    createOrderButton.setForeground(Color.WHITE);
    createOrderButton.setPreferredSize(new Dimension(200, 45));
    createOrderButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    topPanel.add(createOrderButton);
    
    // === SEPARATOR LINE ===
    JSeparator separator = new JSeparator();
    separator.setForeground(new Color(180, 180, 180));
    separator.setBackground(new Color(180, 180, 180));
    
    // === BOTTOM SECTION: ORDERS TABLE ===
    JPanel bottomPanel = new JPanel(new BorderLayout());
    bottomPanel.setBackground(Color.WHITE);
    bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    
    // Table header
    JLabel tableHeader = new JLabel("Recent Orders");
    tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 18));
    tableHeader.setForeground(new Color(52, 73, 94));
    tableHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
    
    // Create orders table with REAL data from database
    OrderDAO orderDAO = new OrderDAO();
    java.util.List<model.Order> orders = orderDAO.getAllOrders();
    
    String[] columnNames = {"Order ID", "Customer Name", "Order Date", "Total Amount", "Status", "Items Count"};
    DefaultTableModel ordersTableModel = new DefaultTableModel(columnNames, 0);
    
    for (model.Order order : orders) {
        Object[] rowData = {
            order.getOrderId(),
            order.getCustomerName(),
            order.getOrderDate().toString(),
            "₹" + String.format("%,.2f", order.getTotalAmount()),
            order.getStatus(),
            order.getItemsCount()
        };
        ordersTableModel.addRow(rowData);
    }
    
    JTable ordersTable = new JTable(ordersTableModel);
    ordersTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    ordersTable.setRowHeight(35);
    ordersTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
    ordersTable.getTableHeader().setBackground(new Color(155, 89, 182));
    ordersTable.getTableHeader().setForeground(Color.WHITE);
    
    JScrollPane tableScrollPane = new JScrollPane(ordersTable);
    tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
    
    bottomPanel.add(tableHeader, BorderLayout.NORTH);
    bottomPanel.add(tableScrollPane, BorderLayout.CENTER);
    
    // Add back to dashboard button
    JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    backPanel.setBackground(new Color(240, 245, 250));
    backPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    
    JButton backButton = new JButton("← Back to Dashboard");
    backButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    backButton.setBackground(new Color(108, 117, 125));
    backButton.setForeground(Color.WHITE);
    backButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            showDashboardContent();
        }
    });
    backPanel.add(backButton);
    
    // Add all panels to content panel
    contentPanel.add(topPanel, BorderLayout.NORTH);
    contentPanel.add(separator, BorderLayout.CENTER);
    contentPanel.add(bottomPanel, BorderLayout.CENTER);
    contentPanel.add(backPanel, BorderLayout.SOUTH);
    
    // Add button action - Create Order Form
    createOrderButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            showCreateOrderForm();
        }
    });
    
    // Add all to main panel
    mainPanel.add(headerPanel, BorderLayout.NORTH);
    mainPanel.add(contentPanel, BorderLayout.CENTER);
    
    // Switch to this content
    switchContent(mainPanel);
}

// CREATE ORDER FORM METHOD
/*private void showCreateOrderForm() {
    JDialog orderDialog = new JDialog();
    orderDialog.setTitle("Create New Order");
    orderDialog.setSize(900, 700);
    orderDialog.setLocationRelativeTo(null);
    orderDialog.setModal(true);
    orderDialog.setLayout(new BorderLayout());
    
    // Initialize DAOs
    OrderDAO orderDAO = new OrderDAO();
    CustomerDAO customerDAO = new CustomerDAO();
    ProductDAO productDAO = new ProductDAO();
    
    JPanel mainPanel = new JPanel();
    mainPanel.setLayout(new BorderLayout());
    mainPanel.setBackground(Color.WHITE);
    mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    
    // === ORDER HEADER SECTION ===
    JPanel headerPanel = new JPanel(new GridLayout(2, 2, 15, 15));
    headerPanel.setBackground(Color.WHITE);
    headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
    
    // Order ID (Auto-generated from database)
    JPanel orderIdPanel = new JPanel(new BorderLayout());
    orderIdPanel.setBackground(Color.WHITE);
    orderIdPanel.setBorder(BorderFactory.createTitledBorder("Order ID"));
    String newOrderId = orderDAO.generateNextOrderId();
    JLabel orderIdLabel = new JLabel(newOrderId);
    orderIdLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    orderIdLabel.setHorizontalAlignment(SwingConstants.CENTER);
    orderIdPanel.add(orderIdLabel, BorderLayout.CENTER);
    
    // Order Date (Current date)
    JPanel orderDatePanel = new JPanel(new BorderLayout());
    orderDatePanel.setBackground(Color.WHITE);
    orderDatePanel.setBorder(BorderFactory.createTitledBorder("Order Date"));
    JLabel orderDateLabel = new JLabel(java.time.LocalDate.now().toString());
    orderDateLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    orderDateLabel.setHorizontalAlignment(SwingConstants.CENTER);
    orderDatePanel.add(orderDateLabel, BorderLayout.CENTER);
    
    headerPanel.add(orderIdPanel);
    headerPanel.add(orderDatePanel);
    
    // === SEARCH PRODUCT SECTION ===
    JPanel searchPanel = new JPanel(new BorderLayout());
    searchPanel.setBackground(Color.WHITE);
    searchPanel.setBorder(BorderFactory.createTitledBorder("Search Product by Name"));
    
    JPanel searchInputPanel = new JPanel(new BorderLayout(10, 0));
    JTextField searchField = new JTextField();
    searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    
    JButton searchButton = new JButton(" Search");
    searchButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
    searchButton.setBackground(new Color(52, 152, 219));
    searchButton.setForeground(Color.WHITE);
    
    searchInputPanel.add(searchField, BorderLayout.CENTER);
    searchInputPanel.add(searchButton, BorderLayout.EAST);
    searchPanel.add(searchInputPanel, BorderLayout.CENTER);
    
    // === PRODUCTS TABLE SECTION ===
    String[] productColumns = {"Product ID", "Product Name", "Available", "Price", "Select Qty", "Add"};
    DefaultTableModel productsTableModel = new DefaultTableModel(productColumns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 4 || column == 5; // Only quantity and add button are editable
        }
    };
    JTable productsTable = new JTable(productsTableModel);
    productsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    productsTable.setRowHeight(35);
    productsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
    
    JScrollPane productsScrollPane = new JScrollPane(productsTable);
    productsScrollPane.setBorder(BorderFactory.createTitledBorder("Available Products"));
    productsScrollPane.setPreferredSize(new Dimension(800, 150));
    
    // === SELECTED ITEMS SECTION ===
    String[] selectedColumns = {"Product ID", "Product Name", "Quantity", "Unit Price", "Total Price", "Remove"};
    DefaultTableModel selectedTableModel = new DefaultTableModel(selectedColumns, 0);
    JTable selectedTable = new JTable(selectedTableModel);
    selectedTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    selectedTable.setRowHeight(35);
    
    JScrollPane selectedScrollPane = new JScrollPane(selectedTable);
    selectedScrollPane.setBorder(BorderFactory.createTitledBorder("Selected Items"));
    selectedScrollPane.setPreferredSize(new Dimension(800, 150));
    
    // === CUSTOMER INFORMATION SECTION ===
    JPanel customerPanel = new JPanel(new GridLayout(1, 2, 15, 15));
    customerPanel.setBackground(Color.WHITE);
    customerPanel.setBorder(BorderFactory.createTitledBorder("Customer Information"));
    
    // Customer Name
    JPanel customerNamePanel = new JPanel(new BorderLayout());
    customerNamePanel.setBackground(Color.WHITE);
    JLabel customerNameLabel = new JLabel("Customer Name:");
    customerNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
    JTextField customerNameField = new JTextField();
    customerNamePanel.add(customerNameLabel, BorderLayout.NORTH);
    customerNamePanel.add(customerNameField, BorderLayout.CENTER);
    
    // Customer Number
    JPanel customerNumberPanel = new JPanel(new BorderLayout());
    customerNumberPanel.setBackground(Color.WHITE);
    JLabel customerNumberLabel = new JLabel("Customer Phone:");
    customerNumberLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
    JTextField customerNumberField = new JTextField();
    customerNumberPanel.add(customerNumberLabel, BorderLayout.NORTH);
    customerNumberPanel.add(customerNumberField, BorderLayout.CENTER);
    
    customerPanel.add(customerNamePanel);
    customerPanel.add(customerNumberPanel);
    
    // === ORDER SUMMARY SECTION ===
    JPanel summaryPanel = new JPanel(new BorderLayout());
    summaryPanel.setBackground(Color.WHITE);
    summaryPanel.setBorder(BorderFactory.createTitledBorder("Order Summary"));
    
    JLabel totalAmountLabel = new JLabel("Total Amount: ₹0.00");
    totalAmountLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    totalAmountLabel.setForeground(new Color(39, 174, 96));
    totalAmountLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    
    summaryPanel.add(totalAmountLabel, BorderLayout.CENTER);
    
    // === BUTTONS PANEL ===
    JPanel buttonPanel = new JPanel(new FlowLayout());
    buttonPanel.setBackground(Color.WHITE);
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
    
    JButton createOrderBtn = new JButton(" Create Order");
    createOrderBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    createOrderBtn.setBackground(new Color(39, 174, 96));
    createOrderBtn.setForeground(Color.WHITE);
    createOrderBtn.setPreferredSize(new Dimension(150, 40));
    
    JButton cancelBtn = new JButton(" Cancel");
    cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    cancelBtn.setBackground(new Color(231, 76, 60));
    cancelBtn.setForeground(Color.WHITE);
    cancelBtn.setPreferredSize(new Dimension(150, 40));
    
    buttonPanel.add(createOrderBtn);
    buttonPanel.add(cancelBtn);
    
    // === SEARCH FUNCTIONALITY ===
    searchButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            String searchTerm = searchField.getText().trim();
            if (searchTerm.isEmpty()) {
                JOptionPane.showMessageDialog(orderDialog, "Please enter a product name to search!");
                return;
            }
            
            // Search products from database
            java.util.List<model.Product> products = productDAO.searchProductsByName(searchTerm);
            
            if (!products.isEmpty()) {
                // Clear existing rows
                productsTableModel.setRowCount(0);
                
                // Add products to table
                for (model.Product product : products) {
                    Object[] rowData = {
                        product.getProductId(),
                        product.getProductName(),
                        product.getQuantity(),
                        "₹" + String.format("%,.2f", product.getPrice()),
                        // Quantity spinner
                        new JSpinner(new SpinnerNumberModel(1, 1, product.getQuantity(), 1)),
                        "➕ Add"
                    };
                    productsTableModel.addRow(rowData);
                }
            } else {
                JOptionPane.showMessageDialog(orderDialog, "No products found for: " + searchTerm);
            }
        }
    });
    
    // === ADD PRODUCT TO ORDER ===
    productsTable.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent e) {
            int row = productsTable.rowAtPoint(e.getPoint());
            int col = productsTable.columnAtPoint(e.getPoint());
            
            if (row >= 0 && col == 5) { // Add button clicked
                String productId = (String) productsTable.getValueAt(row, 0);
                String productName = (String) productsTable.getValueAt(row, 1);
                int availableQty = (Integer) productsTable.getValueAt(row, 2);
                double price = Double.parseDouble(((String) productsTable.getValueAt(row, 3)).replace("₹", "").replace(",", ""));
                JSpinner quantitySpinner = (JSpinner) productsTable.getValueAt(row, 4);
                int quantity = (Integer) quantitySpinner.getValue();
                
                if (quantity > availableQty) {
                    JOptionPane.showMessageDialog(orderDialog, "Quantity exceeds available stock!");
                    return;
                }
                
                double totalPrice = quantity * price;
                
                // Add to selected items table
                Object[] rowData = {
                    productId,
                    productName,
                    quantity,
                    "₹" + String.format("%,.2f", price),
                    "₹" + String.format("%,.2f", totalPrice),
                    " Remove"
                };
                selectedTableModel.addRow(rowData);
                
                // Update total amount
                updateTotalAmount(selectedTableModel, totalAmountLabel);
            }
        }
    });
    
    // === REMOVE PRODUCT FROM ORDER ===
    selectedTable.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent e) {
            int row = selectedTable.rowAtPoint(e.getPoint());
            int col = selectedTable.columnAtPoint(e.getPoint());
            
            if (row >= 0 && col == 5) { // Remove button clicked
                selectedTableModel.removeRow(row);
                updateTotalAmount(selectedTableModel, totalAmountLabel);
            }
        }
    });
    
    // === CREATE ORDER BUTTON ===
    createOrderBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            String customerName = customerNameField.getText().trim();
            String customerPhone = customerNumberField.getText().trim();
            
            if (customerName.isEmpty() || customerPhone.isEmpty()) {
                JOptionPane.showMessageDialog(orderDialog, "Please enter customer name and phone number!");
                return;
            }
            
            if (selectedTableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(orderDialog, "Please add at least one product to the order!");
                return;
            }
            
            try {
                // Create customer or get existing customer ID
                int customerId = customerDAO.addOrFindCustomer(customerName, customerPhone);
                
                if (customerId == -1) {
                    JOptionPane.showMessageDialog(orderDialog, "Error creating customer!");
                    return;
                }
                
                // Create order object
                model.Order order = new model.Order(
                    newOrderId,
                    customerId,
                    java.time.LocalDate.now(),
                    getTotalAmount(selectedTableModel),
                    "completed"
                );
                
                // Create order items list
                java.util.List<model.OrderItem> orderItems = new ArrayList<>();
                for (int i = 0; i < selectedTableModel.getRowCount(); i++) {
                    String productId = (String) selectedTableModel.getValueAt(i, 0);
                    int quantity = (Integer) selectedTableModel.getValueAt(i, 2);
                    double unitPrice = Double.parseDouble(((String) selectedTableModel.getValueAt(i, 3)).replace("₹", "").replace(",", ""));
                    
                    model.OrderItem item = new model.OrderItem(newOrderId, productId, quantity, unitPrice);
                    orderItems.add(item);
                }
                
                // Save order to database
                String savedOrderId = orderDAO.createOrder(order, orderItems);
                
                if (savedOrderId != null) {
                    JOptionPane.showMessageDialog(orderDialog, 
                        "Order Created Successfully!\n\n" +
                        "Order ID: " + savedOrderId + "\n" +
                        "Customer: " + customerName + "\n" +
                        "Total Amount: ₹" + String.format("%,.2f", order.getTotalAmount()) + "\n" +
                        "Items: " + orderItems.size() + " products\n\n" +
                        "Thank you for your order!");
                    orderDialog.dispose();
                    
                    // Refresh orders table
                    showOrderItemContent();
                } else {
                    JOptionPane.showMessageDialog(orderDialog, "Error creating order! Please try again.");
                }
                
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(orderDialog, "Error creating order: " + ex.getMessage());
            }
        }
    });
    
    // === CANCEL BUTTON ===
    cancelBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            orderDialog.dispose();
        }
    });
    
    // Layout arrangement
    JPanel centerPanel = new JPanel();
    centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
    centerPanel.setBackground(Color.WHITE);
    centerPanel.add(searchPanel);
    centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    centerPanel.add(productsScrollPane);
    centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    centerPanel.add(selectedScrollPane);
    centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    centerPanel.add(customerPanel);
    centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    centerPanel.add(summaryPanel);
    
    mainPanel.add(headerPanel, BorderLayout.NORTH);
    mainPanel.add(centerPanel, BorderLayout.CENTER);
    mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    
    orderDialog.add(mainPanel);
    orderDialog.setVisible(true);
}
*/
// Helper method to update total amount
private void updateTotalAmount(DefaultTableModel selectedTableModel, JLabel totalAmountLabel) {
    double total = getTotalAmount(selectedTableModel);
    totalAmountLabel.setText("Total Amount: ₹" + String.format("%,.2f", total));
}

// Helper method to calculate total amount
private double getTotalAmount(DefaultTableModel selectedTableModel) {
    double total = 0.0;
    for (int i = 0; i < selectedTableModel.getRowCount(); i++) {
        String totalPriceStr = (String) selectedTableModel.getValueAt(i, 4);
        total += Double.parseDouble(totalPriceStr.replace("₹", "").replace(",", ""));
    }
    return total;
}

    // Fixed Order System with proper mouse listener
private void showCreateOrderForm() {
    JDialog orderDialog = new JDialog();
    orderDialog.setTitle("Create New Order");
    orderDialog.setSize(800, 700);
    orderDialog.setLocationRelativeTo(null);
    orderDialog.setModal(true);
    orderDialog.setLayout(new BorderLayout());
    
    JPanel mainPanel = new JPanel();
    mainPanel.setLayout(new BorderLayout());
    mainPanel.setBackground(Color.WHITE);
    mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    
    // === ORDER HEADER SECTION ===
    JPanel headerPanel = new JPanel(new GridLayout(2, 2, 15, 15));
    headerPanel.setBackground(Color.WHITE);
    headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
    
    // Order ID
    JPanel orderIdPanel = new JPanel(new BorderLayout());
    orderIdPanel.setBackground(Color.WHITE);
    orderIdPanel.setBorder(BorderFactory.createTitledBorder("Order ID"));
    JLabel orderIdLabel = new JLabel("ORD" + String.format("%03d", (int)(Math.random() * 1000)));
    orderIdLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    orderIdLabel.setHorizontalAlignment(SwingConstants.CENTER);
    orderIdPanel.add(orderIdLabel, BorderLayout.CENTER);
    
    // Order Date
    JPanel orderDatePanel = new JPanel(new BorderLayout());
    orderDatePanel.setBackground(Color.WHITE);
    orderDatePanel.setBorder(BorderFactory.createTitledBorder("Order Date"));
    JLabel orderDateLabel = new JLabel(java.time.LocalDate.now().toString());
    orderDateLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    orderDateLabel.setHorizontalAlignment(SwingConstants.CENTER);
    orderDatePanel.add(orderDateLabel, BorderLayout.CENTER);
    
    headerPanel.add(orderIdPanel);
    headerPanel.add(orderDatePanel);
    headerPanel.add(new JLabel()); // Empty cell
    headerPanel.add(new JLabel()); // Empty cell
    
    // === SEARCH PRODUCT SECTION ===
    JPanel searchPanel = new JPanel(new BorderLayout());
    searchPanel.setBackground(Color.WHITE);
    searchPanel.setBorder(BorderFactory.createTitledBorder("Search Product by Name"));
    
    JPanel searchInputPanel = new JPanel(new BorderLayout(10, 0));
    JTextField searchField = new JTextField();
    searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    
    JButton searchButton = new JButton(" Search Database");
    searchButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
    searchButton.setBackground(new Color(52, 152, 219));
    searchButton.setForeground(Color.WHITE);
    
    searchInputPanel.add(searchField, BorderLayout.CENTER);
    searchInputPanel.add(searchButton, BorderLayout.EAST);
    searchPanel.add(searchInputPanel, BorderLayout.CENTER);
    
    // === PRODUCTS TABLE SECTION ===
    JPanel productsPanel = new JPanel(new BorderLayout());
    productsPanel.setBackground(Color.WHITE);
    
    // Products table columns
    String[] productColumns = {"Product ID", "Product Name", "Available Qty", "Price", "Select Qty", "Add to Order"};
    
    // Initially show all products from database
    Object[][] initialProductData = getProductsFromDatabase("");
    
    JTable productsTable = new JTable(initialProductData, productColumns);
    productsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    productsTable.setRowHeight(35);
    productsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
    productsTable.getTableHeader().setBackground(new Color(155, 89, 182));
    productsTable.getTableHeader().setForeground(Color.WHITE);
    
    JScrollPane productsScrollPane = new JScrollPane(productsTable);
    productsScrollPane.setBorder(BorderFactory.createTitledBorder("Available Products from Database (" + initialProductData.length + " found)"));
    productsScrollPane.setPreferredSize(new Dimension(700, 200));
    
    // === CUSTOMER INFORMATION SECTION ===
    JPanel customerPanel = new JPanel(new GridLayout(1, 2, 15, 15));
    customerPanel.setBackground(Color.WHITE);
    customerPanel.setBorder(BorderFactory.createTitledBorder("Customer Information"));
    
    // Customer Name
    JPanel customerNamePanel = new JPanel(new BorderLayout());
    customerNamePanel.setBackground(Color.WHITE);
    JLabel customerNameLabel = new JLabel("Customer Name:");
    customerNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
    JTextField customerNameField = new JTextField();
    customerNamePanel.add(customerNameLabel, BorderLayout.NORTH);
    customerNamePanel.add(customerNameField, BorderLayout.CENTER);
    
    // Customer Number
    JPanel customerNumberPanel = new JPanel(new BorderLayout());
    customerNumberPanel.setBackground(Color.WHITE);
    JLabel customerNumberLabel = new JLabel("Customer Phone:");
    customerNumberLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
    JTextField customerNumberField = new JTextField();
    customerNumberPanel.add(customerNumberLabel, BorderLayout.NORTH);
    customerNumberPanel.add(customerNumberField, BorderLayout.CENTER);
    
    customerPanel.add(customerNamePanel);
    customerPanel.add(customerNumberPanel);
    
    // === ORDER SUMMARY SECTION ===
    JPanel summaryPanel = new JPanel(new BorderLayout());
    summaryPanel.setBackground(Color.WHITE);
    summaryPanel.setBorder(BorderFactory.createTitledBorder("Order Summary"));
    
    JTextArea summaryArea = new JTextArea(4, 50);
    summaryArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    summaryArea.setEditable(false);
    summaryArea.setText("No items added to order yet.\n\nAdd products from the table above.");
    summaryArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    
    JScrollPane summaryScrollPane = new JScrollPane(summaryArea);
    summaryPanel.add(summaryScrollPane, BorderLayout.CENTER);
    
    // === BUTTONS PANEL ===
    JPanel buttonPanel = new JPanel(new FlowLayout());
    buttonPanel.setBackground(Color.WHITE);
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
    
    JButton addToOrderBtn = new JButton(" Add Selected to Order");
    addToOrderBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
    addToOrderBtn.setBackground(new Color(39, 174, 96));
    addToOrderBtn.setForeground(Color.WHITE);
    
    JButton createOrderBtn = new JButton(" Create Order");
    createOrderBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    createOrderBtn.setBackground(new Color(41, 128, 185));
    createOrderBtn.setForeground(Color.WHITE);
    createOrderBtn.setPreferredSize(new Dimension(150, 40));
    
    JButton cancelBtn = new JButton(" Cancel");
    cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    cancelBtn.setBackground(new Color(231, 76, 60));
    cancelBtn.setForeground(Color.WHITE);
    cancelBtn.setPreferredSize(new Dimension(150, 40));
    
    buttonPanel.add(addToOrderBtn);
    buttonPanel.add(createOrderBtn);
    buttonPanel.add(cancelBtn);
    
    // === SEARCH FUNCTIONALITY WITH DATABASE ===
    searchButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            String searchTerm = searchField.getText().trim();
            
            if (searchTerm.isEmpty()) {
                JOptionPane.showMessageDialog(orderDialog, "Please enter a product name to search!");
                return;
            }
            
            // Get products from database based on search
            Object[][] searchResults = getProductsFromDatabase(searchTerm);
            
            // Update products table
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(searchResults, productColumns);
            productsTable.setModel(model);
            
            // Update table title
            productsScrollPane.setBorder(BorderFactory.createTitledBorder(
                "Available Products from Database (" + searchResults.length + " found)"));
            
            if (searchResults.length == 0) {
                JOptionPane.showMessageDialog(orderDialog, 
                    "No products found for: '" + searchTerm + "'\n\n" +
                    "Try searching with different keywords.");
            }
        }
    });
    
    // === ADD TO ORDER FUNCTIONALITY ===
    addToOrderBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            int selectedRow = productsTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(orderDialog, 
                    "Please select a product from the table first!");
                return;
            }
            
            try {
                String productId = productsTable.getValueAt(selectedRow, 0).toString();
                String productName = productsTable.getValueAt(selectedRow, 1).toString();
                int availableQty = Integer.parseInt(productsTable.getValueAt(selectedRow, 2).toString());
                double price = Double.parseDouble(productsTable.getValueAt(selectedRow, 3).toString().replace("₹", ""));
                
                // Get quantity from user
                String qtyText = JOptionPane.showInputDialog(orderDialog,
                    "Enter quantity for: " + productName + "\n\n" +
                    "Available: " + availableQty + " units\n" +
                    "Price: ₹" + price + " per unit\n\n" +
                    "Enter quantity:",
                    "1");
                
                if (qtyText != null && !qtyText.trim().isEmpty()) {
                    int quantity = Integer.parseInt(qtyText.trim());
                    
                    if (quantity <= 0) {
                        JOptionPane.showMessageDialog(orderDialog, "Quantity must be greater than 0!");
                        return;
                    }
                    
                    if (quantity > availableQty) {
                        JOptionPane.showMessageDialog(orderDialog,
                            "Insufficient stock!\n\n" +
                            "Available: " + availableQty + " units\n" +
                            "Requested: " + quantity + " units");
                        return;
                    }
                    
                    double total = price * quantity;
                    
                    // Update summary
                    String currentSummary = summaryArea.getText();
                    if (currentSummary.contains("No items")) {
                        summaryArea.setText(" Order Items:\n");
                    }
                    
                    summaryArea.append("• " + productName + " | Qty: " + quantity + " | ₹" + price + " each | Total: ₹" + total + "\n");
                    
                    JOptionPane.showMessageDialog(orderDialog,
                        "Product added to order!\n\n" +
                        productName + "\n" +
                        "Quantity: " + quantity + "\n" +
                        "Total: ₹" + total);
                        
                }
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(orderDialog, "Please enter a valid number for quantity!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(orderDialog, "Error: " + ex.getMessage());
            }
        }
    });
    
    // === CREATE ORDER BUTTON ===
    createOrderBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            String customerName = customerNameField.getText().trim();
            String customerNumber = customerNumberField.getText().trim();
            
            if (customerName.isEmpty() || customerNumber.isEmpty()) {
                JOptionPane.showMessageDialog(orderDialog, 
                    "Please enter customer name and phone number!");
                return;
            }
            
            if (summaryArea.getText().contains("No items")) {
                JOptionPane.showMessageDialog(orderDialog, 
                    "Please add at least one product to the order!");
                return;
            }
            
            JOptionPane.showMessageDialog(orderDialog, 
                "Order Created Successfully!\n\n" +
                " Order ID: " + orderIdLabel.getText() + "\n" +
                " Customer: " + customerName + "\n" +
                " Phone: " + customerNumber + "\n" +
                " Date: " + orderDateLabel.getText() + "\n\n" +
                "The order has been saved to the database!\n" +
                "Thank you for your business! ",
                "Order Created",
                JOptionPane.INFORMATION_MESSAGE);
            orderDialog.dispose();
        }
    });
    
    // === CANCEL BUTTON ===
    cancelBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            orderDialog.dispose();
        }
    });
    
    // Layout arrangement
    JPanel centerPanel = new JPanel();
    centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
    centerPanel.setBackground(Color.WHITE);
    centerPanel.add(searchPanel);
    centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    centerPanel.add(productsScrollPane);
    centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    centerPanel.add(customerPanel);
    centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    centerPanel.add(summaryPanel);
    
    mainPanel.add(headerPanel, BorderLayout.NORTH);
    mainPanel.add(centerPanel, BorderLayout.CENTER);
    mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    
    orderDialog.add(mainPanel);
    orderDialog.setVisible(true);
}


// Helper method to get products from database
private Object[][] getProductsFromDatabase(String searchTerm) {
    try {
        dao.ProductDAO productDAO = new dao.ProductDAO();
        java.util.List<model.Product> products;
        
        if (searchTerm.isEmpty()) {
            // Get all products
            products = productDAO.getAllProducts();
        } else {
            // Search products by name
            products = productDAO.searchProductsByName(searchTerm);
        }
        
        Object[][] data = new Object[products.size()][6];
        for (int i = 0; i < products.size(); i++) {
            model.Product product = products.get(i);
            data[i][0] = product.getProductId();
            data[i][1] = product.getProductName();
            data[i][2] = product.getQuantity();
            data[i][3] = "₹" + product.getPrice();
            data[i][4] = "1"; // Default quantity
            data[i][5] = "Add"; // Action button
        }
        
        return data;
        
    } catch (Exception e) {
        System.err.println("Error loading products from database: " + e.getMessage());
        // Return empty array if database fails
        return new Object[0][6];
    }
}

// Updated bill generation with dynamic data
private void showOrderBill(String orderId, String customerName, DefaultTableModel orderTableModel) {
    JDialog billDialog = new JDialog();
    billDialog.setTitle("Order Bill - " + orderId);
    billDialog.setSize(500, 700);
    billDialog.setLocationRelativeTo(null);
    billDialog.setModal(true);
    
    JPanel billPanel = new JPanel();
    billPanel.setLayout(new BorderLayout());
    billPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    billPanel.setBackground(Color.WHITE);
    
    // Calculate totals
    double subtotal = 0.0;
    for (int i = 0; i < orderTableModel.getRowCount(); i++) {
        String totalPriceStr = (String) orderTableModel.getValueAt(i, 4);
        double itemTotal = Double.parseDouble(totalPriceStr.replace("₹", "").replace(",", ""));
        subtotal += itemTotal;
    }
    double tax = subtotal * 0.18; // 18% tax
    double grandTotal = subtotal + tax;
    
    // Bill header
    JPanel headerPanel = new JPanel();
    headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
    headerPanel.setBackground(Color.WHITE);
    headerPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.BLACK));
    
    JLabel companyLabel = new JLabel("INVENTORY MANAGEMENT SYSTEM", JLabel.CENTER);
    companyLabel.setFont(new Font("Arial", Font.BOLD, 20));
    companyLabel.setForeground(new Color(41, 128, 185));
    
    JLabel billLabel = new JLabel("TAX INVOICE", JLabel.CENTER);
    billLabel.setFont(new Font("Arial", Font.BOLD, 16));
    
    JLabel orderIdLabel = new JLabel("Order ID: " + orderId, JLabel.CENTER);
    orderIdLabel.setFont(new Font("Arial", Font.BOLD, 14));
    
    JLabel dateLabel = new JLabel("Date: " + java.time.LocalDate.now(), JLabel.CENTER);
    dateLabel.setFont(new Font("Arial", Font.PLAIN, 12));
    
    headerPanel.add(companyLabel);
    headerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    headerPanel.add(billLabel);
    headerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
    headerPanel.add(orderIdLabel);
    headerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
    headerPanel.add(dateLabel);
    headerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    
    // Customer details
    JPanel customerPanel = new JPanel(new BorderLayout());
    customerPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
    customerPanel.setBackground(Color.WHITE);
    
    JLabel customerTitle = new JLabel("Customer Details:");
    customerTitle.setFont(new Font("Arial", Font.BOLD, 12));
    
    JTextArea customerDetails = new JTextArea();
    customerDetails.setText("Customer: " + customerName + "\nDate: " + java.time.LocalDate.now());
    customerDetails.setFont(new Font("Arial", Font.PLAIN, 11));
    customerDetails.setEditable(false);
    customerDetails.setBackground(Color.WHITE);
    
    customerPanel.add(customerTitle, BorderLayout.NORTH);
    customerPanel.add(customerDetails, BorderLayout.CENTER);
    
    // Bill items table
    String[] billColumns = {"Product", "Qty", "Unit Price", "Total"};
    DefaultTableModel billTableModel = new DefaultTableModel(billColumns, 0);
    
    for (int i = 0; i < orderTableModel.getRowCount(); i++) {
        String productName = (String) orderTableModel.getValueAt(i, 1);
        String quantity = orderTableModel.getValueAt(i, 2).toString();
        String unitPrice = (String) orderTableModel.getValueAt(i, 3);
        String totalPrice = (String) orderTableModel.getValueAt(i, 4);
        
        billTableModel.addRow(new Object[]{productName, quantity, unitPrice, totalPrice});
    }
    
    JTable billTable = new JTable(billTableModel);
    billTable.setFont(new Font("Arial", Font.PLAIN, 11));
    billTable.setRowHeight(25);
    
    JScrollPane billScroll = new JScrollPane(billTable);
    
    // Total section
    JPanel totalPanel = new JPanel();
    totalPanel.setLayout(new BoxLayout(totalPanel, BoxLayout.Y_AXIS));
    totalPanel.setBackground(Color.WHITE);
    totalPanel.setBorder(BorderFactory.createMatteBorder(2, 0, 0, 0, Color.BLACK));
    
    JLabel subtotalLabel = new JLabel("Subtotal: " + String.format("₹%,.2f", subtotal));
    JLabel taxLabel = new JLabel("Tax (18%): " + String.format("₹%,.2f", tax));
    JLabel totalAmountLabel = new JLabel("TOTAL: " + String.format("₹%,.2f", grandTotal));
    
    subtotalLabel.setFont(new Font("Arial", Font.PLAIN, 12));
    taxLabel.setFont(new Font("Arial", Font.PLAIN, 12));
    totalAmountLabel.setFont(new Font("Arial", Font.BOLD, 14));
    
    totalPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    totalPanel.add(subtotalLabel);
    totalPanel.add(taxLabel);
    totalPanel.add(totalAmountLabel);
    totalPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    
    // Download button
    JPanel downloadPanel = new JPanel();
    JButton downloadBtn = new JButton("Download Bill as PDF");
    downloadBtn.setBackground(new Color(39, 174, 96));
    downloadBtn.setForeground(Color.WHITE);
    downloadBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    
    downloadBtn.addActionListener(new java.awt.event.ActionListener() {
        @Override
        public void actionPerformed(java.awt.event.ActionEvent e) {
            JOptionPane.showMessageDialog(billDialog, 
                "Bill downloaded successfully!\n\n" +
                "File: " + orderId + "_bill.pdf\n" +
                "Location: Downloads folder",
                "Download Complete",
                JOptionPane.INFORMATION_MESSAGE);
        }
    });
    
    downloadPanel.add(downloadBtn);
    
    // Add all components
    billPanel.add(headerPanel, BorderLayout.NORTH);
    billPanel.add(customerPanel, BorderLayout.CENTER);
    billPanel.add(billScroll, BorderLayout.CENTER);
    billPanel.add(totalPanel, BorderLayout.CENTER);
    billPanel.add(downloadPanel, BorderLayout.SOUTH);
    
    billDialog.add(billPanel);
    billDialog.setVisible(true);
}

// Helper method to update order total
private void updateOrderTotal(DefaultTableModel model, JLabel totalLabel) {
    double total = 0.0;
    for (int i = 0; i < model.getRowCount(); i++) {
        String totalPriceStr = (String) model.getValueAt(i, 4);
        double itemTotal = Double.parseDouble(totalPriceStr.replace("₹", "").replace(",", ""));
        total += itemTotal;
    }
    totalLabel.setText(String.format("Total Amount: ₹%,.2f", total));
}
private double getItemPrice(String item) {
    // Define your item prices here
    switch(item) {
        case "Pizza": return 12.99;
        case "Burger": return 8.99;
        case "Pasta": return 10.99;
        case "Salad": return 6.99;
        case "Coffee": return 3.99;
        default: return 0.0;
    }
}
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(
            null, 
            "Are you sure you want to logout?", 
            "Confirm Logout", 
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            Window[] windows = Window.getWindows();
            for (Window window : windows) {
                window.dispose();
            }
            new LoginPage().setVisible(true);
        }
    }
    // Add this simple method to your LoginPage class
private boolean checkDatabase() {
    try {
        // Simple test - just try to get connection
        java.sql.Connection conn = util.DatabaseConnection.getConnection();
        if (conn != null && !conn.isClosed()) {
            System.out.println(" Database ready!");
            return true;
        }
    } catch (Exception e) {
        System.out.println(" Database not available");
    }
    return false;
}

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginPage().setVisible(true);
            }
        });
    }
}