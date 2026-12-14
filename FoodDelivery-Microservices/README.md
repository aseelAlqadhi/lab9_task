# Food Delivery - Microservices

This project splits the original FoodApp into two independent Spring Boot applications.

## Services

- **Restaurant Service** (`restaurant-service`): owns menu items and prices; runs on port 8081.
- **Orders Service** (`orders-service`): owns orders; runs on port 8082 and requests prices from Restaurant Service over HTTP.

Both services use in-memory data, matching the starter application's simplicity. Data is reset when a service restarts.

## Requirements

- Java 17+
- Maven

## Run

Open two terminals from this folder.

Terminal 1:
```bash
cd restaurant-service
mvn spring-boot:run
```

Terminal 2:
```bash
cd orders-service
mvn spring-boot:run
```

Start Restaurant Service before testing Orders Service.

## Test

Get a menu price:
```bash
curl "http://localhost:8081/menu/price?item=pizza"
```

Place a valid order:
```bash
curl -X POST "http://localhost:8082/orders?customer=Ali&item=pizza"
```

Try an item that is not on the menu:
```bash
curl -X POST "http://localhost:8082/orders?customer=Ali&item=sushi"
```

Expected responses:
- `120.0`
- `Order for pizza costs 120.0 EGP`
- `Error: not on the menu`

## Design

Orders Service does not read Restaurant Service's menu map directly. It calls the Restaurant Service API. The services can be built and deployed separately. For production use, configure the Restaurant Service URL externally and give each service its own database.
