# Admin Server - Spring Boot Admin

Centralized monitoring and management dashboard for all microservices in the ecosystem.

## 📋 Overview

The Admin Server provides a comprehensive web-based interface for monitoring and managing Spring Boot applications. It aggregates health metrics, application info, and actuator endpoints from all registered services.

## 🎯 Features

- ✅ Real-time Application Monitoring
- ✅ Health Status Dashboard
- ✅ JVM Metrics & Thread Dumps
- ✅ HTTP Traces
- ✅ Log Level Management
- ✅ Environment Properties Viewer
- ✅ Heap Dump Download
- ✅ Notifications & Alerts

## ⚙️ Configuration

### Application Properties
```properties
spring.application.name=Admin-Server
server.port=8081
```

### Key Settings
- **Port:** 8081
- **Admin Dashboard:** http://localhost:8081
- **Auto-configuration:** Enabled

## 🚀 Running the Service

### Using Maven
```bash
mvn clean install
mvn spring-boot:run
```

### Using Maven Wrapper
```bash
./mvnw spring-boot:run
```

### Building JAR
```bash
mvn clean package
java -jar target/Admin-Server-0.0.1-SNAPSHOT.jar
```

## 🌐 Accessing the Dashboard

Open your browser and navigate to:
```
http://localhost:8081
```

The dashboard provides:
- Application overview with status
- Detailed metrics for each service
- Log file viewer
- Environment configuration
- JVM memory/thread information

## 📊 Technical Stack

- **Spring Boot:** 4.0.2
- **Spring Boot Admin:** 4.0.0
- **Java:** 21
- **Web Framework:** Spring WebMVC

## 🔗 Dependencies

```xml
<dependency>
    <groupId>de.codecentric</groupId>
    <artifactId>spring-boot-admin-starter-server</artifactId>
</dependency>
```

## 📡 Client Registration

Microservices register with Admin Server by adding these properties:

```properties
spring.boot.admin.client.url=http://localhost:8081
management.endpoints.web.exposure.include=*
```

### Required Client Dependencies
```xml
<dependency>
    <groupId>de.codecentric</groupId>
    <artifactId>spring-boot-admin-starter-client</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
```

## 🎨 Dashboard Features

### 1. Applications Overview
- List of all registered applications
- Health status indicators
- Instance count per application

### 2. Application Details
- **Health:** Component health checks
- **Metrics:** JVM, CPU, memory usage
- **Environment:** Configuration properties
- **Loggers:** Runtime log level management
- **Threads:** Thread dump analysis
- **HTTP Traces:** Recent HTTP requests

### 3. Monitoring Capabilities
- Custom metrics visualization
- Performance trends
- Resource utilization graphs

## 🔔 Notifications (Optional Enhancement)

Configure notifications for application state changes:

```properties
spring.boot.admin.notify.mail.enabled=true
spring.boot.admin.notify.mail.to=admin@example.com
```

## 🔒 Security (Production Recommended)

Add Spring Security for production:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
```

```properties
spring.security.user.name=admin
spring.security.user.password=secret
```

## 📊 Monitored Services

Currently monitoring:
- Product Service
- Notification Service

## 🐛 Troubleshooting

### Services Not Showing Up
- Verify `spring.boot.admin.client.url` in client applications
- Ensure actuator endpoints are exposed
- Check network connectivity to port 8081

### Missing Metrics
- Confirm actuator dependency in client services
- Verify `management.endpoints.web.exposure.include=*`

## 📚 Additional Resources

- [Spring Boot Admin Reference](https://codecentric.github.io/spring-boot-admin/)
- [Spring Boot Actuator](https://docs.spring.io/spring-boot/docs/current/reference/html/actuator.html)

## 🤝 Contributing

Please read the main project's contributing guidelines.

---

**Part of the Spring Boot 4.0 Microservices Architecture**
