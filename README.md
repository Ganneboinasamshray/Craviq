# CravIQ – Restaurant Ordering, Billing & Analytics System

CravIQ is a backend-focused restaurant management and food ordering system designed to simplify restaurant operations through QR-based ordering, digital billing, product management and business analytics.

The system aims to allow customers to scan a QR code, explore the restaurant menu, add food items to their cart and view their bills. Restaurant administrators will be able to manage products, track expenses, monitor daily sales and analyze monthly business performance.

**Project Status:** Under Active Development 🚧

---

## 🎯 Project Objectives

- Simplify restaurant food ordering using QR codes.
- Provide a digital menu and shopping cart experience.
- Automate billing and order management.
- Support cash and QR-based payment recording.
- Track daily expenses, sales and profits.
- Calculate product-wise profit and profit margins.
- Identify monthly best-selling products.
- Provide useful business insights through sales analytics.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java (JDK 27) | Backend programming |
| Spring Boot | Backend application framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM and database mapping |
| MySQL | Relational database |
| Maven | Dependency management and build |
| Postman | API development and testing |
| Antigravity IDE | Development environment |

---

## 🏗️ Backend Architecture

CravIQ follows a layered backend architecture to maintain separation of concerns and make the application easier to maintain.

```text
Client / Postman
       |
       v
Controller Layer
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
Entity Layer
       |
       v
MySQL Database
```

### Architecture Components

- **Controller:** Handles incoming HTTP requests and sends responses.
- **Service:** Contains business logic and application operations.
- **Repository:** Communicates with the database using Spring Data JPA.
- **Entity:** Represents database tables using Java classes.
- **MySQL:** Stores restaurant products and other business information.

---

## 🍽️ Restaurant Menu

The initial menu is based on the Cravio Café menu and contains eight categories.

1. Chocolate Treats
2. Chocolate Bowls
3. Mini Waffles
4. Maggie Moments
5. Pasta Delights
6. Fries
7. Tiramisu
8. Coffee

The menu contains 31 distinct product names and 37 purchasable options, including size variations.

---

## 🚀 Planned Features

### 1. Product Management
- Add new food products.
- View all available products.
- Update product information and prices.
- Delete products.
- Manage product availability.
- Support product sizes and categories.

### 2. QR-Based Food Ordering
- Generate unique QR codes for restaurant tables.
- Allow customers to access the digital menu.
- Display products with prices and descriptions.
- Add and remove items from the cart.
- Calculate the total order amount.

### 3. Billing and Payments
- Generate bills automatically.
- Calculate order totals.
- Support cash payments.
- Support QR-based payments.
- Maintain payment records.

### 4. Expense Management
- Record daily restaurant expenses.
- Categorize expenses.
- Calculate total daily expenses.
- Maintain expense history.

### 5. Daily Business Analytics
- Calculate total daily sales.
- Calculate daily expenses.
- Calculate daily gross profit.
- Calculate product-wise profit.
- Calculate individual product profit margins.

### 6. Monthly Sales Analytics
- Identify the best-selling product.
- Display sales quantities for individual products.
- Track product-wise revenue.
- Analyze monthly sales performance.

---

## 📊 Business Analytics

One of the main objectives of CravIQ is to provide useful financial insights.

The system will calculate:

**Product Profit**

```text
Profit = Selling Price - Cost Price
```

**Product Profit Margin**

```text
Profit Margin = (Profit / Selling Price) * 100
```

**Daily Net Profit**

```text
Net Profit = Total Revenue - Total Expenses
```

*Note: Actual net profit calculations will account for the relevant business costs and expenses.*

---

## 📁 Project Structure

```text
restaurant/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/craviq/restaurant/
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   ├── HealthController.java
│   │   │       │   └── ProductController.java
│   │   │       │
│   │   │       ├── entity/
│   │   │       │   └── Product.java
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   └── ProductRepository.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   └── ProductService.java
│   │   │       │
│   │   │       └── RestaurantApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── .mvn/
├── mvnw
├── mvnw.cmd
└── pom.xml
```

---

## ⚙️ Running the Project Locally

### Prerequisites

- Java JDK 27
- MySQL Server
- Antigravity IDE or another Java IDE
- Postman

### 1. Clone the Repository

```bash
git clone <repository-url>
cd restaurant
```

### 2. Create the MySQL Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE craviq;
```

### 3. Configure Database Credentials

Set the MySQL password as an environment variable rather than storing it directly in the source code.

PowerShell:

```powershell
$env:DB_PASSWORD = "your_mysql_password"
```

Ensure your `application.properties` points to the local `craviq` database.

### 4. Run the Spring Boot Application

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

---

## 🔌 Current API Development

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/health` | Backend health check |
| POST | `/api/products` | Add a product |
| GET | `/api/products` | Retrieve all products |
| GET | `/api/products/{id}` | Retrieve a product by ID |

Product update, deletion and availability operations are also part of the backend implementation.

API testing and database verification are ongoing.

---

## 📌 Development Roadmap

- [x] MySQL database setup
- [x] Spring Boot project initialization
- [x] Backend health-check API
- [x] Product entity implementation
- [x] Product repository implementation
- [x] Product service implementation
- [x] Product controller implementation
- [x] Product update and deletion operations
- [x] Product availability operation
- [ ] Final product API and database verification
- [ ] Complete restaurant menu verification
- [ ] Category management
- [ ] QR code generation
- [ ] Shopping cart management
- [ ] Order management
- [ ] Billing system
- [ ] Payment management
- [ ] Expense management
- [ ] Daily profit and sales analytics
- [ ] Monthly sales analytics
- [ ] Authentication and authorization
- [ ] Testing and frontend integration

---

## 🔮 Future Improvements

- Admin dashboard for restaurant management.
- Customer-friendly mobile-responsive ordering interface.
- Role-based access control.
- Order history and sales reports.
- Improved business analytics and reporting.

---

## 👨‍💻 Development Approach

CravIQ is being developed with a backend-first approach using Java and Spring Boot.

The backend is developed incrementally, with each layer implemented and tested individually before moving to the next module.

The primary focus is on understanding backend architecture, REST API development, database management, business logic and real-world software engineering practices.

---

**CravIQ – Making Restaurant Management Smarter! ☕🍫**
