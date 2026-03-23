-- Insert default admin user
-- Password: admin123 (BCrypt hash)
INSERT INTO users (id, name, email, password, role, created_at)
VALUES (
    NEWID(),
    N'Admin User',
    N'admin@foodapp.com',
    N'$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
    N'ADMIN',
    GETDATE()
);
