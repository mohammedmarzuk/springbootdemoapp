# Spring Boot + Hibernate + Maven Demo

A complete CRUD REST API using **Spring Boot 3**, **Hibernate (via Spring Data JPA)**, and an **H2 in-memory database**.

---

## 📁 Project Structure

```
src/main/java/com/example/demo/
├── DemoApplication.java          # Main entry point
├── DataInitializer.java          # Seeds sample data on startup
├── entity/
│   └── Employee.java             # Hibernate entity
├── repository/
│   └── EmployeeRepository.java   # Spring Data JPA repo
├── service/
│   └── EmployeeService.java      # Business logic layer
└── controller/
    ├── EmployeeController.java   # REST endpoints
    └── GlobalExceptionHandler.java
```

---

## 🚀 Running the Application

### Prerequisites
- Java 17+
- Maven 3.8+

### Start the app
```bash
mvn spring-boot:run
```

The server starts on `http://localhost:8080`

### Run tests
```bash
mvn test
```

### Build JAR
```bash
mvn clean package
java -jar target/springboot-hibernate-demo-1.0.0.jar
```

---

## 🛢️ H2 Console

Access the in-memory database browser at:
```
http://localhost:8080/h2-console
```
- **JDBC URL**: `jdbc:h2:mem:demodb`
- **Username**: `sa`
- **Password**: *(leave blank)*

---

## 📡 REST API Endpoints

| Method | Endpoint                          | Description                     |
|--------|-----------------------------------|---------------------------------|
| GET    | `/api/employees`                  | Get all employees               |
| GET    | `/api/employees/{id}`             | Get employee by ID              |
| GET    | `/api/employees/email/{email}`    | Get employee by email           |
| GET    | `/api/employees/department/{dept}`| Get by department               |
| GET    | `/api/employees/salary?minSalary=`| Get by min salary               |
| GET    | `/api/employees/search?name=`     | Search by first name            |
| POST   | `/api/employees`                  | Create a new employee           |
| PUT    | `/api/employees/{id}`             | Update an employee              |
| DELETE | `/api/employees/{id}`             | Delete an employee              |

---

## 📦 Sample Request

**Create Employee**
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Deepa",
    "lastName": "Menon",
    "email": "deepa@example.com",
    "department": "Finance",
    "salary": 78000
  }'
```

**Get by department**
```bash
curl http://localhost:8080/api/employees/department/Engineering
```

---

## 🔑 Key Features Demonstrated

- **Hibernate Entity** with `@Entity`, `@Table`, `@Column`, `@PrePersist`, `@PreUpdate`
- **Spring Data JPA** — derived queries, JPQL, and native SQL
- **Validation** with `@Valid`, `@NotBlank`, `@Email`
- **Transaction management** with `@Transactional`
- **Global error handling** with `@RestControllerAdvice`
- **Unit tests** with Mockito

---

## 🔄 Switch to MySQL (Optional)

Replace H2 with MySQL by updating `pom.xml` and `application.properties`:

**pom.xml** — swap H2 for:
```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

**application.properties**:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mydb?useSSL=false
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```
