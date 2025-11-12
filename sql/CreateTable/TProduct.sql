CREATE TABLE categories (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    parent_id INTEGER REFERENCES categories(id),
    status VARCHAR(20) DEFAULT 'active'
);

CREATE TABLE brands (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL
);

CREATE TABLE attributes (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL            
);

CREATE TABLE attribute_values (
    id SERIAL PRIMARY KEY,
    attribute_id INTEGER REFERENCES attributes(id),
    value VARCHAR(50) NOT NULL                  
);

CREATE TABLE products (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    brand_id INTEGER REFERENCES brands(id),
    category_id INTEGER REFERENCES categories(id),
    description TEXT,
    original_price NUMERIC(10,2) NOT NULL,
    sale_price NUMERIC(10,2),
    thumbnail VARCHAR(255),
    status VARCHAR(20) DEFAULT 'active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE product_variants (
    id SERIAL PRIMARY KEY,
    product_id INTEGER REFERENCES products(id),
    sku VARCHAR(50) UNIQUE NOT NULL,
    price NUMERIC(10,2),
    stock INTEGER NOT NULL
);

CREATE TABLE product_variant_attributes (
    id SERIAL PRIMARY KEY,
    product_variant_id INTEGER REFERENCES product_variants(id),
    attribute_value_id INTEGER REFERENCES attribute_values(id)
);