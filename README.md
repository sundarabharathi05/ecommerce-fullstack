# Ecommerce Backend

A Spring Boot backend application for an ecommerce platform with user authentication and product management.

## Features

- User registration and authentication
- Product catalog management
- RESTful API endpoints
- Spring Security integration
- JPA/Hibernate with H2 database

## Project Structure

```
src/
├── main/
│   ├── java/com/ecommerce/
│   │   ├── EcommerceApplication.java
│   │   ├── config/
│   │   │   └── SecurityConfig.java
│   │   ├── controller/
│   │   │   ├── AuthController.java
│   │   │   └── ProductController.java
│   │   ├── dto/
│   │   │   ├── AuthResponse.java
│   │   │   ├── LoginRequest.java
│   │   │   └── RegisterRequest.java
│   │   ├── model/
│   │   │   ├── Product.java
│   │   │   └── User.java
│   │   ├── repository/
│   │   │   ├── ProductRepository.java
│   │   │   └── UserRepository.java
│   │   └── service/
│   │       ├── AuthService.java
│   │       └── ProductService.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/
```

## API Endpoints

### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login

### Products
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID

## Running the Application

1. Make sure you have Java 17+ and Maven installed
2. Clone the repository
3. Navigate to the project directory
4. Run: `mvn spring-boot:run`
5. The application will start on `http://localhost:8080`

## Database

The application uses H2 in-memory database for development. Access the H2 console at:
`http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

## Configuration

Configuration can be modified in `src/main/resources/application.properties`