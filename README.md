# Letter of Recommendation (LoR) Generation System

A microservices-based system for managing alumni data and generating Letters of Recommendation, built with Spring Boot and PostgreSQL, and orchestrated via Docker Compose.

## Project Structure
- **alumni-service:** Handles alumni and university data (Java Spring Boot, port 8081)
- **lor-service:** Handles LoR requests and document uploads (Java Spring Boot, port 8082)
- **postgres:** PostgreSQL database (port 5432)

---

## Prerequisites
- [Docker](https://docs.docker.com/get-docker/) and [Docker Compose](https://docs.docker.com/compose/install/)
- (Optional for development) Java 17+, Maven

---

## Quick Start

1. **Clone the repository:**
   ```sh
   git clone <your-repo-url>
   cd lor-backend
   ```
2. **Start all services (including the database):**
   ```sh
   docker-compose up --build
   ```
   - This will build both Java services and start the PostgreSQL database.
   - The first build may take a few minutes.

3. **Access the APIs:**
   - Alumni Service: [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)
   - LoR Service: [http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html)
   - Database: `localhost:5432` (DB: `lor_db`, User: `lor_user`, Pass: `lor_pass`)

---

## Database Setup & Scripts

- **How is the database run?**
  - The PostgreSQL database is started automatically via Docker Compose. No manual setup is required.
  - Connection details are set in `docker-compose.yml` and the Spring Boot services connect automatically.
- **Where are the database scripts?**
  - If you need to initialize tables or seed data, place `.sql` scripts in the `alumni-service/src/main/resources` or `lor-service/src/main/resources` directories as `schema.sql` or `data.sql`. Spring Boot will auto-run these on startup.
  - By default, the services use JPA/Hibernate to auto-create tables based on Java entities. If you want custom scripts, add them as described above.

---

## Making Code Changes

- Edit your code in the respective service directory (`alumni-service` or `lor-service`).
- To rebuild and restart a single service:
  ```sh
  docker-compose build alumni-service
  docker-compose up alumni-service
  # or for lor-service
  docker-compose build lor-service
  docker-compose up lor-service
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

### How is the database run?
- The PostgreSQL database is managed by Docker Compose and runs in its own container. You do not need to install or configure PostgreSQL manually.

### Where are the SQL scripts?
- By default, tables are created automatically by JPA/Hibernate. If you need custom SQL scripts, add them as `schema.sql` or `data.sql` in the `src/main/resources` directory of either service.

### How do I connect to the database manually?
- Use any PostgreSQL client and connect to `localhost:5432` with the credentials above.

### How do I reset the database?
- Run `docker-compose down -v` to remove all containers and volumes (this will delete all data!).

---

## License
MIT (or your license here)

---

## Data Persistence
- Your PostgreSQL data is stored in a Docker volume (`postgres_data`). It will not be lost when you stop/restart containers.

---

## Customization
- **Database credentials** can be changed in `docker-compose.yml` (must match in your Spring configs).
- **Ports** can be changed in `docker-compose.yml`.

---

## Troubleshooting
- If you change dependencies or Maven wrapper, delete the old build cache: `docker-compose build --no-cache`
- For logs: `docker-compose logs <service-name>`

---

[//]: # (## Questions?)

[//]: # (If you need more help, just ask!)

[//]: # ()
[//]: # (---)
