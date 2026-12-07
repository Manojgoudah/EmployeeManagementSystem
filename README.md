# Employee Management System

A responsive employee management dashboard built with Java 21, Spring Boot, Spring Data JPA, Flyway, HTML, CSS and vanilla JavaScript. The application supports employee create, read, update and delete operations, plus name-prefix, experience and salary reports.

## Technology

- Java 21 and Spring Boot 3.5.6
- Maven
- Spring Web, Spring Data JPA and Bean Validation
- PostgreSQL for Railway/production
- Persistent H2 file database for local Windows development
- Flyway database migrations

## Requirements

- JDK 21 (verify with `java -version`)
- Apache Maven 3.9+ (verify with `mvn -version`)
- Visual Studio Code with the Java Extension Pack (recommended)

## Run locally on Windows / VS Code

1. Extract or clone this repository.
2. Open the project root folder in VS Code. The root folder must contain `pom.xml`.
3. Open Terminal → New Terminal.
4. Run:

   ```powershell
   mvn clean test
   mvn spring-boot:run
   ```

5. Open <http://localhost:8080>.

The default `local` profile uses a persistent H2 file database at `./data/employeedb`. The `data/` directory is intentionally ignored by Git. Employee records remain after application restarts as long as that local data directory is retained.

Optional H2 console: <http://localhost:8080/h2-console>

- JDBC URL: `jdbc:h2:file:./data/employeedb`
- User: `sa`
- Password: blank

Do not use VS Code Code Runner to execute individual Java files. Start this Spring Boot application with Maven.

## Environment configuration

The application reads its HTTP port from `PORT` (default `8080`) and binds to `0.0.0.0`.

- Local default: `SPRING_PROFILES_ACTIVE=local` (persistent H2 file database)
- Production: `SPRING_PROFILES_ACTIVE=prod` (PostgreSQL)

Copy `.env.example` as a reference only. Spring Boot does not automatically load `.env` files; set environment variables in the terminal, VS Code launch configuration, or hosting dashboard. Never commit `.env` or real credentials.

PowerShell example for local execution:

```powershell
$env:SPRING_PROFILES_ACTIVE = "local"
$env:PORT = "8080"
mvn spring-boot:run
```

## Database and migrations

Flyway applies SQL migrations from `src/main/resources/db/migration` at startup. Hibernate uses `ddl-auto=validate`, so it checks the schema rather than silently changing production tables.

- Local: H2 file database in `./data/`.
- Railway: PostgreSQL service; configure `PGHOST`, `PGPORT`, `PGDATABASE`, `PGUSER`, and `PGPASSWORD` as environment variables on the application service. Railway variable references can point to the PostgreSQL service's corresponding variables.

For Railway, set `SPRING_PROFILES_ACTIVE=prod`. Do not set a real password in source code or `.env.example`. The PostgreSQL database is a separate Railway service with persistent storage; application redeploys do not erase its data.

## Railway deployment

1. Push this project to the GitHub repository.
2. In Railway, create a project and choose **Deploy from GitHub Repo**.
3. Select this repository and allow Railway to build the Maven project.
4. Add a PostgreSQL service to the same Railway project.
5. In the application service's Variables, set `SPRING_PROFILES_ACTIVE=prod`.
6. Add variable references for `PGHOST`, `PGPORT`, `PGDATABASE`, `PGUSER`, and `PGPASSWORD` from the PostgreSQL service. The app reads the port assigned by Railway through `PORT` automatically.
7. Deploy and open the generated public domain.

`railway.json` defines the Maven build command, executable JAR startup command, HTTP health check and restart policy. `Procfile` is also included for platforms that use it. The application listens on `0.0.0.0:${PORT}`.

## REST API

Base path: `/api/v1/employees`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/employees` | Create an employee |
| GET | `/api/v1/employees` | List all employees |
| GET | `/api/v1/employees/{empNo}` | Get one employee |
| PUT | `/api/v1/employees/{empNo}` | Update an employee |
| DELETE | `/api/v1/employees/{empNo}` | Delete an employee |
| GET | `/api/v1/employees/reports/prefix?letter=P` | Filter by name prefix |
| GET | `/api/v1/employees/reports/experience?years=2` | Find employees with more than the given years of service |
| GET | `/api/v1/employees/reports/salary?minSalary=30000` | Filter by minimum salary |

Example request body:

```json
{
  "empName": "Priya Sharma",
  "doj": "2024-02-10",
  "gender": "Female",
  "bsalary": 35000.00
}
```

## Tests and build

```bash
mvn clean test
mvn -B clean package
```

The test profile uses an isolated in-memory H2 database; the local runtime profile uses a persistent file database. Production uses PostgreSQL. Run the tests before deploying changes.

## Project structure

```text
.
├── .env.example
├── .gitignore
├── .vscode/extensions.json
├── Procfile
├── README.md
├── pom.xml
├── railway.json
└── src
    ├── main
    │   ├── java/com/example/employee
    │   │   ├── EmployeeManagementApplication.java
    │   │   ├── controller/
    │   │   ├── dto/
    │   │   ├── entity/
    │   │   ├── repository/
    │   │   └── service/
    │   └── resources
    │       ├── application.properties
    │       ├── application-local.properties
    │       ├── application-prod.properties
    │       ├── db/migration/
    │       └── static/
    └── test
        ├── java/com/example/employee/
        └── resources/application-test.properties
```






---------------------------------------------------------------------------------------------------------------

Screenshot
-----------------------------------------------------------------------------------------------------------------
Dashboard

<img width="1345" height="573" alt="Screenshot 2026-12-07 110611" src="https://github.com/user-attachments/assets/fd9fe168-3a75-4ba8-b4f0-ed7fa5093aad" />


Edit page

<img width="1355" height="578" alt="Screenshot 2026-12-07 110813" src="https://github.com/user-attachments/assets/ca9c0379-c56c-4468-8f80-1e1f68e51003" />


Delete file

<img width="1344" height="634" alt="Screenshot 2026-12-07 110920" src="https://github.com/user-attachments/assets/eb760282-b7de-45ab-9966-fef3a089c2f9" />



Search by salary

<img width="1257" height="594" alt="Screenshot 2026-12-07 111358" src="https://github.com/user-attachments/assets/fb2c8577-faa5-48a6-8fd0-9d6a4d092d78" />

Show all employees

<img width="1257" height="594" alt="Screenshot 2026-12-07 111358" src="https://github.com/user-attachments/assets/6cf70002-4cee-4fbd-afc9-091192881ae2" />
