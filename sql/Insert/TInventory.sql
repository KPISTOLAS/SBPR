-- Sample data for suppliers and product supplier relationships

INSERT INTO suppliers (name, contact_info)
VALUES
    ('Global Tech Supplies', 'contact@globaltechsupplies.com | +1-415-555-0123'),
    ('Fashion Source Co.', 'hello@fashionsource.com | +1-212-555-0456')
ON CONFLICT DO NOTHING;

INSERT INTO product_suppliers (product_id, supplier_id, purchase_price, units_supplied)
SELECT
    p.id,
    s.id,
    480.00,
    100
FROM products p
JOIN suppliers s ON s.name = 'Global Tech Supplies'
WHERE p.title = 'Aurora X1 Smartphone'
  AND NOT EXISTS (
      SELECT 1
      FROM product_suppliers ps
      WHERE ps.product_id = p.id
        AND ps.supplier_id = s.id
  );

INSERT INTO product_suppliers (product_id, supplier_id, purchase_price, units_supplied)
SELECT
    p.id,
    s.id,
    32.00,
    200
FROM products p
JOIN suppliers s ON s.name = 'Fashion Source Co.'
WHERE p.title = 'ComfyFit Hoodie'
  AND NOT EXISTS (
      SELECT 1
      FROM product_suppliers ps
      WHERE ps.product_id = p.id
        AND ps.supplier_id = s.id
  );

