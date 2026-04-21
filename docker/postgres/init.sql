-- Postgres init script — creates the four schemas inside the shared database.
-- Runs automatically when the container is first started.

CREATE SCHEMA IF NOT EXISTS customer_schema;
CREATE SCHEMA IF NOT EXISTS restaurant_schema;
CREATE SCHEMA IF NOT EXISTS order_schema;
CREATE SCHEMA IF NOT EXISTS delivery_schema;

-- Grant the app user access to all schemas
GRANT ALL PRIVILEGES ON SCHEMA customer_schema  TO postgres;
GRANT ALL PRIVILEGES ON SCHEMA restaurant_schema TO postgres;
GRANT ALL PRIVILEGES ON SCHEMA order_schema      TO postgres;
GRANT ALL PRIVILEGES ON SCHEMA delivery_schema   TO postgres;
