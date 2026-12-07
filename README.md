# Student Representative System

## Run locally on Windows

Install JDK 17 or 21, start MySQL, and create the development database once in MySQL Workbench:

```sql
CREATE DATABASE IF NOT EXISTS student_representative;
```

Open PowerShell in the extracted folder containing dev.ps1. Run `.\dev.ps1` and enter the MySQL password when prompted. The default user is root. To use another account, first set `$env:SPRING_DATASOURCE_USERNAME = 'your_user'`. To use another database, set SPRING_DATASOURCE_URL to its JDBC URL. Use a development schema where the account can create and update tables. The API listens on port 2069. Press Ctrl+C to stop it.

## Eclipse

Choose File → Import → Maven → Existing Maven Projects and select StudentRepresentativeSystem. For debugging, set SPRING_DATASOURCE_PASSWORD and any database overrides in the Environment tab of the Java launch configuration. Run StudentRepresentativeSystemApplication in Debug mode with the launcher stopped.

## GitHub Actions

Keep .github/workflows at the repository root and StudentRepresentativeSystem beside it. Push these files to enable the backend workflow. Each push and pull request runs the existing Spring context test against a temporary MySQL service and builds the JAR using the Maven wrapper. 

## React portal

Install Node.js 22.12 or newer alongside Java and MySQL. The Windows launcher installs frontend dependencies, builds React and starts Spring Boot. Open http://localhost:2069/index.html after startup.

For live editing, start the backend in Eclipse, then run `npm ci` and `npm run dev` inside frontend. Open the local address shown by Vite. Development requests are proxied to port 2069. The production build uses same-origin routes by default. Set VITE_API_BASE before building for a separate API origin.

Students can register and edit profiles, faculty can view their profile, and administrators can manage directories. Student registration requires an unused student ID. Use existing faculty and administrator accounts to sign in.

## Report API

Successful student, faculty and admin sign-ins establish a server-side session. Use the same browser origin or the included Vite proxy. For API clients, retain the JSESSIONID cookie between requests. Use POST /logout to end the session.

| Method and route | Who | Behavior |
| --- | --- | --- |
| POST /reports | Student | Accepts title (1–120 characters) and description (1–4000). Returns 201 with the saved report. |
| GET /reports | Signed-in users | Lists the student's own reports or all reports for faculty and administrators, newest first. |
| PATCH /reports/{id}/status | Faculty, admin | Accepts a status of IN_REVIEW or RESOLVED and returns the updated report. |

Reports start as SUBMITTED. MySQL stores the report, its owner and its creation time. The development configuration uses Hibernate schema update. Protected endpoints return 401 for a missing session and 403 for a disallowed role. Existing account storage still uses plaintext passwords. Use demonstration accounts for local development.
