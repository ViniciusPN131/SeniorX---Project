ALTER TABLE address
ADD CONSTRAINT uq_address_unique
UNIQUE (street, number, complement, city, state, country, zip_code);
