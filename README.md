# Forms

_Service that stores forms for Katla: the forms, their versions with JSON schema and UI schema, the questions in each version, and the answers (form data) that employees submit._

## Getting Started

### Prerequisites

- **Java 25 or higher**
- **Maven**
- **MariaDB**
- **Docker** (for the local database and for the tests)
- **Git**

### Installation

1. **Clone the repository:**

   ```bash
   git clone https://github.com/Public-Service-as-a-Service/api-service-forms.git
   cd api-service-forms
   ```
2. **Configure the application:**

   Before running the application, you need to set up configuration settings.
   See [Configuration](#configuration)

   **Note:** Ensure all required configurations are set; otherwise, the application may fail to start.

3. **Start the database:**

   See [Local Database](#local-database).

4. **Build and run the application:**

   ```bash
   mvn spring-boot:run
   ```

## Dependencies

This microservice does not depend on any other service.

## API Documentation

When the application is running, the API documentation is available through Swagger UI at the path `/api-docs`.

## Usage

### API Endpoints

- `/{municipalityId}/forms/published` <-- Fetch all published forms.
- `/{municipalityId}/forms/published/{formId}` <-- Fetch a specific published form.

### Example Request

Examples will be added when the first endpoints are in place.

## Configuration

Configuration is crucial for the application to run successfully. Ensure all necessary settings are configured in `application.yml`.

### Key Configuration Parameters

- **Database Settings:**

  The database connection is read from environment variables:

  |     Variable      |           Description            |
  |-------------------|----------------------------------|
  | `ENV_DB_URL`      | JDBC URL to the MariaDB database |
  | `ENV_DB_USERNAME` | Database user                    |
  | `ENV_DB_PASSWORD` | Database password                |

  Put them in a `.env` file in the project root (it is ignored by git) or in the run configuration of your IDE. Never commit them.

### Local Database

Run MariaDB locally in Docker, for example with a `docker-compose.yml` in the project root (it is ignored by git):

```bash
docker compose up -d     # start
docker compose down      # stop
docker compose down -v   # stop and remove all data
```

### Seed data during development

Use profile `local` to load database with test data. Data is loaded from `src/resources/db/testdata/R__seed_test_form.sql`.

In IntelliJ, set *Active profiles* to `local` in the run configuration.

**Note:** Once the database has the test data, always start with `local`. Without it Flyway will try to find the seed data migration, and complain. Run `docker compose down -v` to start over.

### Database Initialization

The project is set up with Flyway for database migrations. Flyway is enabled in `application.yml`, so the schema is created when the application starts.

```yaml
spring:
  flyway:
    enabled: true
```

- **No additional setup is required** for database initialization, as long as the database connection settings are correctly configured.

### Running Tests

Docker must be running, since the tests start MariaDB with Testcontainers.

```bash
mvn clean verify
```

Format the code before you commit:

```bash
mvn dept44-formatting:apply
```

### Additional Notes

- **Application Profiles:**

  The profile `local` is used for development, loads seed data to local database.
  The profile `junit` is used by the unit tests and `it` by the integration tests.

- **Logging Configuration:**

  Adjust logging levels if necessary.

## Data Model

The database schema is created by Flyway from `src/main/resources/db/migration`.

|      Table      |                                              Description                                               |
|-----------------|--------------------------------------------------------------------------------------------------------|
| `form`          | A form. Unique per municipality, owner and form key. Holds the target namespace and case type for errands.    |
| `form_version`  | A version of a form with status `DRAFT`, `PUBLISHED` or `ARCHIVED`, its JSON schema and its UI schema. |
| `form_question` | A question in a form version. A question can be shown only when another question has a given value.    |
| `form_data`     | Answers to a form version, stored as JSON, with status `IN_PROGRESS`, `SUBMITTED` or `COMPLETED`.      |

## Contributing

Contributions are welcome! Please see [CONTRIBUTING.md](https://github.com/Sundsvallskommun/.github/blob/main/.github/CONTRIBUTING.md) for guidelines.

## License

This project is licensed under the [MIT License](LICENSE).

---

© 2026 Sundsvalls kommun
