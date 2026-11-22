CREATE TABLE administrators
(
    id        bigserial PRIMARY KEY,
    login     varchar(50)  NOT NULL UNIQUE,
    full_name varchar(100) NOT NULL,
    email     varchar(100) NOT NULL
);

CREATE TABLE categories
(
    id          bigserial PRIMARY KEY,
    name        varchar(100) NOT NULL,
    description varchar(255)
);

CREATE TABLE products
(
    id          bigserial PRIMARY KEY,
    name        varchar(255)   NOT NULL,
    description varchar(1000),
    price       numeric(12, 2) NOT NULL CHECK (price >= 0),
    quantity    integer        NOT NULL DEFAULT 0 CHECK (quantity >= 0),
    category_id bigint
);

CREATE TABLE customers
(
    id          bigserial PRIMARY KEY,
    first_name  varchar(50)  NOT NULL,
    last_name   varchar(50)  NOT NULL,
    email       varchar(100) NOT NULL UNIQUE,
    phone       varchar(20),
    blacklisted boolean      NOT NULL DEFAULT false
);

CREATE TABLE orders
(
    id           bigserial PRIMARY KEY,
    customer_id  bigint         NOT NULL,
    order_date   date           NOT NULL DEFAULT CURRENT_DATE,
    total_amount numeric(12, 2) NOT NULL DEFAULT 0,
    status       varchar(20)    NOT NULL DEFAULT 'NEW'
);

CREATE TABLE order_items
(
    id         bigserial PRIMARY KEY,
    order_id   bigint         NOT NULL,
    product_id bigint         NOT NULL,
    quantity   integer        NOT NULL CHECK (quantity > 0),
    price      numeric(12, 2) NOT NULL
);

CREATE TABLE payments
(
    id           bigserial PRIMARY KEY,
    order_id     bigint         NOT NULL,
    amount       numeric(12, 2) NOT NULL,
    payment_date date           NOT NULL DEFAULT CURRENT_DATE,
    method       varchar(20)    NOT NULL
);

ALTER TABLE products
    ADD CONSTRAINT fk_products_category
        FOREIGN KEY (category_id) REFERENCES categories (id);

ALTER TABLE orders
    ADD CONSTRAINT fk_orders_customer
        FOREIGN KEY (customer_id) REFERENCES customers (id);

ALTER TABLE order_items
    ADD CONSTRAINT fk_order_items_order
        FOREIGN KEY (order_id) REFERENCES orders (id);

ALTER TABLE order_items
    ADD CONSTRAINT fk_order_items_product
        FOREIGN KEY (product_id) REFERENCES products (id);

ALTER TABLE payments
    ADD CONSTRAINT fk_payments_order
        FOREIGN KEY (order_id) REFERENCES orders (id);