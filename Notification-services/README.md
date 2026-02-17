# Notification Service

Notification handling microservice with comprehensive monitoring, distributed tracing, and event-driven capabilities.

## 📋 Overview

The Notification Service manages all notification operations in the microservices ecosystem. It handles email, SMS, push notifications, and other communication channels with full observability and cloud-native features.

## 🎯 Features

- ✅ Multi-Channel Notification Support
- ✅ Health Monitoring with Actuator
- ✅ Distributed Tracing (Zipkin)
- ✅ Real-time Metrics
- ✅ Admin Dashboard Integration
- ✅ Event-Driven Architecture
- ✅ Resilience & Fault Tolerance
- ✅ Async Processing

## ⚙️ Configuration

### Application Properties
```properties
spring.application.name=Notification_service
spring.boot.admin.client.url=http://localhost:8081
management.endpoints.web.exposure.include=*
server.port=8082
```

### Key Settings
- **Service Name:** Notification_service
- **Port:** 8082
- **Admin Server:** http://localhost:8081
- **Actuator:** All endpoints exposed
- **Tracing:** Zipkin enabled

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
java -jar target/Notification_service-0.0.1-SNAPSHOT.jar
```

## 🌐 Access Points

- **Service:** http://localhost:8082
- **Health Check:** http://localhost:8082/actuator/health
- **Metrics:** http://localhost:8082/actuator/metrics
- **Admin Dashboard:** http://localhost:8081

## 📊 Technical Stack

- **Spring Boot:** 4.0.2
- **Spring Cloud:** 2025.1.0
- **Spring Boot Admin Client:** 4.0.0
- **Java:** 21
- **Distributed Tracing:** Micrometer + Brave + Zipkin
- **Monitoring:** Spring Actuator
- **Web Framework:** Spring WebMVC

## 🔗 Key Dependencies

```xml
<!-- Web MVC -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webmvc</artifactId>
</dependency>

<!-- Actuator for health and metrics -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>

<!-- Distributed Tracing -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-micrometer-tracing-brave</artifactId>
</dependency>

<!-- Zipkin Reporter -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-zipkin</artifactId>
</dependency>

<!-- Admin Client -->
<dependency>
    <groupId>de.codecentric</groupId>
    <artifactId>spring-boot-admin-starter-client</artifactId>
</dependency>

<!-- Service Discovery -->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
</dependency>
```

## 📡 API Endpoints

### Actuator Endpoints
| Endpoint | Description |
|----------|-------------|
| `/actuator/health` | Health check status |
| `/actuator/info` | Application information |
| `/actuator/metrics` | Application metrics |
| `/actuator/env` | Environment properties |
| `/actuator/loggers` | Logger configuration |
| `/actuator/httptrace` | HTTP request traces |

### Business Endpoints
(Add your notification-specific endpoints here)

Example:
```
POST /api/notifications/send
GET  /api/notifications/{id}
GET  /api/notifications/history
```

## 🔍 Monitoring & Observability

### Health Monitoring
The service registers with Spring Boot Admin Server on startup:
```
Admin Dashboard: http://localhost:8081
```

Monitor:
- Service health status
- JVM metrics
- HTTP traces
- Log levels

### Distributed Tracing
All requests are traced through Zipkin:
- Track notification flow across services
- Identify performance bottlenecks
- Debug cross-service issues
- Monitor latency

### Custom Metrics
Add custom business metrics for:
- Notification success/failure rates
- Channel-wise distribution
- Processing times
- Queue depths

## 🌐 Service Discovery

Register with Eureka Server for service discovery:
```
Eureka Dashboard: http://localhost:8761
```

## 🔧 Advanced Configuration

### Actuator Customization
```properties
management.endpoints.web.base-path=/actuator
management.endpoint.health.show-details=always
management.endpoint.health.show-components=always
```

### Health Indicators
```properties
management.health.mail.enabled=true
management.health.db.enabled=true
```

### Tracing Configuration
```properties
management.tracing.sampling.probability=1.0
management.zipkin.tracing.endpoint=http://localhost:9411/api/v2/spans
spring.application.name=Notification_service
```

### Async Configuration
```properties
spring.task.execution.pool.core-size=5
spring.task.execution.pool.max-size=10
spring.task.execution.pool.queue-capacity=100
```

## 📨 Notification Channels

The service can be extended to support:
- 📧 Email notifications
- 📱 SMS notifications
- 🔔 Push notifications
- 💬 In-app notifications
- 🌐 Webhook callbacks

## 🔒 Security Considerations

Production recommendations:
- Secure actuator endpoints
- Implement API authentication
- Use HTTPS/TLS
- Encrypt sensitive notification data
- Rate limiting for external calls

```properties
management.endpoints.web.exposure.include=health,info,metrics,prometheus
```

## 🐛 Troubleshooting

### Service Not in Admin Dashboard
- Verify Admin Server is running (http://localhost:8081)
- Check `spring.boot.admin.client.url` property
- Review application logs for registration errors

### Port Already in Use
```bash
# Find process using port 8082
netstat -ano | findstr :8082
# Kill the process or change port in application.properties
```

### Traces Missing in Zipkin
- Ensure Zipkin server is running
- Verify tracing configuration
- Check sampling probability setting

### Health Check Failing
- Review dependencies (mail server, database)
- Check external service connectivity
- Examine detailed health endpoint

## 📦 Build & Deployment

### Clean Build
```bash
mvn clean install
```

### Skip Tests
```bash
mvn clean package -DskipTests
```

### Run with Profile
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Docker Container (Future)
```dockerfile
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY target/Notification_service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
```

## 🧪 Testing

### Run Tests
```bash
mvn test
```

### Generate Test Report
```bash
mvn test jacoco:report
```

### Integration Tests
```bash
mvn verify
```

## 📈 Performance Monitoring

Key metrics to monitor:
- Request throughput (requests/second)
- Response time (p50, p95, p99)
- Error rate
- JVM memory usage
- Thread pool utilization
- Notification delivery success rate

## 📚 Additional Resources

- [Spring Boot Actuator](https://docs.spring.io/spring-boot/docs/current/reference/html/actuator.html)
- [Micrometer Tracing](https://micrometer.io/docs/tracing)
- [Spring Boot Admin](https://codecentric.github.io/spring-boot-admin/)
- [Zipkin](https://zipkin.io/)

## 🤝 Contributing

Please read the main project's contributing guidelines.

---

**Part of the Spring Boot 4.0 Microservices Architecture**
