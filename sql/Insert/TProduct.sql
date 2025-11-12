-- Sample data for product-related tables

INSERT INTO categories (name, description, parent_id, status)
VALUES
    ('Electronics', 'Devices and gadgets', NULL, 'active'),
    ('Apparel', 'Clothing and accessories', NULL, 'active')
ON CONFLICT DO NOTHING;

INSERT INTO categories (name, description, parent_id, status)
SELECT
    'Smartphones',
    'Mobile phones and accessories',
    c.id,
    'active'
FROM categories c
WHERE c.name = 'Electronics'
  AND NOT EXISTS (
      SELECT 1 FROM categories WHERE name = 'Smartphones'
  );

INSERT INTO brands (name)
VALUES
    ('TechNova'),
    ('FashionHub')
ON CONFLICT DO NOTHING;

INSERT INTO attributes (name)
VALUES
    ('Color'),
    ('Size')
ON CONFLICT DO NOTHING;

INSERT INTO attribute_values (attribute_id, value)
SELECT a.id, 'Black'
FROM attributes a
WHERE a.name = 'Color'
  AND NOT EXISTS (
      SELECT 1 FROM attribute_values av
      WHERE av.attribute_id = a.id AND av.value = 'Black'
  );

INSERT INTO attribute_values (attribute_id, value)
SELECT a.id, 'Blue'
FROM attributes a
WHERE a.name = 'Color'
  AND NOT EXISTS (
      SELECT 1 FROM attribute_values av
      WHERE av.attribute_id = a.id AND av.value = 'Blue'
  );

INSERT INTO attribute_values (attribute_id, value)
SELECT a.id, 'Small'
FROM attributes a
WHERE a.name = 'Size'
  AND NOT EXISTS (
      SELECT 1 FROM attribute_values av
      WHERE av.attribute_id = a.id AND av.value = 'Small'
  );

INSERT INTO attribute_values (attribute_id, value)
SELECT a.id, 'Medium'
FROM attributes a
WHERE a.name = 'Size'
  AND NOT EXISTS (
      SELECT 1 FROM attribute_values av
      WHERE av.attribute_id = a.id AND av.value = 'Medium'
  );

INSERT INTO products (
    title,
    brand_id,
    category_id,
    description,
    original_price,
    sale_price,
    thumbnail,
    status
)
VALUES
    (
        'Aurora X1 Smartphone',
        (SELECT id FROM brands WHERE name = 'TechNova'),
        (SELECT id FROM categories WHERE name = 'Smartphones'),
        'Flagship smartphone with AMOLED display and 5G connectivity.',
        699.99,
        649.99,
        'aurora-x1.jpg',
        'active'
    ),
    (
        'ComfyFit Hoodie',
        (SELECT id FROM brands WHERE name = 'FashionHub'),
        (SELECT id FROM categories WHERE name = 'Apparel'),
        'Soft fleece hoodie available in multiple colors.',
        59.99,
        49.99,
        'comfyfit-hoodie.jpg',
        'active'
    )
ON CONFLICT DO NOTHING;

INSERT INTO product_variants (
    product_id,
    sku,
    price,
    stock
)
VALUES
    (
        (SELECT id FROM products WHERE title = 'Aurora X1 Smartphone'),
        'AUR-X1-BLK-128',
        699.99,
        50
    ),
    (
        (SELECT id FROM products WHERE title = 'Aurora X1 Smartphone'),
        'AUR-X1-BLU-256',
        749.99,
        35
    ),
    (
        (SELECT id FROM products WHERE title = 'ComfyFit Hoodie'),
        'CF-HOODIE-BLK-M',
        49.99,
        120
    )
ON CONFLICT (sku) DO NOTHING;

INSERT INTO product_variant_attributes (
    product_variant_id,
    attribute_value_id
)
SELECT
    pv.id,
    av.id
FROM product_variants pv
JOIN products p ON p.id = pv.product_id
JOIN attribute_values av ON (
    (p.title = 'Aurora X1 Smartphone' AND pv.sku = 'AUR-X1-BLK-128' AND av.value = 'Black')
    OR (p.title = 'Aurora X1 Smartphone' AND pv.sku = 'AUR-X1-BLU-256' AND av.value = 'Blue')
    OR (p.title = 'ComfyFit Hoodie' AND pv.sku = 'CF-HOODIE-BLK-M' AND av.value = 'Black')
)
WHERE NOT EXISTS (
    SELECT 1
    FROM product_variant_attributes pva
    WHERE pva.product_variant_id = pv.id
      AND pva.attribute_value_id = av.id
);

INSERT INTO product_variant_attributes (
    product_variant_id,
    attribute_value_id
)
SELECT
    pv.id,
    av.id
FROM product_variants pv
JOIN products p ON p.id = pv.product_id
JOIN attribute_values av ON (
    (p.title = 'ComfyFit Hoodie' AND pv.sku = 'CF-HOODIE-BLK-M' AND av.value = 'Medium')
)
WHERE NOT EXISTS (
    SELECT 1
    FROM product_variant_attributes pva
    WHERE pva.product_variant_id = pv.id
      AND pva.attribute_value_id = av.id
);

