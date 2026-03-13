-- Create Prices table with proper constraints and types
CREATE TABLE prices (
    -- Primary key for prices table - initial name was price_list
    price_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    brand_id INT NOT NULL,
    product_id BIGINT NOT NULL,
    start_date TIMESTAMP NOT NULL,
    end_date TIMESTAMP NOT NULL,
    priority INT NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    currency VARCHAR(3) NOT NULL,
    CONSTRAINT fk_prices_brand FOREIGN KEY (brand_id) REFERENCES brands(id)
);

-- Indexing for performance based on query requirements
CREATE INDEX idx_prices_product_brand ON prices (product_id, brand_id);
