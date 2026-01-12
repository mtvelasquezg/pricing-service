# Pricing Service

Price query service for products by date and brand, implemented with Hexagonal Architecture (ports and adapters) in Kotlin + Spring Boot.

## Objective

Given `brandId`, `productId` and `applicationDate`, returns the applicable tariff (by priority and date range) with its validity dates and final price.

## Architecture

- **Domain**: pure business rules (models, services, ports).
- **Application**: use case orchestration.
- **Infrastructure**: adapters (JPA, REST) and Spring configuration.

```
domain/
  model/              entities and value objects
  ports/input/        use cases (interfaces)
  ports/output/       repositories (interfaces)
  service/            domain logic (selection)
application/
  usecase/            use case implementations
infrastructure/
  incoming/rest/      controllers, dto, mapper, advice
  outgoing/persistence/ entities, repositories, and JPA adapter
  config/             bean wiring
```

## Request Flow

```mermaid
flowchart LR
    Client[Client] -->|HTTP GET /prices| Controller[REST Adapter]
    Controller --> UseCase[GetApplicablePriceUseCase]
    UseCase --> Domain[PriceSelectionService]
    UseCase --> RepoPort[PriceRuleRepository (port)]
    RepoPort --> JpaAdapter[JPA Adapter]
    JpaAdapter --> H2[(H2 / Flyway)]
```

## Endpoint

`GET /prices`

Query params:
- `applicationDate` (ISO-8601, ej: `2020-06-14T10:00:00`)
- `productId`
- `brandId`

Example:
```
curl "http://localhost:8080/prices?applicationDate=2020-06-14T10:00:00&productId=35455&brandId=1"
```

Expected response (example):
```
{
  "productId": 35455,
  "brandId": 1,
  "priceListId": 1,
  "startDate": "2020-06-14T00:00:00",
  "endDate": "2020-12-31T23:59:59",
  "price": 35.50,
  "currency": "EUR"
}
```

## OpenAPI / Swagger

Swagger UI is available at:
```
http://localhost:8080/swagger-ui.html
```

## Observability

Actuator endpoints:
- `/actuator/health`
- `/actuator/info`
- `/actuator/metrics`
- `/actuator/prometheus`

Custom metrics:
- `pricing.requests` counter tagged by `result` (`success`, `not_found`, `validation_error`)
- `pricing.request.duration` timer for request latency

## Database

Uses H2 in-memory and Flyway for migrations:
- `V1__create_price_rules_table.sql`
- `V2__seed_price_rules_sample_data.sql`

## Design Decisions

- **Priority selection in domain**: the rule selection logic lives in `PriceSelectionService` to keep business rules in the domain and avoid coupling to persistence or REST.
- **Repository filters by date range**: the JPA query already narrows by `brandId`, `productId`, and date range for efficiency; the domain still applies the priority rule.
- **DTOs at REST boundary**: the REST layer maps domain objects to response DTOs to prevent leaking domain internals.

## Run

```
./gradlew bootRun
```

## Docker

```
docker compose up --build
```

Checklist:
- Service available at `http://localhost:8080`
- Swagger UI at `http://localhost:8080/swagger-ui.html`
- Health check at `http://localhost:8080/actuator/health`

## Test

```
./gradlew test
```

## CI

GitHub Actions runs `./gradlew test` and `./gradlew ktlintCheck` on push and PRs.

## Lint

```
./gradlew ktlintCheck
./gradlew ktlintFormat
```

## Coverage

```
./gradlew test jacocoTestReport
```

Report:
`build/reports/jacoco/test/html/index.html`
