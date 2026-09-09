# Patient CRUD API — MongoDB Atlas Edition

Full CRUD REST API for managing patients, backed by MongoDB Atlas
(free cloud tier, no local install needed), including custom
derived queries, sorting, and searching.

## Project Structure

```
patient-crud-api/
├── pom.xml
└── src/main/
    ├── java/com/example/patientcrud/
    │   ├── PatientCrudApiApplication.java
    │   ├── model/
    │   │   └── Patient.java               (@Document, @Id)
    │   ├── exception/
    │   │   ├── PatientNotFoundException.java
    │   │   └── GlobalExceptionHandler.java
    │   ├── repository/
    │   │   └── PatientRepository.java     (extends MongoRepository + custom query methods)
    │   ├── service/
    │   │   ├── PatientService.java
    │   │   └── PatientServiceImpl.java
    │   └── controller/
    │       └── PatientController.java
    └── resources/
        └── application.yml                (MongoDB connection string goes here)
```

## Patient Fields

| Field | Type | Notes |
|---|---|---|
| id | String | MongoDB-generated ObjectId |
| name | String | |
| age | int | |
| email | String | used for findByEmail |
| phone | String | |
| status | String | e.g. "Admitted", "Discharged", "Under Observation" - used for findByStatus |

---

## Step-by-Step: Set Up MongoDB Atlas

(Skip this if you already set up Atlas for the earlier Student
project — you can reuse the same cluster, just point the URI at a
different database name, patientdb.)

1. Sign up free at https://www.mongodb.com/cloud/atlas/register
2. Create a free M0 cluster
3. Create a database user (username + password) — write these down
4. Under Network Access, click "Allow Access from Anywhere"
5. Click Connect -> Drivers -> Java, copy the connection string
6. Paste it into src/main/resources/application.yml, filling in
   your username, password, and adding patientdb as the database
   name:
   ```yaml
   spring:
     data:
       mongodb:
         uri: mongodb+srv://myuser:mypassword@cluster0.ab1cd.mongodb.net/patientdb?retryWrites=true&w=majority
   ```
   If your password has special characters (@, #, etc.),
   URL-encode them (@ becomes %40).

The patientdb database and patients collection are created
automatically the first time you save a patient — no manual setup
needed in Atlas itself.

---

## Step-by-Step: Run the App

```bash
cd patient-crud-api
mvn spring-boot:run
```

Watch for:
```
>>> Patient CRUD API is running on http://localhost:8080/api/patients
```

If you see MongoSocketException or Authentication failed,
double-check the username/password/IP allowlist in Atlas.

---

## Testing with Postman

### Standard CRUD

Create — POST /api/patients
```json
{ "name": "Ali Khan", "age": 45, "email": "ali@example.com", "phone": "0300-1234567", "status": "Admitted" }
```
Returns 201 Created with the patient plus a generated id.

Get all — GET /api/patients
Get one — GET /api/patients/{id}
Update — PUT /api/patients/{id} (same body shape as create)
Delete — DELETE /api/patients/{id} returns 204 No Content

### Custom Queries (Day 5)

By exact name — GET /api/patients/by-name/Ali Khan
Returns a list (multiple patients could share a name).

By exact email — GET /api/patients/by-email/ali@example.com
Returns a single patient, or 404 if none match.

By status — GET /api/patients/by-status/Admitted
Returns every patient currently admitted.

### Searching

Partial name search — GET /api/patients/search?keyword=ali
Case-insensitive, matches "Ali Khan", "Khalid", "Natalia", etc.

### Sorting

By name (A-Z) — GET /api/patients/sorted?by=name
By age (oldest first) — GET /api/patients/sorted?by=age

---

## How this maps to your Week 3 topics

| Topic | Where it is |
|---|---|
| Database / Collection / Document | patientdb database, patients collection, each Patient = one document |
| JSON / BSON | Postman sends/receives JSON; MongoDB stores it as BSON internally |
| Compass | View your data via Atlas "Browse Collections", or connect the Compass desktop app with the same URI |
| Dependency | spring-boot-starter-data-mongodb in pom.xml |
| Configuration / application.yml | src/main/resources/application.yml |
| Connection | spring.data.mongodb.uri |
| @Document / @Id | On the Patient class |
| MongoRepository | PatientRepository extends MongoRepository<Patient, String> |
| save() / findAll() / findById() / delete() / update() | Called inside PatientServiceImpl; update is save() on an existing id |
| findByName() / findByEmail() / findByStatus() | Declared in PatientRepository, Spring generates the query from the method name |
| Sorting | findAllByOrderByNameAsc(), findAllByOrderByAgeDesc() |
| Searching | findByNameContainingIgnoreCase() — partial, case-insensitive match |
