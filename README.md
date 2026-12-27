# Employee CRUD services

This Maven project contains three independent Spring Boot applications exposing the same employee CRUD operations over
REST, GraphQL, and gRPC. All three persist employees to the same MySQL `employees` table using Spring Data JPA.

## Requirements and build

- Java 17+
- Maven 3.8+
- MySQL running locally on port 3306

Create the configured database before starting an app:

```sql
CREATE
DATABASE my_schema;
```

Each app's `application.properties` uses the supplied local connection settings: `root` / `VMware1!`. Hibernate creates
or updates the `employees` table at startup (`spring.jpa.hibernate.ddl-auto=update`). Change those properties if your
local MySQL setup differs.

Build all modules (including generated gRPC Java classes):

```bash
mvn clean package
```

Run one service from the project root in its own terminal. Do not add a trailing `\` to these commands; each is a
separate invocation.

```bash
mvn -pl employee-rest -am spring-boot:run
mvn -pl employee-graphql -am spring-boot:run
mvn -pl employee-grpc -am spring-boot:run
```

The services use ports 8081 (REST), 8082 (GraphQL), and 9090 (gRPC). Run them in separate terminals if you want all
three active at once.

## Employee fields

`id` is assigned by the service. Create and update require `firstName`, `lastName`, `email`, `department`, and a
non-negative `salary`.

## REST

Base URL: `http://localhost:8081/api/employees`

| Method | Path                  | Operation             |
|--------|-----------------------|-----------------------|
| GET    | `/api/employees`      | List employees        |
| GET    | `/api/employees/{id}` | Get one employee      |
| POST   | `/api/employees`      | Create employee (201) |
| PUT    | `/api/employees/{id}` | Replace employee      |
| DELETE | `/api/employees/{id}` | Delete employee (204) |

Example:

Note: Internal Server Error 500: If the email already exist as the database has a `unique constraint` on email.
```bash
curl -X POST http://localhost:8081/api/employees \
  -H 'Content-Type: application/json' \
  -d '{"firstName":"Sam1","lastName":"Rivera1","email":"sam@example1.com","department":"Design","salary":85000}'
```

```bash
curl -X GET http://localhost:8081/api/employees \
  -H 'Content-Type: application/json' 
```

```bash
curl -X GET http://localhost:8081/api/employees/10 \
  -H 'Content-Type: application/json' 
```

Missing IDs return HTTP 404; invalid input returns HTTP 400.

## GraphQL

Endpoint: `http://localhost:8082/graphql`; GraphiQL is available at `http://localhost:8082/graphiql`.

Queries: `employees`, `employee(id: ID!)`. Mutations: `createEmployee(input: EmployeeInput!)`,
`updateEmployee(id: ID!, input: EmployeeInput!)`, and `deleteEmployee(id: ID!)`.

```graphql
mutation {
    createEmployee(input: {
        firstName: "Sam", lastName: "Rivera", email: "sam@example.com",
        department: "Design", salary: 85000
    }) {
        id firstName lastName email department salary
    }
}
```

## gRPC

The gRPC server listens on `localhost:9090`. The service definition
is [employee.proto](employee-grpc/src/main/proto/employee.proto); Maven generates Java stubs during the build. RPCs are
`ListEmployees`, `GetEmployee`, `CreateEmployee`, `UpdateEmployee`, and `DeleteEmployee` on `EmployeeService`. Missing
employees use `NOT_FOUND`; invalid input uses `INVALID_ARGUMENT`.
