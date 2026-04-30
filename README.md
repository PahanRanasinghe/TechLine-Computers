# TechLine Computers — Computer Spare Parts Management System

> A full-stack web application for managing computer spare-parts inventory, sales, procurement, warranty claims, and supplier relationships. Built with **Spring Boot 4**, **Thymeleaf**, and **MySQL**.

**Module:** IT2150 — Information Technology Project (Y2S2)

---

## Table of Contents

- [About the Project](#about-the-project)
- [Key Features](#key-features)
- [Technology Stack](#technology-stack)
- [Architecture Overview](#architecture-overview)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
  - [1. Clone the Repository](#1-clone-the-repository)
  - [2. Set Up the Database](#2-set-up-the-database)
  - [3. Configure the Application](#3-configure-the-application)
  - [4. Build and Run](#4-build-and-run)
- [Project Structure](#project-structure)
- [User Roles & Access](#user-roles--access)
- [Modules in Detail](#modules-in-detail)
- [REST API Endpoints](#rest-api-endpoints)
- [Screenshots](#screenshots)
- [Contributing](#contributing)
- [License](#license)

---

## About the Project

**TechLine Computers (Pvt) Ltd** is a Colombo-based retailer specialising in computer spare parts. This system digitises their day-to-day operations — from tracking thousands of spare parts across categories to processing sales, managing supplier purchase orders, handling warranty claims, and providing AI-powered customer support through an integrated chatbot.

---

## Key Features

| Module | Highlights |
|---|---|
| **Inventory Management** | Add / edit / delete products & categories, low-stock alerts, stock-level reports |
| **Sales & Billing** | Shopping cart, checkout flow, invoice PDF generation, sales history & reporting |
| **Supplier Management** | Supplier CRUD, supplier–product catalogue, payment tracking |
| **Procurement** | Purchase order creation, supplier price comparison |
| **Warranty Management** | Warranty claim submission, status tracking (Pending → Approved/Rejected), admin review |
| **Customer Service** | Service ticket submission and tracking |
| **Notifications** | In-app notification centre for low-stock alerts and system events |
| **AI TechBot (Chatbot)** | Hybrid chatbot powered by the local product database + Google Gemini AI for product queries and technical advice |
| **Authentication & Authorisation** | Role-based access (Admin / User) with Spring Security, BCrypt password hashing |
| **Email Service** | Transactional emails for orders, warranty updates, and notifications |
| **PDF Export** | Invoice and report generation using OpenPDF |

---

## Technology Stack

| Layer | Technology |
|---|---|
| **Backend Framework** | Spring Boot 4.0.3 |
| **Language** | Java 21 |
| **Template Engine** | Thymeleaf + Thymeleaf Extras (Spring Security 6 integration) |
| **Database** | MySQL 8+ |
| **ORM** | Spring Data JPA / Hibernate |
| **Security** | Spring Security 6 (form login, role-based access, BCrypt) |
| **Validation** | Jakarta Bean Validation (Hibernate Validator) |
| **PDF Generation** | OpenPDF 1.3.34 |
| **AI Integration** | Google Gemini API |
| **Build Tool** | Maven (with Maven Wrapper) |
| **Other Libraries** | Lombok, Spring Boot DevTools, Spring Mail |

---

## Architecture Overview

The application follows a classic **MVC (Model-View-Controller)** layered architecture:

```
┌─────────────────────────────────────────────────┐
│                  Browser (Client)                │
└────────────────────┬────────────────────────────┘
                     │  HTTP / Thymeleaf
┌────────────────────▼────────────────────────────┐
│              Controllers (13)                    │
│  Home · Store · Cart · Sales · Inventory ·       │
│  Supplier · Warranty · Procurement · Chatbot     │
│  Login · Order · Notification · CustomerWarranty │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│              Services (16)                       │
│  Business logic, email, PDF, AI integration      │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│          Repositories (14) — Spring Data JPA     │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│          MySQL Database                          │
│  techline_spare_parts_db                         │
└─────────────────────────────────────────────────┘
```

---

## Prerequisites

Before you begin, ensure you have the following installed:

- **Java 21** (JDK) — [Download](https://adoptium.net/)
- **MySQL 8.0+** — [Download](https://dev.mysql.com/downloads/)
- **Maven 3.9+** (or use the included Maven Wrapper `./mvnw`)
- **Git** — [Download](https://git-scm.com/)
- *(Optional)* A Google Gemini API key for the TechBot chatbot feature

---

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/PahanRanasinghe/TechLine-Computers.git
cd TechLine-Computers
```

### 2. Set Up the Database

Create the MySQL database and import the seed data:

```sql
CREATE DATABASE techline_spare_parts_db;
```

Then import the provided SQL dump:

```bash
mysql -u root -p techline_spare_parts_db < techline_spare_parts_db.sql
```

> **Note:** A copy of the SQL file is also located at `src/main/resources/techline_spare_parts_db.sql`.

### 3. Configure the Application

Edit `src/main/resources/application.properties` to match your local environment:

```properties
# Database credentials
spring.datasource.url=jdbc:mysql://localhost:3306/techline_spare_parts_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

# (Optional) Gemini AI key for TechBot
gemini.api.key=YOUR_GEMINI_API_KEY
```

> **Important:** Never commit real credentials to version control. Consider using environment variables or a `.env` file for production deployments.

### 4. Build and Run

Using the Maven Wrapper (no Maven installation required):

```bash
# Windows
.\mvnw.cmd spring-boot:run

# macOS / Linux
./mvnw spring-boot:run
```

Or with Maven installed:

```bash
mvn spring-boot:run
```

The application will start on **http://localhost:8080**.

---

## Project Structure

```
TechLineComputersWebApp/
├── src/
│   ├── main/
│   │   ├── java/com/techLine/spareparts/
│   │   │   ├── TechLineComputersApplication.java   # Main entry point
│   │   │   ├── config/                              # Security, data initializers
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   ├── CustomAuthenticationSuccessHandler.java
│   │   │   │   ├── DataInitializer.java
│   │   │   │   └── DataLoader.java
│   │   │   ├── controller/                          # MVC controllers (13)
│   │   │   ├── entity/                              # JPA entities (15)
│   │   │   ├── model/                               # Non-persistent models (Cart)
│   │   │   ├── repository/                          # Spring Data repositories (14)
│   │   │   ├── service/                             # Business logic services (16)
│   │   │   └── util/                                # Utility classes
│   │   └── resources/
│   │       ├── application.properties               # App configuration
│   │       ├── techline_spare_parts_db.sql           # Database seed script
│   │       ├── static/                              # CSS, JS, images
│   │       └── templates/                           # Thymeleaf HTML templates
│   │           ├── layout.html                      # Master layout
│   │           ├── index.html                       # Home page
│   │           ├── store.html                       # Product store
│   │           ├── login.html / register.html       # Authentication
│   │           ├── inventory/                       # Inventory management views
│   │           ├── sales/                           # Sales & billing views
│   │           ├── suppliers/                       # Supplier management views
│   │           ├── warranty/                        # Warranty admin views
│   │           └── procurement/                     # Procurement views
│   └── test/                                        # Unit & integration tests
├── pom.xml                                          # Maven project config
├── mvnw / mvnw.cmd                                  # Maven Wrapper scripts
├── techline_spare_parts_db.sql                      # Root-level DB dump
└── .gitignore
```

---

## User Roles & Access

| Role | Access |
|---|---|
| **Guest (unauthenticated)** | Home page, product store, product details, chatbot, warranty claim submission, service ticket submission |
| **ROLE_USER** | All guest features + shopping cart, checkout, order history, customer profile, notifications |
| **ROLE_ADMIN** | All features + admin dashboard, inventory CRUD, sales management, supplier management, procurement, warranty claim review, reports & PDF export |

### Default Admin Account

> **Caution:** Change these credentials before deploying to production.

The `DataInitializer` seeds a default admin account on first run. Check the initializer class for the default credentials.

---

## Modules in Detail

### 🖥️ Inventory Management
- Full CRUD for products and categories
- Product fields: code, name, category, description, unit price, quantity, min stock level, warranty months, specifications, image URL
- Low-stock detection (`quantityInStock <= minStockLevel`)
- Inventory reports

### 🛒 Sales & Billing
- Session-based shopping cart
- Customer checkout flow with form validation
- Automatic stock deduction on sale
- Invoice PDF generation (OpenPDF)
- Sales history with detailed views

### 📦 Supplier Management
- Supplier CRUD (company info, contact person, email, phone, address)
- Supplier–product catalogue with pricing
- Supplier payment recording and tracking

### 📋 Procurement
- Purchase order creation linked to suppliers
- Supplier price comparison tool
- Order tracking

### 🛡️ Warranty Management
- Customers submit warranty claims (linked to purchase)
- Admin reviews and updates claim status (Pending → Approved / Rejected)
- Warranty period validation (based on product's `warrantyMonths`)

### 🎫 Customer Service
- Service ticket submission and tracking
- Ticket status management

### 🤖 AI TechBot (Chatbot)
- Floating chat widget on home page and store
- Hybrid response system:
  - **Database queries** — product availability, pricing, specifications
  - **Google Gemini AI** — general computer hardware advice and troubleshooting
- REST endpoint: `POST /api/chatbot`

### 📧 Email Notifications
- Order confirmation emails
- Warranty claim status updates
- System notification emails

---

## REST API Endpoints

| Method | Endpoint | Description | Auth |
|---|---|---|---|
| `POST` | `/api/chatbot` | Send a message to TechBot | Public |
| `GET` | `/store` | Browse product store | Public |
| `GET` | `/store/{id}` | Product details | Public |
| `POST` | `/register` | User registration | Public |
| `GET/POST` | `/cart/**` | Shopping cart operations | User |
| `GET/POST` | `/inventory/**` | Inventory management | Admin |
| `GET/POST` | `/sales/**` | Sales management | Admin |
| `GET/POST` | `/suppliers/**` | Supplier management | Admin |
| `GET/POST` | `/warranty/**` | Warranty claim management | Admin |
| `GET` | `/admin` | Admin dashboard | Admin |

---

## Screenshots

> *Add screenshots of the application here.*
>
> Suggested screenshots:
> - Home page
> - Product store / catalogue
> - Admin dashboard
> - Inventory management
> - Sales / invoice view
> - TechBot chatbot widget
> - Warranty claim form

---

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add your feature'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

---

## License

This project was developed as part of the **IT2150 — Information Technology Project** module at SLIIT (Sri Lanka Institute of Information Technology).

---

<p align="center">
  <strong>TechLine Computers (Pvt) Ltd</strong><br>
  No. 123, Main Street, Colombo 03, Sri Lanka<br>
  📞 +94 11 234 5678 &nbsp;|&nbsp; ✉️ info@techlinecomputers.lk
</p>
