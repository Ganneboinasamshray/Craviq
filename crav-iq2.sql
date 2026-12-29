USE craviq;
-- Provisional selling price for Regular Coffee
SET @regular_coffee_price = 29.00;

-- Insert only products that are not already present
INSERT INTO products
(name, description, category, size, selling_price, cost_price, available)

SELECT m.name, m.name, m.category, m.size,
       m.selling_price, NULL, 1
FROM (

    -- CHOCOLATE TREATS (4)

    SELECT 'Scoopable Cookie' AS name,
           'Chocolate Treats' AS category,
           'Regular' AS size,
           59.00 AS selling_price

    UNION ALL SELECT 'Chocolate Puddle Cake', 'Chocolate Treats', 'Regular', 69
    UNION ALL SELECT 'Chocolate Loaded Strawberries', 'Chocolate Treats', 'Regular', 99
    UNION ALL SELECT 'Hot Chocolate', 'Chocolate Treats', 'Regular', 89

    -- CHOCOLATE BOWLS (12)

    UNION ALL SELECT 'Classic Chocolate Bowl', 'Chocolate Bowls', 'Small', 79
    UNION ALL SELECT 'Classic Chocolate Bowl', 'Chocolate Bowls', 'Medium', 119

    UNION ALL SELECT 'Dark Chocolate Bowl', 'Chocolate Bowls', 'Small', 89
    UNION ALL SELECT 'Dark Chocolate Bowl', 'Chocolate Bowls', 'Medium', 129

    UNION ALL SELECT 'Double Chocolate Bowl', 'Chocolate Bowls', 'Small', 99
    UNION ALL SELECT 'Double Chocolate Bowl', 'Chocolate Bowls', 'Medium', 139

    UNION ALL SELECT 'Triple Chocolate Bowl', 'Chocolate Bowls', 'Small', 109
    UNION ALL SELECT 'Triple Chocolate Bowl', 'Chocolate Bowls', 'Medium', 149

    UNION ALL SELECT 'Oreo Chocolate Bowl', 'Chocolate Bowls', 'Small', 129
    UNION ALL SELECT 'Oreo Chocolate Bowl', 'Chocolate Bowls', 'Medium', 159

    UNION ALL SELECT 'KitKat Chocolate Bowl', 'Chocolate Bowls', 'Small', 129
    UNION ALL SELECT 'KitKat Chocolate Bowl', 'Chocolate Bowls', 'Medium', 169

    -- MINI WAFFLES (6)

    UNION ALL SELECT 'Double Chocolate Waffle', 'Mini Waffles', 'Regular', 49
    UNION ALL SELECT 'Nutella Waffle', 'Mini Waffles', 'Regular', 59
    UNION ALL SELECT 'Triple Chocolate Waffle', 'Mini Waffles', 'Regular', 59
    UNION ALL SELECT 'Waffle with Vanilla Ice Cream', 'Mini Waffles', 'Regular', 69
    UNION ALL SELECT 'Waffle with Chocolate Ice Cream', 'Mini Waffles', 'Regular', 79
    UNION ALL SELECT 'Animal Face Waffle (5 pcs, with dip)', 'Mini Waffles', 'Regular', 89

    -- MAGGIE MOMENTS (3)

    UNION ALL SELECT 'Classic Maggie', 'Maggie Moments', 'Regular', 49
    UNION ALL SELECT 'Spicy Garlic Maggie', 'Maggie Moments', 'Regular', 59
    UNION ALL SELECT 'Cheese Maggie', 'Maggie Moments', 'Regular', 79

    -- PASTA DELIGHTS (2)

    UNION ALL SELECT 'Regular Pasta', 'Pasta Delights', 'Regular', 99
    UNION ALL SELECT 'Creamy Pasta', 'Pasta Delights', 'Regular', 119

    -- FRIES (2)

    UNION ALL SELECT 'Classic Fries', 'Fries', 'Regular', 79
    UNION ALL SELECT 'Peri Peri Fries', 'Fries', 'Regular', 89

    -- TIRAMISU (2)

    UNION ALL SELECT 'Classic Tiramisu', 'Tiramisu', 'Regular', 99
    UNION ALL SELECT 'Chocolate Tiramisu', 'Tiramisu', 'Regular', 129

    -- COFFEE (6)

    UNION ALL SELECT 'Regular Coffee', 'Coffee', 'Regular', @regular_coffee_price
    UNION ALL SELECT 'Black Coffee', 'Coffee', 'Regular', 39
    UNION ALL SELECT 'Double Shot Espresso', 'Coffee', 'Regular', 49
    UNION ALL SELECT 'Latte', 'Coffee', 'Regular', 69
    UNION ALL SELECT 'Cappuccino', 'Coffee', 'Regular', 79
    UNION ALL SELECT 'Cold Coffee', 'Coffee', 'Regular', 89

) AS m

-- Prevent insertion of existing products
WHERE NOT EXISTS (
    SELECT 1
    FROM products p
    WHERE p.name = m.name
      AND p.category = m.category
      AND p.size = m.size
);