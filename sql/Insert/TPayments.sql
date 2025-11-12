-- Sample data for payments and shipments

INSERT INTO payments (order_id, payment_date, payment_method, amount)
SELECT
    o.id,
    TIMESTAMP '2024-05-03 09:20:00',
    'credit_card',
    699.99
FROM orders o
WHERE o.order_date = TIMESTAMP '2024-05-03 09:15:00'
  AND NOT EXISTS (
      SELECT 1
      FROM payments p
      WHERE p.order_id = o.id
  );

INSERT INTO payments (order_id, payment_date, payment_method, amount)
SELECT
    o.id,
    TIMESTAMP '2024-05-04 15:00:00',
    'paypal',
    99.98
FROM orders o
WHERE o.order_date = TIMESTAMP '2024-05-04 14:45:00'
  AND NOT EXISTS (
      SELECT 1
      FROM payments p
      WHERE p.order_id = o.id
  );

INSERT INTO shipments (
    order_id,
    shipment_date,
    address,
    city,
    state,
    country,
    zip_code,
    status
)
SELECT
    o.id,
    TIMESTAMP '2024-05-04 08:30:00',
    '123 Maple Street',
    'Springfield',
    'IL',
    'USA',
    '62701',
    'shipped'
FROM orders o
JOIN customers c ON c.id = o.customer_id
JOIN users u ON u.id = c.user_id
WHERE u.username = 'jdoe'
  AND NOT EXISTS (
      SELECT 1
      FROM shipments s
      WHERE s.order_id = o.id
  );

INSERT INTO shipments (
    order_id,
    shipment_date,
    address,
    city,
    state,
    country,
    zip_code,
    status
)
SELECT
    o.id,
    NULL,
    '456 Oak Avenue',
    'Riverton',
    'CA',
    'USA',
    '96001',
    'processing'
FROM orders o
JOIN customers c ON c.id = o.customer_id
JOIN users u ON u.id = c.user_id
WHERE u.username = 'asmith'
  AND NOT EXISTS (
      SELECT 1
      FROM shipments s
      WHERE s.order_id = o.id
  );

