-- Users table
CREATE TABLE users (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    name NVARCHAR(100) NOT NULL,
    email NVARCHAR(255) NOT NULL UNIQUE,
    password NVARCHAR(255) NOT NULL,
    role NVARCHAR(50) NOT NULL,
    phone NVARCHAR(20),
    created_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_user_email ON users(email);

-- Restaurants table
CREATE TABLE restaurants (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    name NVARCHAR(255) NOT NULL,
    description NVARCHAR(MAX),
    category NVARCHAR(100),
    delivery_fee DECIMAL(10,2) NOT NULL DEFAULT 0,
    minimum_order_value DECIMAL(10,2) NOT NULL DEFAULT 0,
    is_open BIT NOT NULL DEFAULT 1,
    owner_id UNIQUEIDENTIFIER NOT NULL REFERENCES users(id),
    image_url NVARCHAR(500),
    created_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_restaurant_owner ON restaurants(owner_id);

-- Products table
CREATE TABLE products (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    restaurant_id UNIQUEIDENTIFIER NOT NULL REFERENCES restaurants(id) ON DELETE CASCADE,
    name NVARCHAR(255) NOT NULL,
    description NVARCHAR(MAX),
    price DECIMAL(10,2) NOT NULL,
    image_url NVARCHAR(500),
    category NVARCHAR(100),
    is_available BIT NOT NULL DEFAULT 1,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_product_restaurant ON products(restaurant_id);

-- Coupons table
CREATE TABLE coupons (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    code NVARCHAR(50) NOT NULL UNIQUE,
    type NVARCHAR(50) NOT NULL,
    discount_value DECIMAL(10,2) NOT NULL,
    min_order_value DECIMAL(10,2),
    max_discount DECIMAL(10,2),
    expiration_date DATETIME2,
    usage_limit INT,
    usage_per_user_limit INT,
    is_active BIT NOT NULL DEFAULT 1,
    restaurant_id UNIQUEIDENTIFIER REFERENCES restaurants(id) ON DELETE CASCADE,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

CREATE UNIQUE INDEX idx_coupon_code ON coupons(code);
CREATE INDEX idx_coupon_restaurant ON coupons(restaurant_id);

-- Orders table
CREATE TABLE orders (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    user_id UNIQUEIDENTIFIER NOT NULL REFERENCES users(id),
    restaurant_id UNIQUEIDENTIFIER NOT NULL REFERENCES restaurants(id),
    status NVARCHAR(50) NOT NULL DEFAULT 'CREATED',
    subtotal DECIMAL(10,2) NOT NULL DEFAULT 0,
    delivery_fee DECIMAL(10,2) NOT NULL DEFAULT 0,
    discount DECIMAL(10,2) NOT NULL DEFAULT 0,
    total DECIMAL(10,2) NOT NULL DEFAULT 0,
    coupon_id UNIQUEIDENTIFIER REFERENCES coupons(id),
    created_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_order_user ON orders(user_id);
CREATE INDEX idx_order_restaurant ON orders(restaurant_id);
CREATE INDEX idx_order_status ON orders(status);

-- Order items table
CREATE TABLE order_items (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    order_id UNIQUEIDENTIFIER NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    product_id UNIQUEIDENTIFIER NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

-- Coupon usages table
CREATE TABLE coupon_usages (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    coupon_id UNIQUEIDENTIFIER NOT NULL REFERENCES coupons(id),
    user_id UNIQUEIDENTIFIER NOT NULL REFERENCES users(id),
    order_id UNIQUEIDENTIFIER NOT NULL REFERENCES orders(id),
    used_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_coupon_usage_coupon ON coupon_usages(coupon_id);
CREATE INDEX idx_coupon_usage_user ON coupon_usages(user_id);

-- Payments table
CREATE TABLE payments (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    order_id UNIQUEIDENTIFIER NOT NULL REFERENCES orders(id),
    method NVARCHAR(50) NOT NULL,
    status NVARCHAR(50) NOT NULL DEFAULT 'PENDING',
    transaction_id NVARCHAR(255),
    created_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_payment_order ON payments(order_id);

-- Deliveries table
CREATE TABLE deliveries (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    order_id UNIQUEIDENTIFIER NOT NULL REFERENCES orders(id),
    driver_id UNIQUEIDENTIFIER REFERENCES users(id),
    address NVARCHAR(MAX),
    status NVARCHAR(50) NOT NULL DEFAULT 'PENDING',
    created_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_delivery_order ON deliveries(order_id);
