# 📚 Record Service

# 👤 Student Information

- **Student Name:** Dinan ThemikA  
- **Student Number:** 241722003  
- **Slack Handle:** *(Not provided)*  
- **GCP Project ID:** graceful-system-415016
  
The **Record Service** is a Spring Boot microservice responsible for managing library borrowing and returning records. It provides RESTful APIs to create, update, delete, and query records associated with users and books.

The service uses **MongoDB** for data persistence, **Eureka Server** for service discovery, and **Spring Cloud Config** for centralized configuration.

## 🚀 Features

* Create, read, update, and delete borrowing records
* Track `BORROWED`, `RETURNED`, and `OVERDUE` states
* Search records by user ID
* Search records by book ID
* Update the state of a borrowing record
* MongoDB persistence
* Eureka service registration and discovery
* Spring Cloud Config integration
* Random port assignment for scalable deployment
* RESTful API architecture

## 🛠️ Tech Stack

* **Java 25**
* **Spring Boot 4.0.7**
* **Spring Data MongoDB**
* **Spring Cloud Netflix Eureka Client**
* **Spring Cloud Config Client**
* **Lombok**
* **Maven**

## 📂 Project Structure

```text
src/main/java/com/libraryrecordservice
├── controller
│   └── RecordController.java
├── model
│   └── Record.java
└── service
    └── RecordService.java
```

## 🗄️ Data Model

The `Record` model represents a library borrowing transaction.

```text
Record
├── id
├── userId
├── bookId
├── borrowedDate
├── returnedDate
└── state
```

### Record States

```text
BORROWED
RETURNED
OVERDUE
```

The MongoDB collection used by the service is:

```text
record
```

## ⚙️ API Endpoints

| Method   | Endpoint                                       | Description         |
| -------- | ---------------------------------------------- | ------------------- |
| `GET`    | `/api/records`                                 | Get all records     |
| `GET`    | `/api/records/{id}`                            | Get a record by ID  |
| `POST`   | `/api/records`                                 | Create a new record |
| `PUT`    | `/api/records/{id}`                            | Update a record     |
| `DELETE` | `/api/records/{id}`                            | Delete a record     |
| `PUT`    | `/api/records/{id}/changeState?state=RETURNED` | Change record state |
| `GET`    | `/api/records/user/{userId}`                   | Get records by user |
| `GET`    | `/api/records/book/{bookId}`                   | Get records by book |

### Example Create Request

```http
POST /api/records
Content-Type: application/json
```

```json
{
  "userId": "USER001",
  "bookId": "BOOK001",
  "borrowedDate": "2026-08-26T10:00:00.000+00:00",
  "returnedDate": null,
  "state": "BORROWED"
}
```

### Example State Change

```http
PUT /api/records/{id}/changeState?state=RETURNED
```

## 🔧 Configuration

The service uses the following configuration:

```yaml
spring:
  mongodb:
    uri: <MONGODB_CONNECTION_STRING>

server:
  port: 0

eureka:
  client:
    service-url:
      defaultZone: <EUREKA_SERVER_URLS>
    register-with-eureka: true
    fetch-registry: true

  instance:
    instanceId: ${spring.application.name}:${vcap.application.instance_id:${spring.application.instance_id:${random.value}}}
```

> **Note:** The MongoDB connection string should not be committed to GitHub because it contains database credentials. Use Spring Cloud Config, environment variables, or another secure secret-management solution.

## 🌐 MongoDB

The Record Service uses **MongoDB** for storing borrowing records.

The application connects to a MongoDB database through the configured MongoDB URI.

Example structure:

```text
MongoDB
└── Database
    └── Records Collection
        ├── Record 1
        ├── Record 2
        └── Record 3
```

## 📡 Eureka Service Discovery

The Record Service is registered with multiple Eureka Server instances for service discovery and availability.

Configured Eureka servers:

```text
http://vm-node-a.platform:8888/eureka/
http://vm-node-b.platform:8888/eureka/
http://vm-node-c.platform:8888/eureka/
```

The service uses:

```yaml
register-with-eureka: true
fetch-registry: true
```

This allows the Record Service to:

* Register itself with Eureka
* Discover other registered services
* Support multiple Eureka Server instances
* Improve service availability

## 🔄 Dynamic Port

The application is configured with:

```yaml
server:
  port: 0
```

Using port `0` tells Spring Boot to automatically select an available port when the application starts.

This is useful when running multiple instances of the Record Service.

The custom Eureka instance ID:

```yaml
instanceId: ${spring.application.name}:${vcap.application.instance_id:${spring.application.instance_id:${random.value}}}
```

helps Eureka distinguish between multiple running instances of the service.

## ⚙️ Spring Cloud Config

The Record Service supports **Spring Cloud Config** for centralized configuration management.

Configuration can include:

* MongoDB connection details
* Eureka server addresses
* Application port
* Service-specific properties
* Environment-specific settings

This allows configuration to be maintained separately from the application source code.

## 🏗️ Microservices Architecture

The Record Service is designed to work as part of a larger Library Management System.

```text
                         ┌─────────────────┐
                         │   API Gateway   │
                         └────────┬────────┘
                                  │
              ┌───────────────────┼───────────────────┐
              │                   │                   │
              ▼                   ▼                   ▼
       ┌────────────┐      ┌────────────┐      ┌──────────────┐
       │User Service│      │Book Service│      │Record Service│
       └────────────┘      └────────────┘      └──────┬───────┘
                                                       │
                                                       ▼
                                                 ┌───────────┐
                                                 │  MongoDB  │
                                                 └───────────┘

                       ┌──────────────────────────┐
                       │       Eureka Cluster     │
                       │                          │
                       │  vm-node-a               │
                       │  vm-node-b               │
                       │  vm-node-c               │
                       └──────────────────────────┘

                       ┌──────────────────────────┐
                       │     Config Server        │
                       └──────────────────────────┘
```

## 📌 Service Responsibilities

The Record Service is responsible for:

* Managing library borrowing records
* Recording book borrowing transactions
* Recording book returns
* Tracking borrowing status
* Searching records by user
* Searching records by book
* Persisting records in MongoDB
* Registering with Eureka
* Discovering services through Eureka
* Receiving centralized configuration from Config Server

## 🧪 Testing

The project includes Spring Boot testing dependencies for MongoDB and Web MVC testing.

Run the test suite with:

```bash
mvn test
```

## ▶️ Running the Application

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/record-service.git
cd record-service
```

### 2. Start Required Services

Before starting the Record Service, ensure that the following are available:

* MongoDB
* Eureka Server cluster
* Spring Cloud Config Server

### 3. Build the Project

```bash
mvn clean package
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Because the application uses:

```yaml
server:
  port: 0
```

Spring Boot will automatically select an available port.

The actual port will be shown in the application startup logs.

## 📦 Maven Dependencies

The main dependencies used by the project include:

```text
Spring Boot Data MongoDB
Spring Boot Web MVC
Spring Cloud Netflix Eureka Client
Spring Cloud Config Client
Lombok
Spring Boot MongoDB Test
Spring Boot Web MVC Test
```

## ☁️ Deployment

The service is designed to support deployment in a distributed cloud environment.

Multiple Record Service instances can run simultaneously because:

* The application uses a dynamic port
* Eureka provides service discovery
* Multiple Eureka servers are configured
* MongoDB provides centralized persistence
* Spring Cloud Config provides centralized configuration

Example:

```text
                ┌─────────────────────┐
                │    Load Balancer    │
                └──────────┬──────────┘
                           │
              ┌────────────┼────────────┐
              ▼            ▼            ▼
        ┌──────────┐ ┌──────────┐ ┌──────────┐
        │ Record   │ │ Record   │ │ Record   │
        │ Instance │ │ Instance │ │ Instance │
        │    1     │ │    2     │ │    3     │
        └────┬─────┘ └────┬─────┘ └────┬─────┘
             │            │            │
             └────────────┼────────────┘
                          ▼
                    ┌───────────┐
                    │  MongoDB  │
                    └───────────┘
```

## 🔐 Security Note

**Do not commit database credentials to GitHub.**

The MongoDB URI currently contains a username and password. Move those credentials to:

* Environment variables
* Spring Cloud Config with secure secrets
* Google Cloud Secret Manager
* Another secure configuration mechanism

For example:

```yaml
spring:
  mongodb:
    uri: ${MONGODB_URI}
```

Then provide the value through the deployment environment.

## 📄 License

This project is developed as part of a **Library Management System** microservices project.
