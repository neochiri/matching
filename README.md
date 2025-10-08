# Ride Matching Service

## Overview

The **Matching Service** is a backend application designed for a mobility platform .  
Its main goal is to **allocate available drivers to incoming ride requests** efficiently, safely, and under concurrent load.

The service is built with **Spring Boot** and integrates with a **database** to manage drivers, rides, and matching logic.  
It exposes a REST API to handle ride requests, assign drivers, and manage data operations.

---

## 1. Starting the Application

To start the Spring Boot application, run the following command from the project root:

```bash
mvn spring-boot:run
```

Once started, the application will be accessible at:

**URL:**  
[http://localhost:8080](http://localhost:8080)

---

## 2. API Documentation

Interactive API documentation is provided using **Springdoc OpenAPI (Swagger UI)**.  
You can explore and test all available endpoints directly in your browser.

**Swagger UI:**  
[http://localhost:8080/docs/swagger-ui/index.html](http://localhost:8080/docs/swagger-ui/index.html)  

---

## 3. Database UI

The service uses an in-memory **H2 Database** by default.  
You can view and query the database directly from the browser using the built-in console.

**H2 Console URL:**[http://localhost:8080/h2-console](http://localhost:8080/h2-console)

**Default JDBC URL:**
```
jdbc:h2:mem:testdb
```

**Username:** `sa`  
**Password:** `password`

---

## Technologies Used

- **Java 21+**
- **Spring Boot 3+**
- **Spring Data JPA**
- **H2 Database**
- **Springdoc OpenAPI / Swagger**

---

## Key Features

- Efficient **driver-to-ride matching** based on location proximity
- **Concurrent-safe** driver allocation logic
- RESTFUL API with **interactive documentation**
