# Trackly – Job Application Tracker

A full-stack job application tracking application for organizing applications and keeping track of interviews, reminders, and recruitment progress. The project contains a React frontend and a Spring Boot REST API backed by MySQL.

## Features

- **Application management:** Create, view, update, and delete job applications.
- **Recruitment status tracking:** Track stages such as Applied, Under Review, Shortlisted, Interview Scheduled, Interview Completed, Offer Received, Rejected, and Withdrawn.
- **Interview management:** Schedule and manage interviews, including round, date/time, mode, interviewer, location, meeting link, status, and feedback.
- **Reminders:** Create, update, complete, and delete reminders for interviews, follow-ups, and application deadlines.
- **Dashboard:** View application summaries, applications by job type, upcoming interviews, pending reminders, and recent applications.

## Tech Stack

**Frontend:** React 18, Vite, React Router, Axios, Bootstrap 5, Bootstrap Icons, React Icons  
**Backend:** Java 25, Spring Boot 4.2, Spring Web MVC, Spring Data JPA, Hibernate, Bean Validation, Maven  
**Database:** MySQL

## Project Structure

```text
jobtracker/
├── src/main/java/com/example/jobtracker/
│   ├── controller/       # REST controllers
│   ├── dto/              # Request and response objects
│   ├── entity/           # JPA entities and enums
│   ├── exception/        # Exception handling
│   ├── repository/       # Spring Data repositories
│   └── service/          # Business logic and implementations
└── src/main/resources/
    └── application.properties

jobtracker-frontend/
└── src/
    ├── api/              # Axios client and API modules
    ├── components/       # Reusable UI components
    ├── context/          # Toast notification context
    ├── hooks/            # Async data hook
    ├── pages/            # Dashboard, applications, interviews, reminders
    └── utils/            # Formatting helpers
```

## Getting Started

### Prerequisites

- JDK 25
- Node.js and npm
- MySQL Server
- Git

### 1. Create the database

```sql
CREATE DATABASE job_application_tracker;
```

### 2. Configure the backend

In `jobtracker/src/main/resources/application.properties`, configure the database connection. Supply credentials through environment variables:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/job_application_tracker
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
server.port=8080
```

Set `DB_USERNAME` and `DB_PASSWORD` in your environment before starting the backend.

### 3. Run the backend

From the `jobtracker` directory:

```bash
./mvnw spring-boot:run
```

On Windows, use:

```bat
mvnw.cmd spring-boot:run
```

The backend runs at `http://localhost:8080`.

### 4. Run the frontend

From the `jobtracker-frontend` directory:

```bash
npm install
```

Create a `.env` file:

```env
VITE_API_BASE_URL=http://localhost:8080/api
```

Then start the development server:

```bash
npm run dev
```

Open the local URL printed by Vite (normally `http://localhost:5173`).

## Main API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET, POST | `/api/job-applications` | List and create applications |
| GET, PUT, DELETE | `/api/job-applications/{id}` | Retrieve, update, and delete an application |
| POST, GET | `/api/job-applications/{id}/interviews` | Create and list interviews for an application |
| GET, PUT, DELETE | `/api/interviews/{id}` | Manage an interview |
| POST, GET | `/api/job-applications/{id}/reminders` | Create and list application reminders |
| GET | `/api/reminders/upcoming` | Get upcoming reminders |
| GET, PUT, DELETE | `/api/reminders/{id}` | Manage a reminder |
| PATCH | `/api/reminders/{id}/complete` | Mark a reminder complete |
| GET | `/api/dashboard/summary` | Get dashboard summary |
| GET | `/api/dashboard/applications-by-type` | Get application counts by job type |
| GET | `/api/dashboard/upcoming-interviews` | Get upcoming interviews |
| GET | `/api/dashboard/pending-reminders` | Get pending reminders |
| GET | `/api/dashboard/recent-applications` | Get recent applications |

The backend also contains an application status history controller and service. The current frontend README notes that no status-history API is exposed in the UI integration.

## Notes

- The frontend expects the backend API root to be `http://localhost:8080/api` unless `VITE_API_BASE_URL` is overridden.
- Ensure the backend permits requests from the Vite development origin if you encounter a CORS error.
- Do not commit database passwords or other secrets. Use environment variables or a local, untracked configuration file.

## Future Enhancements

- Authentication and user-specific application data.
- Automated email or calendar reminders.
- Automated tests for API endpoints and frontend workflows.
