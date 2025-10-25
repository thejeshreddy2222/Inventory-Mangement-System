package dao;

import model.Supplier;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierDAO {
    
    // Add new supplier
    public boolean addSupplier(Supplier supplier) {
        String sql = "INSERT INTO suppliers (supplier_id, supplier_name, contact_person, phone, email, address, supplier_type, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, supplier.getSupplierId());
            pstmt.setString(2, supplier.getSupplierName());
            pstmt.setString(3, supplier.getContactPerson());
            pstmt.setString(4, supplier.getPhone());
            pstmt.setString(5, supplier.getEmail());
            pstmt.setString(6, supplier.getAddress());
            pstmt.setString(7, supplier.getSupplierType());
            pstmt.setString(8, supplier.getStatus());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Get all suppliers
    public List<Supplier> getAllSuppliers() {
        List<Supplier> suppliers = new ArrayList<>();
        String sql = "SELECT s.*, COUNT(p.product_id) as products_count " +
                    "FROM suppliers s " +
                    "LEFT JOIN products p ON s.supplier_id = p.supplier_id " +
                    "GROUP BY s.supplier_id " +
                    "ORDER BY s.supplier_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Supplier supplier = new Supplier();
                supplier.setSupplierId(rs.getString("supplier_id"));
                supplier.setSupplierName(rs.getString("supplier_name"));
                supplier.setContactPerson(rs.getString("contact_person"));
                supplier.setPhone(rs.getString("phone"));
                supplier.setEmail(rs.getString("email"));
                supplier.setAddress(rs.getString("address"));
                supplier.setSupplierType(rs.getString("supplier_type"));
                supplier.setStatus(rs.getString("status"));
                supplier.setProductsCount(rs.getInt("products_count"));
                
                suppliers.add(supplier);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return suppliers;
    }
    
    // Delete supplier
    public boolean deleteSupplier(String supplierId) {
        String sql = "DELETE FROM suppliers WHERE supplier_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, supplierId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Check if supplier exists
    public boolean supplierExists(String supplierId) {
        String sql = "SELECT COUNT(*) FROM suppliers WHERE supplier_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, supplierId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}