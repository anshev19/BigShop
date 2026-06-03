CREATE TABLE IF NOT EXISTS Customers(
    id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    email VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS Orders(
    id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    cost DECIMAL,
    status VARCHAR(64),
    customer_id UUID,
    FOREIGN KEY (customer_id) REFERENCES Customers(id)
       ON DELETE CASCADE
       ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS Products(
    id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    product_name VARCHAR(64),
    product_description VARCHAR(255),
    cost DECIMAL,
    quantity_in_stock INTEGER
);

INSERT INTO Customers(first_name, last_name, email) VALUES('Vasya', 'Ivanov', 'vasya@mail.ru');
INSERT INTO Customers(first_name, last_name, email) VALUES('Natasha', 'Petrova', 'natasha@mail.ru');
INSERT INTO Customers(first_name, last_name, email) VALUES('Petya', 'Ivanov', 'petya@mail.ru');
INSERT INTO Customers(first_name, last_name, email) VALUES('Marina', 'Petrova', 'marina@mail.ru');

INSERT INTO Products(product_name, product_description, cost, quantity_in_stock) VALUES('Notebook', 'Intel Core i7', 100000.0, 5);
INSERT INTO Products(product_name, product_description, cost, quantity_in_stock) VALUES('Smartphone', 'Samsung', 50000.0, 8);
INSERT INTO Products(product_name, product_description, cost, quantity_in_stock) VALUES('Earphones', 'Sony', 8000.0, 10);