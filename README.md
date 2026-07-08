# Explore With Me (EWM) 🌍

![Java](https://img.shields.io/badge/Java-21-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3-green.svg)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue.svg)
![Docker](https://img.shields.io/badge/Docker_Compose-Ready-blue.svg)

**Explore With Me** is a microservice-based backend platform for event discovery and community gatherings. Users can create events, manage participation requests, leave comments, and rate events. 

This is a collaborative educational project developed by a team of backend engineers to practice microservice communication, containerization, API layering and complex testing.

## 🏗 Architecture
The system consists of two independent services communicating via REST, each with its own isolated PostgreSQL database:

1. **EWM Main Service (`:8080`):** The core monolith handling users, events, categories, event compilations, requests, and comments.
2. **Stats Service (`:9090`):** A dedicated telemetry microservice that collects endpoint hits and calculates unique views. The Main Service queries this server asynchronously to enrich event DTOs with view statistics.

## 👨‍💻 My Contribution (Team Collaboration)
As a member of the team, I was responsible for the following domains and tasks:
* **Event Compilations Domain:** Developed the full CRUD API for event compilations (curated collections of events pinned to the main page).
* **Rating System:** Designed and implemented a Like/Dislike rating system for events, including dynamic calculation of event popularity.
* **Refactoring & QA:** Performed code reviews, refactored shared modules, and wrote unit/integration tests for my specific domains to ensure build stability via GitHub Actions.

## 🛠 Tech Stack
* **Core:** Java 21, Spring Boot 3.3 (Web, Data JPA, Validation)
* **Databases:** PostgreSQL (Production), H2 (Testing)
* **Inter-service Communication:** Spring `RestTemplate` (StatsClient)
* **Infrastructure:** Docker, Docker Compose, GitHub Actions (CI)
* **Quality Assurance:** JUnit 5, Checkstyle, SpotBugs, JaCoCo (Test Coverage)

## 🚀 How to Run

The entire infrastructure (2 Spring Boot apps + 2 PostgreSQL databases) is fully containerized and easy to deploy with Docker.

1. Clone the repository:
   ```bash
   git clone https://github.com/h0ttab/explore-with-me.git
   cd explore-with-me
   ```
2. Create an `.env` file in the root directory and define database credentials. See `.env.example` in the project root directory for an example.
3. Build and run via Docker Compose:
   ```bash
   docker-compose up --build -d
   ```

## 📖 API Documentation & Testing
The project includes a comprehensive Postman collection containing predefined requests for all endpoints (Admin, Private, and Public APIs), as well as OpenAPI documentation.

Import the `postman_collection.json` (located in the `postman/` directory of this repository) into your Postman workspace.

The API specifications and schemas are strictly aligned with the Postman environments provided and can be found in `ewm-main-service-spec.json` and `ewm-stats-service-spec.json` files.
