# CourseApp LMS (reconstructed project)

This is a clean Spring Boot reconstruction based on the project details and implementation decisions discussed in the previous conversation. It is not a byte-for-byte continuation of your local `courseapp` folder because the latest source ZIP was not attached. Review and merge any local changes before replacing your existing project.

## Included
- Java 17, Spring Boot 3.4.5, Maven
- MySQL persistence and Docker Compose
- Registration, email OTP verification, BCrypt password storage, JWT login
- Roles: `ADMIN`, `TRAINER`, `STUDENT`
- Course REST CRUD
- Student enrollments, one review per student/course, dummy payments and email notifications
- Thymeleaf student, trainer and admin dashboards
- Swagger UI, validation and global API exception handling
- JUnit 5 test starter

## Important setup
1. Install JDK 17, Maven 3.9+, and MySQL 8 (or use Docker).
2. Create a Base64 JWT secret. On PowerShell:
   ```powershell
   $bytes = New-Object byte[] 32
   [System.Security.Cryptography.RandomNumberGenerator]::Fill($bytes)
   [Convert]::ToBase64String($bytes)
   ```
3. Copy `.env.example` to `.env` and fill in DB/JWT/mail values. Do not commit `.env`.
4. For local non-Docker run, create database `courseapp_lms`, set environment variables, then:
   ```bash
   mvn clean test
   mvn spring-boot:run
   ```

## Docker run
Copy `.env.example` to `.env`. Set `DB_PASSWORD`, `MYSQL_ROOT_PASSWORD`, and `JWT_SECRET`. Then:
```bash
docker compose up --build -d
docker compose logs -f app
```
Open `http://localhost:8080`. Stop with `docker compose down`; persistent MySQL data remains in the named volume. To remove data too, use `docker compose down -v`.

## First admin and trainer setup
Public registration always creates a disabled `STUDENT`; users must verify OTP. It intentionally does not accept a role from public input.
After registering and verifying the first account, promote it through a controlled database session:
```sql
UPDATE users SET role='ADMIN' WHERE email='your-admin-email@example.com';
```
Register/verify trainer accounts, then promote them:
```sql
UPDATE users SET role='TRAINER' WHERE email='trainer@example.com';
```
Log out and back in after role changes. Never expose unrestricted role editing publicly.

## API overview
All API routes use `http://localhost:8080`. For protected routes, send `Authorization: Bearer <JWT>`.

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/verify-otp` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/courses` and `/api/courses/{id}` | Authenticated |
| POST | `/api/courses` | ADMIN |
| PUT | `/api/courses/{id}` | ADMIN |
| DELETE | `/api/courses/{id}` | ADMIN |
| POST | `/api/enrollments/{courseId}` | STUDENT |
| GET | `/api/enrollments/my-courses` | STUDENT |
| POST | `/api/reviews/{courseId}` | STUDENT |
| GET | `/api/reviews/course/{courseId}` | Authenticated |
| GET | `/api/reviews/my-reviews` | STUDENT |
| POST | `/api/payments/{enrollmentId}` | STUDENT (dummy only) |
| GET | `/api/payments/my-payments` | STUDENT |

Register JSON:
```json
{"fullName":"Student One","email":"student@example.com","password":"Password123","confirmPassword":"Password123"}
```
Verify JSON:
```json
{"email":"student@example.com","otp":"123456"}
```
Login JSON:
```json
{"email":"student@example.com","password":"Password123"}
```
Review JSON:
```json
{"rating":5,"comment":"Excellent course"}
```

Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Known constraints to review before production
- Email delivery is skipped when mail credentials are blank; configure a real SMTP account to receive OTPs.
- Trainer course assignment currently matches `Course.trainerName` to the trainer login email. Store the trainer email in that field or change the model to a proper trainer foreign key.
- Payment is deliberately simulated; it does not charge money and must not be represented as a real payment gateway.
- This is a development baseline, not a security-audited production release. Add OTP resend/rate limits, lockout/brute-force controls, migrations (Flyway), DTOs for all entity-returning APIs, pagination, audit logs, HTTPS, backup/restore and integration tests before public production use.
- Set a strong unique JWT secret and DB credentials via environment variables. Do not put secrets in source control.
- Test with your exact local MySQL, SMTP and Docker environment before deploying to a public Droplet.
