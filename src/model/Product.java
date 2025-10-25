package model;

public class Product {
    private String productId;
    private String productName;
    private String description;
    private double price;
    private double costPrice;
    private int quantity;
    private int minStockLevel;
    private int categoryId;
    private String supplierId;
    private String categoryName;
    private String supplierName;
    
    // Constructors
    public Product() {}
    
    public Product(String productId, String productName, String description, double price, 
                  double costPrice, int quantity, int minStockLevel, int categoryId, String supplierId) {
        this.productId = productId;
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.costPrice = costPrice;
        this.quantity = quantity;
        this.minStockLevel = minStockLevel;
        this.categoryId = categoryId;
        this.supplierId = supplierId;
    }
    
    // Getters and Setters
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public double getCostPrice() { return costPrice; }
    public void setCostPrice(double costPrice) { this.costPrice = costPrice; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public int getMinStockLevel() { return minStockLevel; }
    public void setMinStockLevel(int minStockLevel) { this.minStockLevel = minStockLevel; }
    
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    
    public String getSupplierId() { return supplierId; }
    public void setSupplierId(String supplierId) { this.supplierId = supplierId; }
    
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    
    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }
}