# RideShare Backend – Spring Boot + MongoDB

A mini Ride Sharing backend application built using Spring Boot, MongoDB Atlas, and JWT Authentication. This project demonstrates clean backend architecture, role-based access control, and a real-world ride workflow (request → accept → complete).

---

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Security
- JWT (JSON Web Token)
- MongoDB Atlas (Cloud)
- Maven
- Postman (API testing)

---

## Project Structure

```
src/
└── main/
    ├── java/
    │   └── com.archit.rideshare/
    │       ├── controller
    │       ├── service
    │       ├── repository
    │       ├── model
    │       ├── dto
    │       ├── config
    │       ├── exception
    │       └── util
    └── resources/
        └── application.properties
```

**Architecture followed:** Controller → Service → Repository

---

## User Roles

Two roles are supported in the system:

- **ROLE_USER** – Passenger
- **ROLE_DRIVER** – Driver

Roles are normalized on registration. For example, sending USER automatically becomes ROLE_USER.

---

## Authentication & Security

- Passwords are encrypted using BCrypt
- Login returns a JWT token
- JWT must be sent in every protected request using this header:
  ```
  Authorization: Bearer <token>
  ```
- Stateless authentication (no sessions)
- Role-based access control enforced using Spring Security

---

## Ride Workflow

1. User requests a ride
2. Driver views pending ride requests
3. Driver accepts a ride
4. Ride is completed by either the user or the driver

**Ride statuses used:**
- REQUESTED
- ACCEPTED
- COMPLETED

---

## API Endpoints

### Public APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register user or driver |
| POST | `/api/auth/login` | Login and receive JWT |

### USER APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/rides` | Request a new ride |
| GET | `/api/v1/user/rides` | View own rides |
| POST | `/api/v1/rides/{id}/complete` | Complete a ride |

### DRIVER APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/driver/rides/requests` | View pending ride requests |
| POST | `/api/v1/driver/rides/{id}/accept` | Accept a ride |
| POST | `/api/v1/rides/{id}/complete` | Complete a ride |

---

## Sample Requests

### Register USER

```http
POST /api/auth/register
Content-Type: application/json

{
  "uname": "john",
  "pwd": "1234",
  "role": "USER"
}
```

### Login

```http
POST /api/auth/login

{
  "uname": "john",
  "pwd": "1234"
}
```

### Request a Ride

```http
POST /api/v1/rides
Authorization: Bearer <token>

{
  "pickLoc": "Koramangala",
  "dropLoc": "Indiranagar"
}
```

---

## Error Handling

Global exception handling is implemented using RestControllerAdvice.

**Standard error response format:**

```json
{
  "error": "BAD_REQUEST",
  "message": "invalid creds",
  "status": 400,
  "timestamp": "2025-12-08T14:32:10Z"
}
```

**Handled cases include:**
- Validation errors
- Resource not found
- Invalid ride state transitions
- Authentication and authorization failures

---

## Database

**MongoDB Atlas (Cloud)**

**Collections:**
- users
- rides

Collections are automatically created by Spring Data MongoDB.

---

## How to Run

1. Clone the repository
2. Open the project in VS Code or IntelliJ
3. Configure MongoDB Atlas URI in `application.properties`
4. Run `RideshareApplication.java`
5. Server starts on:
   ```
   http://localhost:8081
   ```

---

## Highlights

- Clean layered backend architecture
- Secure JWT-based authentication
- Role-based authorization
- Cloud database (MongoDB Atlas)
- Realistic ride workflow
- Proper exception handling

---

## Author

**Archit Kulkarni**  