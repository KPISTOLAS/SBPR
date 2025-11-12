-- Sample data for cart and order tables

INSERT INTO carts (customer_id, created_at)
SELECT
    c.id,
    TIMESTAMP '2024-05-01 10:00:00'
FROM customers c
JOIN users u ON u.id = c.user_id
WHERE u.username = 'jdoe'
  AND NOT EXISTS (
      SELECT 1
      FROM carts existing
      WHERE existing.customer_id = c.id
        AND existing.created_at = TIMESTAMP '2024-05-01 10:00:00'
  );

INSERT INTO carts (customer_id, created_at)
SELECT
    c.id,
    TIMESTAMP '2024-05-02 12:30:00'
FROM customers c
JOIN users u ON u.id = c.user_id
WHERE u.username = 'asmith'
  AND NOT EXISTS (
      SELECT 1
      FROM carts existing
      WHERE existing.customer_id = c.id
        AND existing.created_at = TIMESTAMP '2024-05-02 12:30:00'
  );

INSERT INTO cart_items (cart_id, product_variant_id, quantity)
SELECT
    (SELECT id FROM carts WHERE customer_id = c.id AND created_at = TIMESTAMP '2024-05-01 10:00:00'),
    (SELECT id FROM product_variants WHERE sku = 'AUR-X1-BLK-128'),
    1
FROM customers c
JOIN users u ON u.id = c.user_id
WHERE u.username = 'jdoe'
  AND NOT EXISTS (
      SELECT 1
      FROM cart_items ci
      WHERE ci.cart_id = (SELECT id FROM carts WHERE customer_id = c.id AND created_at = TIMESTAMP '2024-05-01 10:00:00')
        AND ci.product_variant_id = (SELECT id FROM product_variants WHERE sku = 'AUR-X1-BLK-128')
  );

INSERT INTO cart_items (cart_id, product_variant_id, quantity)
SELECT
    (SELECT id FROM carts WHERE customer_id = c.id AND created_at = TIMESTAMP '2024-05-02 12:30:00'),
    (SELECT id FROM product_variants WHERE sku = 'CF-HOODIE-BLK-M'),
    2
FROM customers c
JOIN users u ON u.id = c.user_id
WHERE u.username = 'asmith'
  AND NOT EXISTS (
      SELECT 1
      FROM cart_items ci
      WHERE ci.cart_id = (SELECT id FROM carts WHERE customer_id = c.id AND created_at = TIMESTAMP '2024-05-02 12:30:00')
        AND ci.product_variant_id = (SELECT id FROM product_variants WHERE sku = 'CF-HOODIE-BLK-M')
  );

INSERT INTO orders (customer_id, order_date, status, total_price)
SELECT
    c.id,
    TIMESTAMP '2024-05-03 09:15:00',
    'paid',
    699.99
FROM customers c
JOIN users u ON u.id = c.user_id
WHERE u.username = 'jdoe'
  AND NOT EXISTS (
      SELECT 1
      FROM orders o
      WHERE o.customer_id = c.id
        AND o.order_date = TIMESTAMP '2024-05-03 09:15:00'
  );

INSERT INTO orders (customer_id, order_date, status, total_price)
SELECT
    c.id,
    TIMESTAMP '2024-05-04 14:45:00',
    'processing',
    99.98
FROM customers c
JOIN users u ON u.id = c.user_id
WHERE u.username = 'asmith'
  AND NOT EXISTS (
      SELECT 1
      FROM orders o
      WHERE o.customer_id = c.id
        AND o.order_date = TIMESTAMP '2024-05-04 14:45:00'
  );

INSERT INTO order_items (order_id, product_variant_id, quantity, price)
SELECT
    (SELECT id FROM orders WHERE customer_id = c.id AND order_date = TIMESTAMP '2024-05-03 09:15:00'),
    (SELECT id FROM product_variants WHERE sku = 'AUR-X1-BLK-128'),
    1,
    699.99
FROM customers c
JOIN users u ON u.id = c.user_id
WHERE u.username = 'jdoe'
  AND NOT EXISTS (
      SELECT 1
      FROM order_items oi
      WHERE oi.order_id = (SELECT id FROM orders WHERE customer_id = c.id AND order_date = TIMESTAMP '2024-05-03 09:15:00')
        AND oi.product_variant_id = (SELECT id FROM product_variants WHERE sku = 'AUR-X1-BLK-128')
  );

INSERT INTO order_items (order_id, product_variant_id, quantity, price)
SELECT
    (SELECT id FROM orders WHERE customer_id = c.id AND order_date = TIMESTAMP '2024-05-04 14:45:00'),
    (SELECT id FROM product_variants WHERE sku = 'CF-HOODIE-BLK-M'),
    2,
    49.99
FROM customers c
JOIN users u ON u.id = c.user_id
WHERE u.username = 'asmith'
  AND NOT EXISTS (
      SELECT 1
      FROM order_items oi
      WHERE oi.order_id = (SELECT id FROM orders WHERE customer_id = c.id AND order_date = TIMESTAMP '2024-05-04 14:45:00')
        AND oi.product_variant_id = (SELECT id FROM product_variants WHERE sku = 'CF-HOODIE-BLK-M')
  );

