# First-Java-CRUD-REST

**Student ID:** 72920
**Team partner:** venya72348, student ID: 72348

A Spring Boot + Vaadin CRUD application for customers (first name, last name), extended with a REST API.
Based on the official Spring guide [Creating CRUD UI with Vaadin](https://spring.io/guides/gs/crud-with-vaadin/).
The Vaadin UI and the REST API use the same repository and the same H2 in-memory data.

## Tech stack

- Java 17+
- Spring Boot 3.5
- Vaadin 24 (server-side Java UI)
- Spring Data JPA
- H2 in-memory database
- Maven (with Maven Wrapper)

## How to run

Requirements: JDK 17 or newer (`java -version`). No Maven installation needed.

Windows:

```
mvnw.cmd spring-boot:run
```

Linux / macOS:

```
./mvnw spring-boot:run
```

Then open http://localhost:8080 (UI) or http://localhost:8080/api/customers (API).
Stop the application with `Ctrl+C`. The database is in-memory, so changes are lost on restart.

## API endpoints

| Method | Endpoint | Description | Status codes |
|---|---|---|---|
| GET | /api/customers | All customers | 200 |
| GET | /api/customers?name=Bauer | Filter by first or last name | 200 |
| GET | /api/customers/{id} | Customer by ID | 200, 404 |
| POST | /api/customers | Create a customer | 201, 400 |
| PUT | /api/customers/{id} | Update a customer | 200, 400, 404 |
| DELETE | /api/customers/{id} | Delete a customer | 204, 404 |
| GET | /api/info | studentId, applicationName, version | 200 |
| GET | /api/customers/statistics | totalCustomers, contributorStudentId (implemented by my partner) | 200 |

## Example requests

```
curl http://localhost:8080/api/customers
curl "http://localhost:8080/api/customers?name=Bauer"
curl http://localhost:8080/api/customers/1
curl -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d "{\"firstName\":\"Anna\",\"lastName\":\"Kowalska\"}"
curl -X PUT http://localhost:8080/api/customers/1 -H "Content-Type: application/json" -d "{\"firstName\":\"Jan\",\"lastName\":\"Nowak\"}"
curl -X DELETE http://localhost:8080/api/customers/2
curl http://localhost:8080/api/info
curl http://localhost:8080/api/customers/statistics
```

## Project structure

```
First-Java-CRUD-REST/
├── doc/                                screenshots
├── src/main/java/com/example/crud/
│   ├── CrudWithVaadinApplication.java  entry point, loads sample data
│   ├── Customer.java                   JPA entity (id, firstName, lastName)
│   ├── CustomerRepository.java         Spring Data JPA repository
│   ├── CustomerRestController.java     REST endpoints /api/customers
│   ├── InfoController.java             GET /api/info
│   ├── MainView.java                   Vaadin UI: grid, filter
│   └── CustomerEditor.java             Vaadin form
└── pom.xml
```

## Pull Requests

- Partner's PR into this repository (statistics endpoint): https://github.com/Vladyslav72920/First-Java-CRUD-REST/pull/1
- My PR into partner's repository (statistics endpoint): https://github.com/venya72348/First-Java-CRUD-REST/pull/1

## Screenshots

Screenshots are in the `doc` folder: running application, GET, POST, PUT, DELETE, filtering, error response (404/400), /api/info, statistics.