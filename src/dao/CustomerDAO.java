package dao;

import model.Customer;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {
    
    // Add or find customer
    public int addOrFindCustomer(String customerName, String phone) {
        // First check if customer exists
        String findSql = "SELECT customer_id FROM customers WHERE customer_name = ? AND phone = ?";
        String insertSql = "INSERT INTO customers (customer_name, phone) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement findStmt = conn.prepareStatement(findSql)) {
            
            findStmt.setString(1, customerName);
            findStmt.setString(2, phone);
            ResultSet rs = findStmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("customer_id"); // Return existing customer ID
            } else {
                // Insert new customer
                try (PreparedStatement insertStmt = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
                    insertStmt.setString(1, customerName);
                    insertStmt.setString(2, phone);
                    insertStmt.executeUpdate();
                    
                    ResultSet generatedKeys = insertStmt.getGeneratedKeys();
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1); // Return new customer ID
                    }
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // Error
    }
    
    // Get all customers
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers ORDER BY customer_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Customer customer = new Customer();
                customer.setCustomerId(rs.getInt("customer_id"));
                customer.setCustomerName(rs.getString("customer_name"));
                customer.setPhone(rs.getString("phone"));
                customer.setEmail(rs.getString("email"));
                customer.setAddress(rs.getString("address"));
                
                customers.add(customer);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customers;
    }
}