# DevResourceHub – Task Manager Application

## Team Member A – Auth & Integration Scope

This project contains the Authentication infrastructure and Frontend-Backend integration glue for the DevResourceHub application.

### Technologies
- **Backend**: Spring Boot 3.3+, Java 21, PostgreSQL, JWT, Lombok, MapStruct.
- **Frontend**: React 18+ (Standard CRA-style), Axios.

### Setup Instructions

#### Backend Setup
1. Ensure PostgreSQL is running and a database named `devresourcehub` is created.
2. Update `src/main/resources/application.properties` with your database credentials if different from default (`postgres`/`postgres`).
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
   The backend will start on `http://localhost:8080/api/v1`.

#### Frontend Setup
1. Navigate to the `frontend` directory:
   ```bash
   cd frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the React app:
   ```bash
   npm start
   ```
   The frontend will start on `http://localhost:3000`.

### API Endpoints (Auth)
- `POST /api/v1/auth/register`: Register a new user.
- `POST /api/v1/auth/login`: Login and receive a JWT token.

### Security
All endpoints except `/api/v1/auth/**` require a valid Bearer token in the `Authorization` header.

// OWNED BY TEAM MEMBER A – DO NOT MODIFY
