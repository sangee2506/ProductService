# ProductService

ProductService is a Spring Boot REST API for managing product data. It uses the Fake Store API as its upstream product provider and can publish product-created events to Apache Kafka.

The application includes MySQL persistence configuration, Spring Data JPA, Kafka producer and consumer services, Docker support, and a GitHub Actions workflow for publishing container images.

## Features

- REST endpoints for listing, retrieving, creating, updating, and deleting products
- Adapter-based integration with `https://fakestoreapi.com`
- DTO separation between external API responses and application responses
- Kafka event publishing for newly created products
- Kafka event consumption with JSON deserialization
- MySQL integration through Spring Data JPA
- Docker and Docker Compose setup for the application, MySQL, Kafka, and ZooKeeper
- Container image publishing through GitHub Actions

## Technology Stack

- Java 17
- Spring Boot 3.3.3
- Spring Web
- Spring Data JPA
- Spring Kafka
- Spring Boot Actuator
- MySQL 8
- Apache Kafka
- ZooKeeper
- Maven Wrapper
- Docker and Docker Compose

## Project Structure

```text
src/main/java/com/productservice/productservice/
├── Adapter/                 # Fake Store API adapter
├── Controller/              # REST controllers and exception advice
├── Exception/               # Application exceptions
├── InheritanceRelation/     # JPA inheritance mapping examples
├── Model/                   # Product, category, price, order, and base entities
├── Repository/              # Spring Data repositories
├── Services/                # Product and Kafka services
└── dtos/                    # API request and response DTOs
```

## API

The base path is `/products`.

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/products` | Get all products |
| `GET` | `/products/{id}` | Get a product by ID |
| `POST` | `/products` | Create a product |
| `PUT` | `/products/{id}` | Update a product |
| `DELETE` | `/products/{id}` | Delete a product |

### Example: Create a Product

```bash
curl -X POST http://localhost:8080/products ^
  -H "Content-Type: application/json" ^
  -d "{\"title\":\"Keyboard\",\"price\":50,\"category\":\"electronics\",\"description\":\"Wireless keyboard\",\"image\":\"https://example.com/keyboard.png\"}"
```

The Windows example uses `curl.exe` and caret (`^`) line continuation syntax. On macOS or Linux, use `\` instead of `^`.

### Product JSON

```json
{
  "id": 1,
  "title": "Keyboard",
  "price": 50,
  "category": "electronics",
  "description": "Wireless keyboard",
  "image": "https://example.com/keyboard.png"
}
```

## Running with Docker Compose

Docker Compose starts MySQL, Kafka, ZooKeeper, and the ProductService application.

```bash
docker compose up --build
```

The services are available at:

- ProductService: `http://localhost:8080`
- MySQL: `localhost:3306`
- Kafka: `localhost:9092`
- ZooKeeper: `localhost:22181`
- Actuator health: `http://localhost:8080/actuator/health`

Stop the stack with:

```bash
docker compose down
```

To remove the MySQL volume as well:

```bash
docker compose down -v
```

## Running Locally

### Prerequisites

- Java 17
- Maven 3.9+ or the included Maven Wrapper
- MySQL 8
- Kafka running on `localhost:9092`

Create the local MySQL database and user expected by `application.properties`:

```sql
CREATE DATABASE ScalerProject;
CREATE USER 'scalerUser'@'localhost' IDENTIFIED BY 'secret';
GRANT ALL PRIVILEGES ON ScalerProject.* TO 'scalerUser'@'localhost';
FLUSH PRIVILEGES;
```

Set the local database password before starting the application. The password is not currently stored in `application.properties`; it can be supplied as an environment variable:

```bash
set SPRING_DATASOURCE_PASSWORD=secret
```

PowerShell:

```powershell
$env:SPRING_DATASOURCE_PASSWORD="secret"
```

macOS/Linux:

```bash
export SPRING_DATASOURCE_PASSWORD=secret
```

Start the application:

```bash
./mvnw spring-boot:run
```

On Windows:

```bat
mvnw.cmd spring-boot:run
```

## Configuration

Default settings are in `src/main/resources/application.properties`.

| Property | Default | Purpose |
|---|---|---|
| `spring.datasource.url` | `jdbc:mysql://localhost:3306/ScalerProject` | MySQL connection URL |
| `spring.datasource.username` | `scalerUser` | MySQL username |
| `spring.datasource.password` | Environment-specific | MySQL password |
| `spring.jpa.hibernate.ddl-auto` | `update` | Update the database schema at startup |
| `spring.kafka.bootstrap-servers` | `localhost:9092` | Kafka broker address |
| `spring.kafka.consumer.group-id` | `product-service-group` | Consumer group ID |

Docker Compose overrides the Kafka broker and MySQL host so the application connects to container services.

## Kafka Events

When a product is created, `FakeStoreProductService` sends a `GenericProductDto` to the Kafka topic:

```text
product-events
```

`ProductEventConsumer` listens to the same topic and logs each received product event.

## Testing

Run the test suite:

```bash
./mvnw test
```

On Windows:

```bat
mvnw.cmd test
```

Build the executable JAR:

```bash
./mvnw clean package
```
