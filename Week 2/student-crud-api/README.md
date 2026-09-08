# Student CRUD API — MongoDB Atlas Edition

Full CRUD REST API backed by a real MongoDB database (via MongoDB
Atlas, the free cloud version — no local install needed).

## Project Structure

```
student-crud-api/
├── pom.xml
└── src/main/
    ├── java/com/example/studentcrud/
    │   ├── StudentCrudApiApplication.java
    │   ├── model/
    │   │   └── Student.java              (@Document, @Id)
    │   ├── exception/
    │   │   ├── StudentNotFoundException.java
    │   │   └── GlobalExceptionHandler.java
    │   ├── repository/
    │   │   └── StudentRepository.java    (extends MongoRepository — no impl needed!)
    │   ├── service/
    │   │   ├── StudentService.java
    │   │   └── StudentServiceImpl.java
    │   └── controller/
    │       └── StudentController.java
    └── resources/
        └── application.yml               (MongoDB connection string goes here)
```

**Where's the "MongoDB connection folder"?** There isn't a
separate folder for it — the connection itself is just one line
in `src/main/resources/application.yml`. Spring Boot reads that
file on startup and connects automatically. There's no manual
connection code to write anywhere in Java.

---

## Step-by-Step: Set Up MongoDB Atlas (one-time setup)

### 1. Create a free Atlas account
Go to `https://www.mongodb.com/cloud/atlas/register` and sign up
(you can use Google/GitHub sign-in to skip the form).

### 2. Create a free cluster
- Click "Build a Database"
- Choose the **M0 Free** tier
- Pick any cloud provider/region close to you
- Click "Create"

### 3. Create a database user
- Atlas will prompt you to create a database user (username + password)
- **Write these down** — you'll paste them into `application.yml`
- This is a *database* username/password, separate from your Atlas login

### 4. Allow network access
- Atlas asks you to add an IP address to the access list
- For a student project, click **"Allow Access from Anywhere"**
  (adds `0.0.0.0/0`) — fine for learning, not for production
- Click "Finish and Close"

### 5. Get your connection string
- On your cluster page, click **"Connect"**
- Choose **"Drivers"**
- Select **Java** as the driver
- Copy the connection string shown — it looks like:
  ```
  mongodb+srv://<username>:<password>@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority
  ```

### 6. Paste it into `application.yml`
Open `src/main/resources/application.yml` in this project and
replace the placeholder `uri` value with your real connection
string. Two edits needed:
- Replace `<username>` and `<password>` with your database user's credentials
- Add `studentdb` as the database name right after `.mongodb.net/`

Final result should look like:
```yaml
spring:
  data:
    mongodb:
      uri: mongodb+srv://myuser:mypassword123@cluster0.ab1cd.mongodb.net/studentdb?retryWrites=true&w=majority
```

**Important:** if your password has special characters like `@`
or `#`, you must URL-encode them (e.g. `@` becomes `%40`), or
Spring Boot will fail to parse the connection string.

You do **not** need to manually create the `studentdb` database or
the `students` collection — MongoDB creates both automatically the
first time you save a student.

---

## Step-by-Step: Run the App

### 1. Make sure you have JDK 17+ and Maven installed
```bash
java -version
mvn -version
```

### 2. Extract the project zip and open a terminal in it
```bash
cd student-crud-api
```

### 3. Confirm your connection string is saved in `application.yml`
(from the Atlas setup above)

### 4. Run the app
```bash
mvn spring-boot:run
```

### 5. Confirm it connected successfully
Watch the terminal output. A successful connection looks calm —
no red stack traces, and you'll see the app's own startup message:
```
>>> Student CRUD API is running on http://localhost:8080/api/students
```

If the connection string is wrong, you'll see errors mentioning
`MongoSocketException`, `Authentication failed`, or a timeout —
double check username/password/IP allowlist in Atlas.

### 6. Test it in Postman
**Create a student** — `POST http://localhost:8080/api/students`
```json
{ "name": "Ali Khan", "age": 21, "email": "ali@example.com" }
```
Response (`201 Created`):
```json
{ "id": "64f1b2c3d4e5f6a7b8c9d0e1", "name": "Ali Khan", "age": 21, "email": "ali@example.com" }
```
Notice `id` is now a long alphanumeric string (MongoDB's ObjectId),
not a small number like `1` — that's expected.

- **Get all**: `GET http://localhost:8080/api/students`
- **Get one**: `GET http://localhost:8080/api/students/64f1b2c3d4e5f6a7b8c9d0e1`
- **Update**: `PUT http://localhost:8080/api/students/64f1b2c3d4e5f6a7b8c9d0e1`
- **Delete**: `DELETE http://localhost:8080/api/students/64f1b2c3d4e5f6a7b8c9d0e1`

(Always copy the real `id` from a previous response — don't
hardcode `1` like you could with the in-memory version.)

### 7. See your data for real
In the Atlas website, go to your cluster → **"Browse Collections"**
→ you'll see a `studentdb` database with a `students` collection,
and every document you created via Postman sitting right there as
JSON. This is the same view **MongoDB Compass** (the desktop GUI
tool mentioned in your Day 1 notes) gives you, just in-browser
instead of a separate app.

---

## How this maps to your Week 3 topics

| Topic | Where it is |
|---|---|
| Database / Collection / Document | Atlas cluster = database (`studentdb`), `students` = collection, each saved Student = one document |
| JSON / BSON | Postman sends/receives JSON; MongoDB stores it internally as BSON (binary JSON) — you never touch BSON directly |
| Compass | Atlas's "Browse Collections" web view does the same job; can also connect the Compass desktop app to the same connection string |
| Dependency | `spring-boot-starter-data-mongodb` in `pom.xml` |
| Configuration / application.yml | `src/main/resources/application.yml` |
| Connection | The `spring.data.mongodb.uri` line — Spring Boot handles the rest |
| @Document | On the `Student` class |
| @Id | On the `id` field in `Student` |
| MongoRepository | `StudentRepository extends MongoRepository<Student, String>` |
| save() / findAll() / findById() / delete() / update() | All called inside `StudentServiceImpl`, provided free by `MongoRepository` (update = `save()` again on an existing id) |
