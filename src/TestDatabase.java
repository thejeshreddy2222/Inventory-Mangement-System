import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestDatabase {
    public static void main(String[] args) {
        testConnection();
    }
    
    public static void testConnection() {
        Connection connection = null;
        try {
            // Database connection details
            String url = "jdbc:mysql://localhost:3306/inventory_management";
            String username = "root";
            String password = "thejesh@2007"; // ⚠️ CHANGE THIS!
            
            System.out.println("🔍 Testing database connection...");
            
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Connect to database
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("✅ Database connected successfully!");
            
            // Test query
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT COUNT(*) as count FROM products");
            
            if (resultSet.next()) {
                int productCount = resultSet.getInt("count");
                System.out.println("✅ Found " + productCount + " products in database");
            }
            
            // Show all products
            resultSet = statement.executeQuery("SELECT product_id, product_name, quantity, price FROM products");
            System.out.println("📦 Products in database:");
            while (resultSet.next()) {
                String productId = resultSet.getString("product_id");
                String productName = resultSet.getString("product_name");
                int quantity = resultSet.getInt("quantity");
                double price = resultSet.getDouble("price");
                
                System.out.println("   • " + productId + " | " + productName + " | Qty: " + quantity + " | ₹" + price);
            }
            
            resultSet.close();
            statement.close();
            
        } catch (Exception e) {
            System.err.println("❌ Database connection failed!");
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            
            // Helpful error messages
            if (e.getMessage().contains("Access denied")) {
                System.err.println("💡 Solution: Check your MySQL password in the code");
            } else if (e.getMessage().contains("Unknown database")) {
                System.err.println("💡 Solution: Run the inventory_schema.sql file first");
            } else if (e.getMessage().contains("Communications link failure")) {
                System.err.println("💡 Solution: Make sure MySQL server is running");
            }
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                    System.out.println("✅ Connection closed");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}