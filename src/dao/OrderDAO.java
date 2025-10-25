package dao;

import model.Order;
import model.OrderItem;

import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class OrderDAO {
    
    // Create new order
    public String createOrder(Order order, List<OrderItem> orderItems) {
        Connection conn = null;
        PreparedStatement orderStmt = null;
        PreparedStatement itemStmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction
            
            // Insert order
            String orderSql = "INSERT INTO orders (order_id, customer_id, order_date, total_amount, status) VALUES (?, ?, ?, ?, ?)";
            orderStmt = conn.prepareStatement(orderSql);
            orderStmt.setString(1, order.getOrderId());
            orderStmt.setInt(2, order.getCustomerId());
            orderStmt.setDate(3, java.sql.Date.valueOf(order.getOrderDate()));
            orderStmt.setDouble(4, order.getTotalAmount());
            orderStmt.setString(5, order.getStatus());
            orderStmt.executeUpdate();
            
            // Insert order items and update product quantities
            String itemSql = "INSERT INTO order_items (order_id, product_id, quantity, unit_price, total_price) VALUES (?, ?, ?, ?, ?)";
            String updateProductSql = "UPDATE products SET quantity = quantity - ? WHERE product_id = ?";
            
            itemStmt = conn.prepareStatement(itemSql);
            PreparedStatement updateProductStmt = conn.prepareStatement(updateProductSql);
            
            for (OrderItem item : orderItems) {
                // Insert order item
                itemStmt.setString(1, order.getOrderId());
                itemStmt.setString(2, item.getProductId());
                itemStmt.setInt(3, item.getQuantity());
                itemStmt.setDouble(4, item.getUnitPrice());
                itemStmt.setDouble(5, item.getTotalPrice());
                itemStmt.addBatch();
                
                // Update product stock
                updateProductStmt.setInt(1, item.getQuantity());
                updateProductStmt.setString(2, item.getProductId());
                updateProductStmt.addBatch();
            }
            
            itemStmt.executeBatch();
            updateProductStmt.executeBatch();
            
            conn.commit(); // Commit transaction
            return order.getOrderId();
            
        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback(); // Rollback on error
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return null;
        } finally {
            try {
                if (rs != null) rs.close();
                if (orderStmt != null) orderStmt.close();
                if (itemStmt != null) itemStmt.close();
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // Get all orders with customer details
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT o.*, c.customer_name, c.phone, COUNT(oi.order_item_id) as items_count " +
                    "FROM orders o " +
                    "LEFT JOIN customers c ON o.customer_id = c.customer_id " +
                    "LEFT JOIN order_items oi ON o.order_id = oi.order_id " +
                    "GROUP BY o.order_id " +
                    "ORDER BY o.order_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Order order = new Order();
                order.setOrderId(rs.getString("order_id"));
                order.setCustomerId(rs.getInt("customer_id"));
                order.setCustomerName(rs.getString("customer_name"));
                order.setCustomerPhone(rs.getString("phone"));
                order.setOrderDate(rs.getDate("order_date").toLocalDate());
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setItemsCount(rs.getInt("items_count"));
                
                orders.add(order);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
    
    // Get order items for a specific order
    public List<OrderItem> getOrderItems(String orderId) {
        List<OrderItem> orderItems = new ArrayList<>();
        String sql = "SELECT oi.*, p.product_name FROM order_items oi " +
                    "JOIN products p ON oi.product_id = p.product_id " +
                    "WHERE oi.order_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, orderId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                OrderItem item = new OrderItem();
                item.setOrderItemId(rs.getInt("order_item_id"));
                item.setOrderId(rs.getString("order_id"));
                item.setProductId(rs.getString("product_id"));
                item.setProductName(rs.getString("product_name"));
                item.setQuantity(rs.getInt("quantity"));
                item.setUnitPrice(rs.getDouble("unit_price"));
                item.setTotalPrice(rs.getDouble("total_price"));
                
                orderItems.add(item);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orderItems;
    }
    
    // Update order status
    public boolean updateOrderStatus(String orderId, String status) {
        String sql = "UPDATE orders SET status = ? WHERE order_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setString(2, orderId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Generate next order ID
    public String generateNextOrderId() {
        String sql = "SELECT order_id FROM orders ORDER BY order_id DESC LIMIT 1";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                String lastOrderId = rs.getString("order_id");
                int lastNumber = Integer.parseInt(lastOrderId.replace("ORD", ""));
                return "ORD" + String.format("%03d", lastNumber + 1);
            } else {
                return "ORD001";
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            return "ORD001";
        }
    }
}