# First-Java-CRUD-REST

**Student ID:** 72866

Spring Boot + Vaadin CRUD application for managing customers, extended with a REST API.
The web UI and the REST API share the same H2 in-memory data.

## Run
Requires JDK 17+ and Maven.

    mvn spring-boot:run

- UI: http://localhost:8080
- API: http://localhost:8080/api/customers

## API endpoints
| Method | Endpoint | Description | Status codes |
|--------|----------|-------------|--------------|
| GET | /api/customers | All customers | 200 |
| GET | /api/customers?name=John | Filter by first or last name | 200 |
| GET | /api/customers/{id} | One customer | 200, 404 |
| POST | /api/customers | Create | 201, 400 |
| PUT | /api/customers/{id} | Update | 200, 400, 404 |
| DELETE | /api/customers/{id} | Delete | 204, 404 |
| GET | /api/info | studentId, applicationName, version | 200 |
| GET | /api/customers/statistics | totalCustomers, contributorStudentId | 200 |

## Example requests
    curl http://localhost:8080/api/info
    curl "http://localhost:8080/api/customers?name=bauer"
    curl -X POST http://localhost:8080/api/customers \
      -H "Content-Type: application/json" \
      -d '{"firstName":"John","lastName":"Smith","email":"john@example.com"}'
    curl -X DELETE http://localhost:8080/api/customers/1

More examples: `requests.http` (IntelliJ HTTP Client).

## Pull Requests
- Partner's PR to this repo: TODO link
- My PR to partner's repo: TODO link

## Screenshots
See the `doc/` directory.
