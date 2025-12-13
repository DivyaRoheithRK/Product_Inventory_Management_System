CREATE TABLE products (
    product_id NUMBER PRIMARY KEY,
    product_name VARCHAR2(50),
    quantity NUMBER,
    price NUMBER
);

CREATE SEQUENCE product_seq START WITH 1 INCREMENT BY 1;
