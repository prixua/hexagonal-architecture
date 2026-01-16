# Hexagonal Architecture - Order Service

A Spring Boot 3 application demonstrating **Hexagonal Architecture** (Ports and Adapters pattern) with Java 21.

## Features

-  **Java 21** 
-  **Spring Boot 3.2.1**
-  **Hexagonal Architecture** 
-  **Lombok**
-  **Two Database Adapters**:
  - **MongoDB** (Active) - NoSQL database
  - **MariaDB** (Inactive) - Relational database
-  **RESTful API**
-  **Docker Compose** 

## Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd hexagonal-arch
```

### 2. Start Database Services

Start MongoDB (active by default):
```bash
docker-compose up -d mongodb
```

To also start MariaDB (optional):
```bash
docker-compose --profile mariadb up -d
```

### 3. Build the Application

Using Gradle Wrapper (recommended):
```bash
./gradlew build
```

Or 
```bash
gradlew.bat build
```

### 4. Run the Application

Using Gradle Wrapper:
```bash
./gradlew bootRun
```

Or 
```bash
gradle bootRun
```

The application will start on `http://localhost:8080`

## API Endpoints

### Create Order
#### Example cURL Request

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "orderNum": "ORD-12345",
    "value": 99.99
  }'
```

## Database Configuration

### Switching Between Databases

To switch between MongoDB and MariaDB, change **only one line** in the [application.yml](src/main/resources/application.yml):

#### Usar MongoDB (padrão)
```yaml
app:
  database:
    type: mongodb
```

#### Usar MariaDB
```yaml
app:
  database:
    type: mariadb
```

**Reinicie a aplicação:**
```bash
gradle bootRun
```

The application automatically enables/disables the required configurations

### Commands

Start all services:
```bash
docker-compose up -d
```

Start only MongoDB:
```bash
docker-compose up -d mongodb
```

Start with MariaDB profile:
```bash
docker-compose --profile mariadb up -d
```

Stop all services:
```bash
docker-compose down
```

Stop and remove volumes:
```bash
docker-compose down -v
```
