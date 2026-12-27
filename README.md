# Hospital Appointment System

A RESTful hospital appointment management backend built with **Java 21** and **Spring Boot 3.5.6**. The application provides APIs for patient registration, doctor management, appointment scheduling, appointment lookup, and cancellation.

## Overview

The project follows a layered Spring Boot architecture that separates HTTP handling, business logic, persistence, and domain models. It is a backend/API project and does not include a web-based frontend.

## Features

- Register and retrieve patient records.
- Add and retrieve doctor records.
- Book appointments for existing patients and doctors.
- Retrieve appointments by patient, doctor, and date.
- Cancel existing appointments.
- Validate incoming request data.
- Handle application exceptions centrally.
- Detect duplicate patient records and conflicting appointment bookings.

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java 21 | Programming language |
| Spring Boot 3.5.6 | Application framework |
| Spring Web | REST API endpoints |
| Spring Data JPA | Persistence abstraction |
| Hibernate | ORM implementation |
| Jakarta Bean Validation | Request validation |
| H2 Database | In-memory relational database |
| Maven | Dependency and build management |

## Project Structure

```text
src/
└── main/
    ├── java/com/abhinav/hospital/
    │   ├── controller/       # REST API controllers
    │   ├── entity/           # JPA entities and appointment status
    │   ├── exception/        # Custom exceptions and global handler
    │   ├── repository/       # Spring Data repositories
    │   ├── service/          # Application business logic
    │   └── HospitalAppointmentApplication.java
    └── resources/
        └── application.properties
docs/
└── TESTING-SUMMARY.md
pom.xml
```

## Getting Started

### Prerequisites

- JDK 21 or later
- Apache Maven 3.9+ (or a compatible Maven installation)

### Run locally

Clone the repository:

```bash
git clone https://github.com/shahid-2153/Hospital-Appointment-System.git
cd Hospital-Appointment-System
```

Start the application:

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`.

Build the project:

```bash
mvn clean package
```

## Database Configuration

The application uses an H2 in-memory database.

| Setting | Value |
| --- | --- |
| JDBC URL | `jdbc:h2:mem:hospitaldb` |
| Username | `sa` |
| Password | Blank |
| H2 Console | `http://localhost:8080/h2-console` |

The database is in-memory, so records are not retained after the application stops.

## REST API Reference

All endpoints are relative to `http://localhost:8080`.

### Patients

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/patients` | Register a patient |
| `GET` | `/api/patients` | Retrieve all patients |
| `GET` | `/api/patients/{id}` | Retrieve a patient by ID |

Example request:

```json
{
  "fullName": "Aman Sharma",
  "email": "aman@example.com",
  "phone": "+91 9876543210"
}
```

### Doctors

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/doctors` | Add a doctor |
| `GET` | `/api/doctors` | Retrieve all doctors |
| `GET` | `/api/doctors/{id}` | Retrieve a doctor by ID |

Example request:

```json
{
  "fullName": "Dr. Meera Singh",
  "department": "Cardiology",
  "email": "meera@hospital.com"
}
```

### Appointments

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/appointments/book?patientId={id}&doctorId={id}` | Book an appointment |
| `GET` | `/api/appointments` | Retrieve all appointments |
| `GET` | `/api/appointments/{id}` | Retrieve an appointment by ID |
| `GET` | `/api/appointments/patient/{patientId}` | Retrieve a patient's appointments |
| `GET` | `/api/appointments/doctor/{doctorId}?date=YYYY-MM-DD` | Retrieve a doctor's appointments for a date |
| `PATCH` | `/api/appointments/{id}/cancel` | Cancel an appointment |

Example appointment request body:

```json
{
  "appointmentDate": "2027-01-10",
  "appointmentTime": "10:30:00",
  "reason": "Regular check-up"
}
```

For booking, provide the patient and doctor IDs as query parameters together with the request body.

## Testing Resources

The repository includes API testing notes and a Postman testing evidence PDF. The available test material covers patient and doctor operations, appointment booking and cancellation, retrieval scenarios, invalid identifiers, and validation cases.

See `docs/TESTING-SUMMARY.md` and `Patient_Appointment_API_Testing_Screenshots.pdf`.

## Current Scope and Limitations

- H2 is configured as an in-memory database; records reset when the application restarts.
- The project exposes REST APIs only; no frontend interface is included.
- Appointment conflict checks are implemented in the service layer. A production deployment should additionally enforce slot consistency transactionally at the database level.
- Authentication, role-based authorization, audit logging, and concurrency-focused booking controls are outside the current implementation.

## Potential Enhancements

- Add authentication and role-based access for administrators, doctors, and patients.
- Integrate a persistent database such as PostgreSQL or MySQL.
- Add OpenAPI/Swagger documentation.
- Introduce integration tests and automated CI checks.
- Add appointment notifications and reminders.
- Strengthen booking consistency with database constraints and transaction-level locking.

---

**Repository:** [Hospital-Appointment-System](https://github.com/shahid-2153/Hospital-Appointment-System)
