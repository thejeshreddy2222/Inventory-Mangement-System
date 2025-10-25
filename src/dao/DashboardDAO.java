package dao;

import util.DatabaseConnection;
import java.sql.*;
import java.time.LocalDate;

public class DashboardDAO {
    
      public double getTodaySales() {
        String sql = "SELECT COALESCE(SUM(total_amount), 0) as today_sales " +
                    "FROM orders WHERE DATE(order_date) = CURDATE() AND status = 'completed'";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getDouble("today_sales");
            }
        } catch (SQLException e) {
            System.err.println("Error getting today sales: " + e.getMessage());
        }
        return 0.0;
    }
    
    // Get last month sales total - FIXED
    public double getLastMonthSales() {
        String sql = "SELECT COALESCE(SUM(total_amount), 0) as month_sales " +
                    "FROM orders WHERE YEAR(order_date) = YEAR(CURRENT_DATE - INTERVAL 1 MONTH) " +
                    "AND MONTH(order_date) = MONTH(CURRENT_DATE - INTERVAL 1 MONTH) " +
                    "AND status = 'completed'";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getDouble("month_sales");
            }
        } catch (SQLException e) {
            System.err.println("Error getting last month sales: " + e.getMessage());
        }
        return 0.0;
    }
    
    // Get low stock products count
    public int getLowStockCount() {
        String sql = "SELECT COUNT(*) as low_stock_count " +
                    "FROM products WHERE quantity <= min_stock_level";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("low_stock_count");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    // Get warehouse capacity usage
    public int[] getWarehouseCapacity() {
        int[] capacity = {0, 2000}; // used, total
        
        String sql = "SELECT COALESCE(SUM(quantity), 0) as total_items " +
                    "FROM products";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                capacity[0] = rs.getInt("total_items");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return capacity;
    }
    
    // Get low stock products details
    public String getLowStockProducts() {
        StringBuilder products = new StringBuilder();
        String sql = "SELECT product_name, quantity, min_stock_level " +
                    "FROM products WHERE quantity <= min_stock_level " +
                    "ORDER BY quantity ASC LIMIT 5";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String productName = rs.getString("product_name");
                int quantity = rs.getInt("quantity");
                int minLevel = rs.getInt("min_stock_level");
                
                products.append("• ")
                       .append(productName)
                       .append(": ")
                       .append(quantity)
                       .append("/")
                       .append(minLevel)
                       .append(" units\n");
            }
            
            if (products.length() == 0) {
                products.append("• No low stock items 🎉");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            products.append("• Error loading data");
        }
        return products.toString();
    }
}