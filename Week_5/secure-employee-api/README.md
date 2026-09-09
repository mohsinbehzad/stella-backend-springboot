# Secure Employee API — Week 5: Spring Security

JWT-based authentication and role-based authorization on top of an
Employee CRUD API. Signup, login, BCrypt password hashing, and two
roles (ADMIN, USER) with different permissions.

## Project Structure

Matches the exact layout from your notes:

```
secure-employee-api/
├── pom.xml
└── src/main/
    ├── java/com/example/demo/
    │   ├── SecureEmployeeApiApplication.java
    │   ├── controller/
    │   │   ├── AuthController.java       (signup, login - public)
    │   │   └── EmployeeController.java   (protected, needs Bearer token)
    │   ├── service/
    │   │   ├── AuthService.java          (hashing, token generation)
    │   │   └── EmployeeService.java
    │   ├── repository/
    │   │   ├── UserRepository.java
    │   │   └── EmployeeRepository.java
    │   ├── model/
    │   │   ├── User.java
    │   │   ├── Role.java                 (ADMIN, USER enum)
    │   │   └── Employee.java
    │   ├── dto/
    │   │   ├── SignupRequest.java
    │   │   ├── LoginRequest.java
    │   │   └── LoginResponse.java
    │   ├── security/
    │   │   ├── SecurityConfig.java       (filter chain, route rules)
    │   │   ├── JwtService.java           (create/verify tokens)
    │   │   ├── JwtAuthenticationFilter.java (checks every request)
    │   │   └── CustomUserDetailsService.java (bridges our User with Spring Security)
    │   └── exception/
    │       └── GlobalExceptionHandler.java
    └── resources/
        └── application.yml
```

(`CustomUserDetailsService` wasn't in your notes' list but is added
in `security/` since Spring Security requires it to look up users
during authentication — it's the missing link between our `User`
model and Spring's login mechanism.)

## Setup

Reuse your MongoDB Atlas cluster from earlier weeks, pointed at a
new `securedb` database:

```bash
export MONGODB_URI="mongodb+srv://youruser:yourpassword@yourcluster.mongodb.net/securedb?retryWrites=true&w=majority"
export JWT_SECRET="pick-a-long-random-string-at-least-32-characters-here"
cd secure-employee-api
mvn spring-boot:run
```

`JWT_SECRET` is what signs every token — anyone with this value could
forge valid tokens, so treat it like a password. A fallback demo
value is baked into `application.yml` so it runs without setting
this, but don't rely on that for anything beyond a class demo.

## The Auth Flow (matches your notes exactly)

```
POST /auth/signup
      ↓
AuthController
      ↓
AuthService
      ↓
Validate Data       (@Valid on SignupRequest: @NotBlank, @Email, @Size)
      ↓
BCrypt Password Hash (passwordEncoder.encode())
      ↓
UserRepository
      ↓
MongoDB
```

Login works similarly, but instead of hashing a new password, it
verifies the submitted password against the stored hash via
Spring's `AuthenticationManager`, then calls `JwtService` to issue a
signed token.

## Testing in Postman

### 1. Sign up a regular user
`POST http://localhost:8080/auth/signup`
```json
{ "username": "ali", "email": "ali@example.com", "password": "password123" }
```
→ `201 Created`, `"User registered successfully"`

### 2. Sign up an admin (for testing role restrictions)
`POST http://localhost:8080/auth/signup`
```json
{ "username": "admin1", "email": "admin@example.com", "password": "adminpass123", "role": "ADMIN" }
```

### 3. Log in
`POST http://localhost:8080/auth/login`
```json
{ "username": "ali", "password": "password123" }
```
Response:
```json
{ "token": "eyJhbGciOiJIUzI1NiJ9...", "username": "ali", "role": "USER" }
```
**Copy the `token` value** — you need it for every request below.

### 4. Call a protected endpoint
`GET http://localhost:8080/api/employees`

In Postman, go to the **Authorization** tab → type: **Bearer Token**
→ paste the token from step 3 into the Token field. (Or manually add
a header: `Authorization: Bearer eyJhbGc...`)

Without this header, you'll get `403 Forbidden`.

### 5. Test role restriction
Log in as `ali` (USER role), get a token, then try:
`DELETE http://localhost:8080/api/employees/{id}` with `ali`'s token
→ `403 Forbidden` (USER can't delete)

Now log in as `admin1` (ADMIN role), get a NEW token, try the same
DELETE with `admin1`'s token → succeeds (`204 No Content`)

### Error cases to demo
- Wrong password at login → `401 Unauthorized`
- Unknown username at login → `404 Not Found`
- Signing up with a taken username/email → `409 Conflict`
- Calling `/api/employees` with no token → `403 Forbidden`
- Calling DELETE as a USER role → `403 Forbidden`

## How this maps to your Week 5 topics

| Topic | Where it is |
|---|---|
| Authentication | `AuthController` + `AuthService` (signup/login), `SecurityConfig` wires it all together |
| Authorization | `.hasRole("ADMIN")` rule in `SecurityConfig` for DELETE |
| JWT | `JwtService` (create/verify), `JwtAuthenticationFilter` (checks every request) |
| Login | `POST /auth/login` |
| Signup | `POST /auth/signup` |
| BCrypt | `passwordEncoder.encode()` in `AuthService`, `BCryptPasswordEncoder` bean in `SecurityConfig` |
| Role | `Role.java` enum (ADMIN, USER) |
| Admin / User | Different permissions per role, tested via DELETE restriction |
| Secure APIs | Every `/api/employees/**` route requires a valid Bearer token |
