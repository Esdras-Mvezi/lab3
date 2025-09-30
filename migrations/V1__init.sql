-- ============================================
-- Migração V1: Criar tabela de produtos
-- ============================================

CREATE TABLE IF NOT EXISTS product (
    -- Chave primária UUID (gerada automaticamente)
                                       id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    -- Informações básicas do produto
    name VARCHAR(120) NOT NULL,
    description TEXT,
    sku VARCHAR(255) NOT NULL UNIQUE,

    -- Preço e estoque
    price NUMERIC(15,2) NOT NULL CHECK (price >= 0),
    stock INT NOT NULL CHECK (stock >= 0),

    -- Moeda
    currency CHAR(3) NOT NULL DEFAULT 'EUR',

    -- Timestamps
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );

-- Índice para busca rápida por SKU
CREATE INDEX idx_product_sku ON product(sku);

-- Índice para busca por nome
CREATE INDEX idx_product_name ON product(name);