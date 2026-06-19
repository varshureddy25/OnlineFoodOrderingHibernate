# Online Food Ordering System

## Project Overview

The Online Food Ordering System is a Java-based application developed using Hibernate ORM and MySQL Database. The system allows customers' food orders to be stored, managed, updated, and deleted efficiently through CRUD (Create, Read, Update, Delete) operations.

Hibernate is used as the Object Relational Mapping (ORM) framework to simplify database interactions and map Java objects to relational database tables.

---

## Features

* Place new food orders
* View all orders
* Update order status
* Cancel/Delete orders
* Menu-driven console application
* MySQL database integration using Hibernate

---

## Technologies Used

* Java
* Hibernate ORM 5.6.15.Final
* MySQL Database
* Maven
* Eclipse IDE

---

## Entity: Order

### Attributes

| Attribute    | Description       |
| ------------ | ----------------- |
| orderId      | Primary Key       |
| customerName | Customer Name     |
| foodItem     | Ordered Food Item |
| quantity     | Quantity Ordered  |
| totalAmount  | Total Bill Amount |
| orderDate    | Date of Order     |
| orderStatus  | Order Status      |

---

## Database Configuration

### Database Name

fooddb

### Table Structure

```sql
CREATE DATABASE fooddb;

USE fooddb;

CREATE TABLE orders(
    orderId INT PRIMARY KEY,
    customerName VARCHAR(100),
    foodItem VARCHAR(100),
    quantity INT,
    totalAmount DOUBLE,
    orderDate VARCHAR(20),
    orderStatus VARCHAR(30)
);
```

---

## Project Structure

src/main/java

* com.food.entity

  * Order.java

* com.food.main

  * MainApp.java

src/main/resources

* hibernate.cfg.xml

---

## CRUD Operations

### Create

Place a new food order.

### Read

Display all customer orders.

### Update

Modify the order status (Preparing, Out for Delivery, Delivered, etc.).

### Delete

Cancel or remove an order using Order ID.

---

## How to Run

1. Create the MySQL database and table.
2. Configure database credentials in `hibernate.cfg.xml`.
3. Import the project into Eclipse.
4. Update Maven dependencies.
5. Run `MainApp.java`.
6. Choose options from the menu to perform operations.

---

## Sample Menu

```text
===== Online Food Ordering System =====

1. Place Order
2. View Orders
3. Update Order Status
4. Cancel Order
5. Exit
```

---

## Learning Outcomes

* Understanding Hibernate ORM concepts
* Mapping Java classes to database tables
* Performing CRUD operations using Hibernate
* Managing transactions and sessions
* Integrating Java applications with MySQL
* Developing real-world database applications

---

## Author

Varshitha Reddy Yampalla
