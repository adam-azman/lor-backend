# Letter of Recommendation (LoR) Generation System

A microservices-based system for managing alumni data and generating Letters of Recommendation, built with Spring Boot and PostgreSQL, and orchestrated via Docker Compose.

---

## Project Structure

- **postgres:** PostgreSQL database (port 5432)
- **auth-service:** Handles authentication, JWT token management, and user roles (Java Spring Boot, port 8085)
- **alumni-service:** Handles alumni and university data (Java Spring Boot, port 8082)
- **lor-service:** Handles LoR requests and document uploads (Java Spring Boot, port 8083)

---

## Prerequisites

- [Docker](https://docs.docker.com/get-docker/) and [Docker Compose](https://docs.docker.com/compose/install/)
- (Optional for development) Java 17+, Maven

---

## Quick Start

1. **Clone the repository:**
   ```sh
   git clone https://github.com/adam-azman/lor-backend.git
   cd lor-backend
   ```

2. **Start all services, including the database:**
   ```sh
   docker-compose up --build
   ```
    - This will build all Java services (auth-service, alumni-service, lor-service) and start the PostgreSQL database.
    - Note: The initial build may take a few minutes.

3. **Access the APIs:**
    - Auth Service: [http://localhost:8085/swagger-ui.html](http://localhost:8085/swagger-ui.html)
    - Alumni Service: [http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html)
    - LoR Service: [http://localhost:8083/swagger-ui.html](http://localhost:8083/swagger-ui.html)
    - Database: `localhost:5432`
        - DB: `lor_db`
        - User: `lor_user`
        - Pass: `lor_pass`

---

## Making Code Changes

- Edit the code in the respective service directory (`alumni-service` or `lor-service`).
- To rebuild and restart a single service:
   ```sh
   docker-compose up --build -d alumni-service
   # or
   docker-compose up --build -d lor-service
   # or
   docker-compose up --build -d auth-service
   ```
- Or, to rebuild everything:
   ```sh
   docker-compose up --build
   ```

---

## Stopping All Services

```sh
docker-compose down
```

---

## FAQ

### How do I connect to the database manually?
- Use any PostgreSQL client and connect to `localhost:5432` with the credentials above.

### How do I reset the database?
- Run `docker-compose down -v` to remove all containers and volumes (this will delete all data!).

---

## Data Persistence

- Your PostgreSQL data is stored in a Docker volume (`postgres_data`). It will not be lost when you stop/restart containers.

---

## Customization

- **Database credentials** can be changed in `docker-compose.yml` (ensure they match your Spring configurations).
- **Ports** can be customized in `docker-compose.yml`.

---

## Troubleshooting

- If you change dependencies or the Maven wrapper, rebuild without cache:
  ```sh
  docker-compose build --no-cache
  ```
- To view service logs:
  ```sh
  docker-compose logs <service-name>
  ```

---


[//]: # (## Questions?)

[//]: # (If you need more help, just ask!)

[//]: # ()
[//]: # (---)
