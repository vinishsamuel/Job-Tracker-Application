# Trackly — Job Application Tracker frontend

React + Vite frontend for the Spring Boot Job Application Tracker backend.

## Requirements
- Node.js 18+
- Spring Boot backend running on `http://localhost:8080`
- MySQL configured for the backend

## Run
```bash
npm install
cp .env.example .env
npm run dev
```
Open the Vite URL (normally http://localhost:5173).

## API configuration
Set `VITE_API_BASE_URL` in `.env` to the backend API root. Default:
`http://localhost:8080/api`

The backend should allow cross-origin requests from the Vite origin (`http://localhost:5173`). If it does not, configure Spring MVC CORS or a Vite development proxy.

## Architecture
```
src/
  api/          Axios instance and endpoint modules
  components/   Reusable UI and layout components
  context/      Toast notifications
  hooks/        Async data-loading hook
  pages/        Dashboard, applications, interviews, reminders
  utils/        Formatting helpers
  constants.js  Backend enum values
  App.jsx       Route composition
  main.jsx      App bootstrap
```

## Backend endpoints used
- `GET /dashboard/summary`
- `GET /dashboard/applications-by-type`
- `GET /dashboard/upcoming-interviews`
- `GET /dashboard/pending-reminders`
- `GET /dashboard/recent-applications`
- `GET|POST /job-applications`
- `GET|PUT|DELETE /job-applications/{id}`
- `POST|GET /job-applications/{id}/interviews`
- `GET|PUT|DELETE /interviews/{id}`
- `POST|GET /job-applications/{id}/reminders`
- `GET /reminders/upcoming`
- `GET|PUT|DELETE /reminders/{id}`
- `PATCH /reminders/{id}/complete`

## Notes
- The backend does not expose a status-history controller, so the UI does not invent a status-history API.
- The interview and reminder controllers expose per-application list/create routes; the UI uses the dashboard upcoming endpoints for the global overview and per-application routes for management.
- Currency formatting currently uses INR and can be changed in `src/utils/format.js`.
