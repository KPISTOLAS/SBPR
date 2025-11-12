-- Sample data for users and customers

INSERT INTO users (username, email, password_hash, full_name, gender)
VALUES
    ('jdoe', 'john.doe@example.com', 'hashed_password_1', 'John Doe', 'Male'),
    ('asmith', 'anna.smith@example.com', 'hashed_password_2', 'Anna Smith', 'Female'),
    ('mgarcia', 'maria.garcia@example.com', 'hashed_password_3', 'Maria Garcia', 'Female')
ON CONFLICT (username) DO NOTHING;

INSERT INTO customers (user_id, phone, address)
VALUES
    (
        (SELECT id FROM users WHERE username = 'jdoe'),
        '+1-202-555-0101',
        '123 Maple Street, Springfield'
    ),
    (
        (SELECT id FROM users WHERE username = 'asmith'),
        '+1-202-555-0115',
        '456 Oak Avenue, Riverton'
    ),
    (
        (SELECT id FROM users WHERE username = 'mgarcia'),
        '+1-202-555-0198',
        '789 Pine Road, Lakeside'
    )
ON CONFLICT DO NOTHING;

