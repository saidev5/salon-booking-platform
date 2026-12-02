# Salon Booking Platform

A microservices-based salon booking application built as a portfolio project. It is designed to show production-style backend architecture: service discovery, centralized configuration, an API gateway, OAuth2/OIDC security, event-driven messaging, and containerized deployment.

## Overview

The Salon Booking Platform lets customers discover salons, browse services, and book appointments with stylists. Salon owners can manage their services, staff, availability, and bookings.

**Key features (planned):**

- Customer registration and login (via Keycloak)
- Salon and service catalog with search
- Stylist availability and appointment booking
- Booking confirmations and reminders through notifications
- Payment handling
- Reviews and ratings
- Salon owner dashboard

## Architecture

> 🚧 **Placeholder:** an architecture diagram and service breakdown will be added as the services are built.

Planned high-level components:

- **API Gateway** (Spring Cloud Gateway): a single entry point that handles routing and token relay
- **Service Discovery** (Eureka) and **Config Server** (Spring Cloud Config)
- **Domain services**: User, Salon, Booking, Payment, Notification, Review
- **Identity provider**: Keycloak (OAuth2 / OpenID Connect)
- **Messaging**: Kafka for domain events, RabbitMQ for task and notification queues
- **Persistence**: PostgreSQL, with one database per service
- **Frontend**: a React + TypeScript single-page app

## Tech Stack

| Layer            | Technology                                      |
|------------------|-------------------------------------------------|
| Language         | Java 21                                         |
| Backend          | Spring Boot 3, Spring Data JPA, Spring Security |
| Microservices    | Spring Cloud (Gateway, Eureka, Config, OpenFeign) |
| Security         | Keycloak (OAuth2 / OIDC, JWT)                   |
| Event Streaming  | Apache Kafka                                    |
| Message Queue    | RabbitMQ                                        |
| Database         | PostgreSQL                                      |
| Frontend         | React, TypeScript                               |
| Build            | Maven, npm                                      |
| Containerization | Docker, Docker Compose                          |

## Roadmap

- [ ] **Phase 1: Project Setup.** Repository structure, Maven parent POM, Docker Compose for infrastructure (PostgreSQL, Kafka, RabbitMQ, Keycloak)
- [ ] **Phase 2: Core Infrastructure.** Config Server, Eureka discovery server, API Gateway
- [ ] **Phase 3: Security.** Keycloak realm setup and OAuth2 resource servers, with JWT validation at the gateway and in each service
- [ ] **Phase 4: User & Salon Services.** User profiles, salon CRUD, service catalog, and stylist management
- [ ] **Phase 5: Booking Service.** Availability, appointment booking, and conflict handling
- [ ] **Phase 6: Event-Driven Messaging.** Kafka domain events (booking created or cancelled) and RabbitMQ notification queues
- [ ] **Phase 7: Payment & Notification Services.** Payment processing flow, plus email/SMS notifications and reminders
- [ ] **Phase 8: Frontend.** React + TypeScript app with Keycloak login, booking flow, and owner dashboard
- [ ] **Phase 9: Testing & Observability.** Unit and integration tests (Testcontainers), centralized logging, metrics, and tracing
- [ ] **Phase 10: Deployment.** Dockerize all services, a CI/CD pipeline, and final documentation
