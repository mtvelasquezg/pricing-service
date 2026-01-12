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

## Database

Uses H2 in-memory and Flyway for migrations:
- `V1__create_price_rules_table.sql`
- `V2__seed_price_rules_sample_data.sql`

## Run

```
./gradlew bootRun
```

## Test

```
./gradlew test
```
