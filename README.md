# Inditex Price Manager API 🏷️

A Spring Boot REST microservice designed to determine the final applicable price for a product of a specific brand on a given date, resolving priority conflicts when multiple price lists overlap.

This project was developed as a technical assessment, focusing on clean code, clear boundaries, and ease of execution.

## 🛠️ Tech Stack

- **Java 21**
- **Spring Boot 3.x**
- **Spring Data JDBC** (Lightweight, aggregate-oriented persistence)
- **H2 Database** (In-memory)
- **Flyway** (Database migrations and initial dataset)
- **Springdoc OpenAPI / Swagger** (API Documentation)

## 🚀 How to Run the Application

The project includes the Maven Wrapper, so you don't need to have Maven installed locally.

1. **Clone the repository:**
   ```bash
   git clone git@github.com:andreiromila/inditex-price-manager.git
   cd inditex-price-manager
   ```

2. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```
   *(On Windows, use `mvnw.cmd spring-boot:run`)*

The server will start on port `8080`. Upon startup, **Flyway will automatically create the schema and populate the H2 database** with the initial assessment data.

## 📖 API Documentation & Usage

Once the application is up and running, you can explore and test the endpoints directly through the Swagger UI:

🔗 **Swagger UI:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

### Example Request (Test Case 1)

You can easily query the API via cURL. For example, requesting the price for product `35455`, brand `1` (ZARA) on `2020-06-14 at 10:00:00`:

```bash
curl -X 'GET' \
  'http://localhost:8080/api/v1/prices?brandId=1&productId=35455&applicationDate=2020-06-14-10.00.00' \
  -H 'accept: application/json'
```

## 🧪 Testing

The project includes a comprehensive test suite to guarantee reliability. It features unit tests for core logic, web layer validation tests, and **End-to-End Integration tests covering the 5 explicit scenarios** requested in the requirements.

To run the entire test suite:
```bash
./mvnw test
```

## 🏗️ Architecture Note

The service is built following **Hexagonal Architecture (Ports and Adapters)** principles. The core business logic (`domain`) is completely isolated and framework-agnostic. The `application` layer orchestrates the use cases, while the `infrastructure` layer handles REST controllers, exception handling, and database interactions.

This ensures the system is easy to test, maintain, and adapt to future infrastructure changes.

## 🗄️ Database Console (H2)

You can access the in-memory database console to inspect the created tables and data while the application is running.
🔗 H2 Console:http://localhost:8080/h2-console

- JDBC URL: `jdbc:h2:mem:pricing_database`
- Username: `sa`
- Password: (leave blank)

