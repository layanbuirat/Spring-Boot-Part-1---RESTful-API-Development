# Spring Boot Part 1 - RESTful API Development

## 📋 Experiment Overview
This experiment introduces the fundamentals of Spring Boot framework and demonstrates how to create RESTful web services using Spring MVC. The project implements a simple User management system with basic CRUD operations.

## 🎯 Objectives
- Understand the fundamentals of Spring Boot framework
- Create REST services using Spring MVC
- Implement MVC architecture with Controllers, Services, and Models
- Test APIs using Postman

## 🏗️ Project Structure
```
spring-boot-exp9/
├── src/main/java/com/example/demo/
│   ├── DemoApplication.java          # Main Spring Boot application class
│   ├── controllers/UserController.java   # REST controller for User operations
│   ├── services/UserService.java         # Business logic layer
│   └── models/User.java                  # User entity/model class
├── src/main/resources/
│   └── application.properties         # Application configuration
├── pom.xml                           # Maven dependencies and configuration
└── README.md
```

## 🔧 Prerequisites
- Java 17+
- Maven 3.6+
- IntelliJ IDEA (or any Java IDE)
- Postman for API testing
- Basic knowledge of Java and MVC architecture

## 🚀 Setup Instructions

### 1. Create Spring Boot Project
- Visit [Spring Initializr](https://start.spring.io/)
- Select:
  - Project: Maven
  - Language: Java
  - Spring Boot: Latest version (3.3.5+)
  - Packaging: Jar
  - Java: 17
- Dependencies: Spring Web
- Generate and download the project

### 2. Import and Run
```bash
# Extract the downloaded zip
unzip demo.zip

# Open in IntelliJ IDEA
# Or run from terminal:
mvn spring-boot:run
```

### 3. Project Configuration
- Default port: 8080
- To change port, edit `src/main/resources/application.properties`:
```properties
server.port=8081
```

## 📊 API Endpoints

### GET /users
- **Method**: GET
- **URL**: `http://localhost:8080/users`
- **Description**: Retrieve all users
- **Response**: JSON array of User objects

### POST /users
- **Method**: POST
- **URL**: `http://localhost:8080/users`
- **Description**: Create a new user
- **Request Body** (JSON):
```json
{
  "name": "John Doe",
  "userName": "johndoe123",
  "email": "john@example.com"
}
```

### PUT /users/{userName}
- **Method**: PUT
- **URL**: `http://localhost:8080/users/{userName}`
- **Description**: Update an existing user
- **Path Variable**: userName
- **Request Body**: Updated User object

### DELETE /users/{userName}
- **Method**: DELETE
- **URL**: `http://localhost:8080/users/{userName}`
- **Description**: Delete a user by username
- **Path Variable**: userName

## 🧪 Testing with Postman

### 1. GET Request
- Method: GET
- URL: `http://localhost:8080/users`
- No body required

### 2. POST Request
- Method: POST
- URL: `http://localhost:8080/users`
- Headers: `Content-Type: application/json`
- Body (raw JSON):
```json
{
  "name": "Test User",
  "userName": "testuser",
  "email": "test@example.com"
}
```

## 📚 Key Concepts Covered

### 1. Spring Boot Annotations
- `@RestController`: Marks class as REST controller
- `@RequestMapping`: Maps HTTP requests to handler methods
- `@Autowired`: For dependency injection
- `@RequestBody`: Binds HTTP request body to method parameter
- `@PathVariable`: Extracts values from URI template

### 2. MVC Architecture
- **Model**: User class representing data
- **View**: JSON responses (REST API)
- **Controller**: UserController handling HTTP requests
- **Service**: UserService containing business logic

### 3. Dependency Injection
- Spring manages bean lifecycle
- `@Service` annotated classes are singleton beans
- Automatic wiring with `@Autowired`

## 🔍 Troubleshooting

### Port Already in Use
```properties
# Change in application.properties
server.port=8081
```

### Dependencies Not Loading
```bash
# Clean and rebuild
mvn clean install
```

### Application Won't Start
- Check Java version (should be 17+)
- Verify Maven dependencies
- Check for syntax errors in code

## 📁 GitHub Repository
**Repository Name**: `spring-boot-exp9-rest-api`

**Suggested Structure for GitHub**:
```
spring-boot-exp9/
├── src/
├── pom.xml
├── README.md
├── .gitignore
└── Postman_Collection.json   # Optional: Postman collection for testing
```

## 📝 Notes
- This implementation uses in-memory storage (ArrayList)
- Data is lost on application restart
- Experiment 10 will cover database persistence with Spring Data JPA
- The embedded Tomcat server runs on port 8080 by default

## 🎓 Learning Outcomes
By completing this experiment, students will understand:
- How to set up a Spring Boot project
- RESTful API development with Spring MVC
- MVC architecture implementation
- Dependency injection in Spring
- API testing with Postman

---

*This experiment is part of the Advanced Computer Systems Engineering Lab (ENCS515) at Birzeit University, Electrical and Computer Engineering Department.*
