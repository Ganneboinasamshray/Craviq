USE craviq;

ALTER TABLE products
MODIFY COLUMN cost_price DECIMAL(10,2) NULL;
SHOW COLUMNS FROM products LIKE 'cost_price';