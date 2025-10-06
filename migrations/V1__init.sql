CREATE TABLE IF NOT EXISTS product (
                                       id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    name VARCHAR(120) NOT NULL,
    description TEXT,
    sku VARCHAR(255) NOT NULL UNIQUE,

    price NUMERIC(15,2) NOT NULL CHECK (price >= 0),
    stock INT NOT NULL CHECK (stock >= 0),

    currency CHAR(3) NOT NULL DEFAULT 'EUR',

    created_at TIMESTAMPTZ DEFAULT now(),
    updated_at TIMESTAMPTZ DEFAULT now()
    );