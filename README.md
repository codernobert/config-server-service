# ConfigServer

A Spring Cloud Config Server application for centralized configuration management in a microservices architecture.

## Overview

ConfigServer is a Spring Boot application that provides a centralized configuration management solution using Spring Cloud Config Server. It serves configuration properties to client applications from a Git repository, enabling dynamic and versioned configuration management across distributed systems.

## Features

- **Centralized Configuration**: Manage configuration for multiple microservices from a single location
- **Git-backed Storage**: All configurations are stored in a Git repository for version control and audit trails
- **Dynamic Refresh**: Configuration changes can be pulled and refreshed at runtime
- **Spring Cloud Integration**: Seamlessly integrates with Spring Cloud ecosystem

## Technology Stack

- **Java**: 17
- **Spring Boot**: 4.0.2
- **Spring Cloud**: 2025.1.0
- **Spring Cloud Config Server**: Latest version
- **Build Tool**: Maven
- **Container**: Docker

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Git
- Docker (optional, for containerized deployment)

## Getting Started

### Build the Application

```bash
./mvnw clean package
```

### Run the Application

```bash
./mvnw spring-boot:run
```

The server will start on port **8888** by default.

### Run with Docker

Build the Docker image:
```bash
docker build -t configserver:latest .
```

Run the container:
```bash
docker run -p 8888:8888 configserver:latest
```

## Configuration

The application is configured via `application.properties`:

- **Application Name**: `ConfigServer`
- **Server Port**: `8888`
- **Git Repository**: Configuration is pulled from a Git repository
- **Clone on Start**: Automatically clones the Git repository on application startup
- **Refresh Rate**: Configuration is refreshed every 1 second

### Git Repository Configuration

The server connects to a Git repository to fetch configuration files:

```properties
spring.cloud.config.server.git.uri=https://github.com/codernobert/config-repo.git
spring.cloud.config.server.git.clone-on-start=true
spring.cloud.config.server.git.refreshRate=1
spring.cloud.config.server.git.username=<username>
spring.cloud.config.server.git.password=<password>
```

## API Endpoints

The Config Server exposes the following endpoints:

- `GET /{application}/{profile}` - Get configuration for an application
- `GET /{application}/{profile}/{label}` - Get configuration for an application with a specific Git branch/label
- `GET /{application}.properties` - Get configuration in properties format
- `GET /{application}.yml` - Get configuration in YAML format

### Example Requests

```bash
# Get configuration for 'myapp' in 'dev' profile
curl http://localhost:8888/myapp/dev

# Get configuration for 'myapp' in 'dev' profile from 'main' branch
curl http://localhost:8888/myapp/dev/main

# Get configuration in properties format
curl http://localhost:8888/myapp.properties
```

## Client Integration

To integrate a Spring Boot client application with this Config Server, add the following dependency:

```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-config</artifactId>
</dependency>
```

And configure the client's `application.yml` or `bootstrap.properties`:

```yaml
spring:
  cloud:
    config:
      uri: http://localhost:8888
```

## Project Structure

```
ConfigServer/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/config/configserver/
│       │       └── ConfigServerApplication.java
│       └── resources/
│           └── application.properties
├── pom.xml
├── Dockerfile
├── mvnw
├── mvnw.cmd
└── README.md
```

## Main Application Class

`ConfigServerApplication.java` - Bootstraps the Spring Boot Config Server application with the `@EnableConfigServer` annotation.

## Build and Deployment

### Local Build
```bash
./mvnw clean package
```

The JAR file will be generated at `target/ConfigServer-0.0.1-SNAPSHOT.jar`

### Docker Build
```bash
docker build -t configserver:latest .
```

## Troubleshooting

- **Port already in use**: Change the `server.port` in `application.properties`
- **Git connection issues**: Verify Git credentials and repository access in `application.properties`
- **Configuration not updating**: Check the `spring.cloud.config.server.git.refreshRate` setting

## License

MIT License

## Contact

For questions or support, please open an issue in the repository
or reach me at: norbertokoth01@gmail.com

