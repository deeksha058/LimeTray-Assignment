# Backend Service

A scalable backend service built with **Java 17, Spring Boot 3.5.5, MySQL**, and an **in-memory queue**.

---

## 🚀 Features
- Place an order (customer name, items, total amount, order time).
- Fetch all orders with **pagination**.
- Get order status and update it manually.
- Asynchronous order processing using a **BlockingQueue** + background consumer.
- Validation and centralized exception handling.
- Service layer + DTO abstraction following Spring best practices.

---

## 🛠️ Tech Stack
- **Java 17**
- **Spring Boot 3.5.5**
- **MySQL**
- **Maven**
- **BlockingQueue (simulated with in-memory queue)**

## 🛠️ Dependencies
- **Lombok**
- **Spring Web**
- **Spring JPA**
- **Validation**
- **MySQL Connector/J**

---

## ⚙️ Setup Instructions

### 1. Download Repo
```bash
Open in any IDE - IntelliJ IDEA or Eclipse (make sure there is no version mismatch)
```

### 2. Configure MySQL
```bash
Create a database:
CREATE DATABASE (database_name);

Update src/main/resources/application.properties:
spring.datasource.url=jdbc:mysql://localhost:3306/database_name
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Run the app
```bash
App starts at: http://localhost:8080
```

## 📌 API Endpoints

### 1. Place Order
POST - http://localhost:8080/orders

Request: 
```bash
{
    "customerName" : "Deeksha Jindal",
    "items" :"Dosa",
    "totalAmount" : 1
}
```
Response:
```bash
{
    "id": 8,
    "customerName": "Deeksha Jindal",
    "items": "Dosa",
    "totalAmount": 1.0,
    "orderTime": "2025-09-16T18:10:00.83987",
    "status": "pending"
}
```


### 2. GET Order
GET - http://localhost:8080/orders?page=0&size=6

Response:
```bash
[
    {
        "id": 1,
        "customerName": "Deeksha Jindal",
        "items": "Idli",
        "totalAmount": 1.0,
        "orderTime": "2025-09-16T16:05:26.92404",
        "status": "pending"
    },
    {
        "id": 2,
        "customerName": "Deeksha Jindal",
        "items": "Idli",
        "totalAmount": 1.0,
        "orderTime": "2025-09-16T16:06:40.02949",
        "status": "pending"
    },
    {
        "id": 3,
        "customerName": "Deeksha Jindal",
        "items": "Idli",
        "totalAmount": 1.0,
        "orderTime": "2025-09-16T16:06:41.005775",
        "status": "pending"
    }
]
```

### 3. Get OrderStatus
GET - http://localhost:8080/orders/11/status

Response:
```bash
pending
```

### 4. Update Order Status
PUT - http://localhost:8080/orders/1/status

Request:
```bash
{
    "status" : "processed"
}
```
Response:
```bash
{
    "id": 1,
    "customerName": "Deeksha Jindal",
    "items": "Idli",
    "totalAmount": 1.0,
    "orderTime": "2025-09-16T16:05:26.92404",
    "status": "processed"
}
```
## Database Table
```bash
+--------+--------------+----+----------------------------+----------------+-------+
| status | total_amount | id | order_time                 | customer_name  | items |
+--------+--------------+----+----------------------------+----------------+-------+
|      2 |            1 |  1 | 2025-09-16 18:28:58.032932 | Deeksha Jindal | Dosa  |
|      1 |            1 |  2 | 2025-09-16 18:29:01.960599 | Deeksha Jindal | Dosa  |
+--------+--------------+----+----------------------------+----------------+-------+
```