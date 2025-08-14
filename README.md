# Microservices Demo (Feign + Kafka) — Fully Runnable with Docker Compose

This project contains 4 Spring Boot services and Kafka/ZooKeeper, all runnable with Docker Compose.

Services:
- `api-gateway` (Spring Cloud Gateway)
- `appointment-service` (Feign client + Kafka producer)
- `availability-service` (REST endpoint for availability)
- `notification-service` (Kafka consumer)

## Prerequisites
- Docker & Docker Compose
- (Optional) Java 17 + Maven (only needed if you want to run outside Docker)

## Quick Start

```bash
# From the project root:
docker compose up --build
```

- Gateway exposed at: http://localhost:8080
- Appointment service: http://localhost:8081
- Availability service: http://localhost:8082

### Test the flow
Create an appointment (doctor available at any time except `10:30`):

```bash
curl -X POST "http://localhost:8080/appointments?doctorId=101&time=10:00"
# -> Appointment confirmed: <uuid>

curl -X POST "http://localhost:8080/appointments?doctorId=101&time=10:30"
# -> Doctor not available!
```

`notification-service` will log Kafka events like:

```
📩 Sending notification for appointment: AppointmentBookedEvent[appointmentId=..., doctorId=..., time=...]
```

## Project Structure
```
microservices-demo/
├── docker-compose.yml
├── pom.xml               (parent)
├── api-gateway/
├── appointment-service/
├── availability-service/
└── notification-service/
```

## Notes
- Feign calls use service DNS names inside Docker network (e.g., `http://availability-service:8082`).
- Kafka topic `appointment-booked` is created by Spring on startup.
- Change versions in parent `pom.xml` if needed.
