USE craviq;
SELECT id, name, category, size,
       selling_price, cost_price, available
FROM products
ORDER BY category, name, size;
SELECT * FROM products;
SELECT COUNT(*) AS total_products
FROM products;
SELECT category, COUNT(*) AS total_products
FROM products
GROUP BY category;

SELECT name, category, size, COUNT(*) AS duplicate_count
FROM products
GROUP BY name, category, size
HAVING COUNT(*) > 1;