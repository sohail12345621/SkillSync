# SkillSync – Skill Exchange Platform

A peer-to-peer skill exchange platform where users trade knowledge instead of money. A user teaches one skill and learns another; a match exists only when both users can teach what the other wants to learn.

## Stack

**Backend:** Java 21, Spring Boot 3, Spring Web, Spring Data JPA, Validation, Lombok, Maven, MySQL
**Frontend:** React (Vite), React Router, Axios, CSS

## Project Structure

```
skillsync/
├── backend/   # Spring Boot REST API
└── frontend/  # React SPA
```

## Backend Setup

1. Create a MySQL database (or let it auto-create via `createDatabaseIfNotExist=true`).
2. Update credentials in `backend/src/main/resources/application.properties` if needed (defaults: `root` / `root`, DB `skillsync_db`).
3. Run:
   ```bash
   cd backend
   mvn spring-boot:run
   ```
4. API available at `http://localhost:8080/api`

## Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

App available at `http://localhost:5173`

## Core Modules

- **Users** – CRUD for platform users
- **Offer Skill** – users list skills they can teach
- **Want Skill** – users list skills they want to learn
- **Matches** – mutual matching engine (A teaches what B wants, and B teaches what A wants)
- **Sessions** – schedule, update, and rate skill-exchange sessions

## Matching Logic

A match is created when User A offers a skill User B wants, **and** User B offers a skill User A wants. Trigger a search via `POST /api/matches/find/{userId}`.

## Key REST Endpoints

| Resource | Endpoints |
|---|---|
| Users | `GET/POST /api/users`, `GET/PUT/DELETE /api/users/{id}` |
| Skills Offered | `GET/POST /api/skills-offered`, `GET/PUT/DELETE /api/skills-offered/{id}` |
| Skills Wanted | `GET/POST /api/skills-wanted`, `GET/PUT/DELETE /api/skills-wanted/{id}` |
| Matches | `POST /api/matches/find/{userId}`, `GET /api/matches`, `PATCH /api/matches/{id}/status` |
| Sessions | `POST /api/sessions`, `GET /api/sessions`, `PUT /api/sessions/{id}`, `PATCH /api/sessions/{id}/rate` |

## Excluded (by design)

JWT, OAuth, Payments, Chat, Notifications, Docker, Redis, Kafka, AI, Microservices.
