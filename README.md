# Employee Management System

Employee Management System is a full-stack HR operations platform for HR teams and employees. It combines a Spring Boot backend with a React dashboard so employee records, role-based access, profile workflows, and analytics can be managed from one place.

## Features

- HR and employee role-based access flows
- Employee record create, read, update, and delete operations
- Employee search and profile views
- Google OAuth2 login support
- Session-based security with Spring Security
- Dashboard charts for HR analytics
- MySQL persistence with Spring Data JPA
- React frontend with Material UI components
- Jenkins pipeline for build automation

## Tech Stack

### Backend

- Java 17
- Spring Boot 3.4
- Spring Web
- Spring Security
- Spring OAuth2 Client
- Spring Data JPA
- MySQL
- Maven

### Frontend

- React 18
- Material UI
- Axios
- React Router
- Chart.js
- React Chart.js 2

### DevOps

- Jenkins
- Maven Wrapper
- npm

## Architecture

```mermaid
flowchart TD
    A["React HR dashboard"] --> B["Axios API client"]
    B --> C["Spring Boot REST controllers"]
    C --> D["Service layer"]
    D --> E["Spring Data JPA repositories"]
    E --> F["MySQL database"]
    A --> G["Google OAuth login"]
    G --> H["Spring Security OAuth2"]
    H --> C
    I["Jenkins pipeline"] --> J["Backend and frontend build checks"]
```

## Project Structure

```text
employee-management-system/
├── HRportal/
│   ├── pom.xml
│   └── src/main/java/com/hrconnect/portal/
├── HRportal-Frontend/
│   ├── package.json
│   └── src/
├── Jenkinsfile
└── README.md
```

## Configuration

The backend reads database and OAuth settings from environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/hr_connect
DB_USERNAME=root
DB_PASSWORD=
GOOGLE_CLIENT_ID=
GOOGLE_CLIENT_SECRET=
GOOGLE_REDIRECT_URI=http://localhost:8080/login/oauth2/code/google
```

No production secrets are stored in this repository.

## Run Backend

```bash
cd HRportal
./mvnw spring-boot:run
```

The backend starts on:

```text
http://localhost:8080
```

## Run Frontend

```bash
cd HRportal-Frontend
npm install
npm start
```

The frontend starts on:

```text
http://localhost:3000
```

## Notes

This project is structured as a practical employee management portal: the backend owns authentication, employee records, persistence, and API rules, while the frontend focuses on dashboards, forms, search, and employee-facing views.
