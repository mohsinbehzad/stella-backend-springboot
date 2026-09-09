# Employee CRUD API — Week 4: Advanced Spring Boot

Employee CRUD with DTOs, a Mapper layer, built-in and custom
validation, global exception handling, ResponseEntity, logging, and
Lombok. Backed by MongoDB Atlas (same setup as Week 3).

## Project Structure

```
employee-crud-api/
├── pom.xml
└── src/main/
    ├── java/com/example/employeecrud/
    │   ├── EmployeeCrudApiApplication.java
    │   ├── model/
    │   │   └── Employee.java              (@Document, Lombok @Data/@Builder)
    │   ├── dto/
    │   │   ├── EmployeeRequest.java       (validation annotations live here)
    │   │   └── EmployeeResponse.java
    │   ├── mapper/
    │   │   └── EmployeeMapper.java        (DTO <-> Entity conversion)
    │   ├── validation/
    │   │   ├── ValidDepartment.java       (custom annotation)
    │   │   └── DepartmentValidator.java   (custom annotation's logic)
    │   ├── repository/
    │   │   └── EmployeeRepository.java
    │   ├── service/
    │   │   ├── EmployeeService.java
    │   │   └── EmployeeServiceImpl.java   (logging via @Slf4j)
    │   ├── controller/
    │   │   └── EmployeeController.java    (@Valid, ResponseEntity)
    │   └── exception/
    │       ├── EmployeeNotFoundException.java
    │       ├── DuplicateEmailException.java
    │       └── GlobalExceptionHandler.java (turns validation failures into 400s)
    └── resources/
        └── application.yml
```

## Setup

Same MongoDB Atlas setup as Week 3 - reuse your existing cluster,
just point the database name at employeedb. This project reads the
connection string from an environment variable:

```bash
export MONGODB_URI="mongodb+srv://youruser:yourpassword@yourcluster.mongodb.net/employeedb?retryWrites=true&w=majority"
cd employee-crud-api
mvn spring-boot:run
```

(If you'd rather hardcode it for local testing, edit the fallback
value directly inside application.yml's uri line - just don't
commit a real password to a public repo.)

## Employee Fields & Validation Rules

| Field | Validation |
|---|---|
| name | @NotBlank, @Size(min=2, max=50) |
| email | @NotBlank, @Email |
| salary | @NotNull, @Min(20000), @Max(10000000) |
| phone | @NotBlank, @Pattern - must match 0300-1234567 format |
| department | @NotBlank, @ValidDepartment (custom!) - must be one of: Engineering, Sales, HR, Finance, Marketing |

Email is also checked for UNIQUENESS against the database at the
Service layer - that's business logic no annotation can do, since it
requires a database lookup, not just checking the shape of the data.

## Endpoints

| Method | URL | Description |
|---|---|---|
| GET | /api/employees | All employees |
| GET | /api/employees/{id} | One employee |
| POST | /api/employees | Create (validated) |
| PUT | /api/employees/{id} | Update (validated) |
| DELETE | /api/employees/{id} | Delete |
| GET | /api/employees/department/{department} | Filter by department |
| GET | /api/employees/earning-above/{salary} | Filter by minimum salary |

## Testing Validation in Postman

Valid request - POST /api/employees -> 201 Created
```json
{
  "name": "Ali Khan",
  "email": "ali@example.com",
  "salary": 75000,
  "phone": "0300-1234567",
  "department": "Engineering"
}
```

Missing required field (empty name) -> 400 Bad Request
```json
{ "name": "", "email": "ali@example.com", "salary": 75000, "phone": "0300-1234567", "department": "Engineering" }
```
Response shows exactly which field failed and why:
```json
{
  "status": 400,
  "error": "Validation Failed",
  "fieldErrors": { "name": "Name is required" }
}
```

Invalid email format -> 400 Bad Request
```json
{ "name": "Ali Khan", "email": "not-an-email", "salary": 75000, "phone": "0300-1234567", "department": "Engineering" }
```

Missing salary (@NotNull) -> 400 Bad Request
```json
{ "name": "Ali Khan", "email": "ali@example.com", "phone": "0300-1234567", "department": "Engineering" }
```

Boundary value - salary too low (@Min) -> 400 Bad Request
```json
{ "name": "Ali Khan", "email": "ali@example.com", "salary": 5000, "phone": "0300-1234567", "department": "Engineering" }
```

Invalid phone format (@Pattern) -> 400 Bad Request
```json
{ "name": "Ali Khan", "email": "ali@example.com", "salary": 75000, "phone": "12345", "department": "Engineering" }
```

Custom validation failure (@ValidDepartment) -> 400 Bad Request
```json
{ "name": "Ali Khan", "email": "ali@example.com", "salary": 75000, "phone": "0300-1234567", "department": "Space Exploration" }
```
```json
{ "fieldErrors": { "department": "Department must be one of: Engineering, Sales, HR, Finance, Marketing" } }
```

Duplicate email (business rule, not annotation-based) -> 409 Conflict
Create the same employee twice with the same email.

## How this maps to your Week 4 topics

| Topic | Where it is |
|---|---|
| DTO | EmployeeRequest, EmployeeResponse |
| Mapper | EmployeeMapper |
| Validation | @NotBlank, @Email, @NotNull, @Size, @Min, @Max, @Pattern all in EmployeeRequest |
| Custom validation | @ValidDepartment (annotation) + DepartmentValidator (logic) |
| Global Exception | GlobalExceptionHandler - catches MethodArgumentNotValidException plus custom exceptions |
| ResponseEntity | Every controller method returns ResponseEntity<T> |
| Logging | @Slf4j (Lombok) used in EmployeeServiceImpl, EmployeeController, GlobalExceptionHandler |
| Lombok | @Data, @Builder, @NoArgsConstructor, @AllArgsConstructor, @RequiredArgsConstructor, @Slf4j throughout |
| Complete CRUD | Standard GET/POST/PUT/DELETE, plus two custom queries (by department, by minimum salary) |
