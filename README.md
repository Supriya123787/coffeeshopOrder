# Coffee Shop Order System

Java console application using JDBC and MySQL. It adds, reads, updates and deletes coffee shop products, and places orders with the bill calculated automatically.

## Technologies
- Java 8
- Maven
- JDBC
- MySQL 8

## Setup
1. Create the database and tables:
   ```sql
   CREATE DATABASE coffeeshop;
   USE coffeeshop;

   CREATE TABLE product (
     id INT PRIMARY KEY AUTO_INCREMENT,
     name VARCHAR(100),
     price DOUBLE
   );

   CREATE TABLE orders (
     id INT PRIMARY KEY AUTO_INCREMENT,
     productId INT,
     quantity INT,
     total DOUBLE,
     FOREIGN KEY (productId) REFERENCES product(id)
   );
   ```
2. Open `DBConnection.java` and replace `YOUR_PASSWORD` with your MySQL password.
3. Run `MainApp.java`.

## Project structure
- `entity`: Product, Order
- `dao`: ProductDAO, OrderDAO
- `service`: OrderService
- `util`: DBConnection
- `main`: MainApp
