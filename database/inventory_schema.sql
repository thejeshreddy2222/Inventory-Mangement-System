-- Create database
CREATE DATABASE IF NOT EXISTS inventory_management;
USE inventory_management;

-- Users table for authentication
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('admin', 'manager', 'staff') DEFAULT 'staff',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Suppliers table
CREATE TABLE suppliers (
    supplier_id VARCHAR(10) PRIMARY KEY,
    supplier_name VARCHAR(200) NOT NULL,
    contact_person VARCHAR(100),
    phone VARCHAR(20),
    email VARCHAR(100),
    address TEXT,
    supplier_type VARCHAR(50),
    status ENUM('Active', 'Inactive') DEFAULT 'Active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Categories table
CREATE TABLE categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL,
    description TEXT
);

-- Products table
CREATE TABLE products (
    product_id VARCHAR(10) PRIMARY KEY,
    product_name VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    cost_price DECIMAL(10,2),
    quantity INT DEFAULT 0,
    min_stock_level INT DEFAULT 20,
    category_id INT,
    supplier_id VARCHAR(10),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(category_id),
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
);

-- Customers table
CREATE TABLE customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(200) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Orders table
CREATE TABLE orders (
    order_id VARCHAR(10) PRIMARY KEY,
    customer_id INT,
    order_date DATE NOT NULL,
    total_amount DECIMAL(10,2) DEFAULT 0,
    status ENUM('Pending', 'Processing', 'Completed', 'Cancelled') DEFAULT 'Pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

-- Order items table
CREATE TABLE order_items (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id VARCHAR(10),
    product_id VARCHAR(10),
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

-- Sales table
CREATE TABLE sales (
    sale_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id VARCHAR(10),
    sale_date DATE NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    payment_method ENUM('Cash', 'Card', 'UPI', 'Bank Transfer') DEFAULT 'Cash',
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

-- Insert default admin user
INSERT INTO users (username, password, role) VALUES 
('admin', 'admin123', 'admin');

-- Insert sample categories
INSERT INTO categories (category_name, description) VALUES 
('Electronics', 'Electronic devices and accessories'),
('Furniture', 'Office and home furniture'),
('Stationery', 'Office supplies and stationery'),
('Home Appliances', 'Home and kitchen appliances'),
('Office Supplies', 'General office supplies');

-- Insert sample suppliers
INSERT INTO suppliers (supplier_id, supplier_name, contact_person, phone, email, supplier_type, status) VALUES 
('S001', 'Tech Solutions Inc.', 'John Smith', '+91 98765 43210', 'john@techsolutions.com', 'Electronics', 'Active'),
('S002', 'Office Furniture Co.', 'Sarah Johnson', '+91 98765 43211', 'sarah@officefurniture.co', 'Furniture', 'Active'),
('S003', 'Stationery World', 'Mike Davis', '+91 98765 43212', 'mike@stationeryworld.com', 'Stationery', 'Active');

-- Insert sample products
INSERT INTO products (product_id, product_name, description, price, cost_price, quantity, min_stock_level, category_id, supplier_id) VALUES 
('P001', 'Laptop Dell XPS', 'High-performance business laptop', 45999.00, 38000.00, 45, 5, 1, 'S001'),
('P002', 'Office Chair', 'Ergonomic office chair with lumbar support', 12499.00, 9000.00, 23, 10, 2, 'S002'),
('P003', 'A4 Notebook', 'Premium quality A4 size notebook', 299.00, 150.00, 156, 50, 3, 'S003'),
('P004', 'Wireless Mouse', 'Optical wireless mouse with 2.4GHz receiver', 799.00, 450.00, 89, 20, 1, 'S001');