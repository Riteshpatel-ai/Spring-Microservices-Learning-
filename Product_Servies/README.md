# Product Service

Product management microservice with health monitoring, distributed tracing, and cloud-native features.

## 📋 Overview

The Product Service handles all product-related operations in the microservices ecosystem. It is fully integrated with Spring Boot Admin for monitoring and Zipkin for distributed tracing.

## 🎯 Features

- ✅ Product Management APIs
- ✅ Health Monitoring with Actuator
- ✅ Distributed Tracing (Zipkin)
- ✅ Metrics & Performance Monitoring
- ✅ Admin Dashboard Integration
- ✅ Cloud-Native Ready
- ✅ Circuit Breaker Support
- ✅ Load Balancing

## ⚙️ Configuration

### Application Properties
```properties
spring.application.name=product-service
spring.boot.admin.client.url=http://localhost:8081
management.endpoints.web.exposure.include=*
```

### Key Settings
- **Service Name:** product-service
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
java -jar target/product_service-0.0.1-SNAPSHOT.jar
```

## 📊 Technical Stack

- **Spring Boot:** 4.0.2
- **Spring Cloud:** 2025.1.0
- **Spring Boot Admin Client:** 4.0.0
- **Java:** 21
- **Distributed Tracing:** Micrometer + Brave + Zipkin
- **Monitoring:** Spring Actuator

## 🔗 Key Dependencies

```xml
<!-- Actuator for metrics and health -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>

<!-- Distributed Tracing -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-micrometer-tracing-brave</artifactId>
</dependency>

<!-- Zipkin -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-zipkin</artifactId>
</dependency>

<!-- Admin Client -->
<dependency>
    <groupId>de.codecentric</groupId>
    <artifactId>spring-boot-admin-starter-client</artifactId>
</dependency>

<!-- Cloud Discovery -->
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

### Business Endpoints
(Add your product-specific endpoints here)

## 🔍 Monitoring & Observability

### Health Monitoring
The service automatically registers with Admin Server at startup. Monitor at:
```
http://localhost:8081
```

### Distributed Tracing
Traces are sent to Zipkin server. View distributed traces to debug cross-service calls and identify performance bottlenecks.

### Metrics
Key metrics exposed:
- JVM memory usage
- CPU utilization
- HTTP request statistics
- Custom business metrics

## 🌐 Service Discovery

The service can register with Eureka Server for dynamic service discovery:
```
http://localhost:8761
```

## 🔧 Advanced Configuration

### Custom Actuator Endpoints
```properties
management.endpoints.web.base-path=/actuator
management.endpoint.health.show-details=always
```

### Health Check
```properties
management.health.circuitbreakers.enabled=true
management.health.ratelimiters.enabled=true
```

### Tracing Configuration
```properties
management.tracing.sampling.probability=1.0
management.zipkin.tracing.endpoint=http://localhost:9411/api/v2/spans
```

## 🔒 Security Considerations

For production environments, consider:
- Securing actuator endpoints with Spring Security
- Using HTTPS for all communications
- Implementing API authentication/authorization
- Restricting actuator endpoint exposure

```properties
management.endpoints.web.exposure.include=health,info,metrics
```

## 🐛 Troubleshooting

### Service Not Appearing in Admin Dashboard
- Verify Admin Server is running at http://localhost:8081
- Check `spring.boot.admin.client.url` configuration
- Ensure network connectivity

### Traces Not Appearing in Zipkin
- Confirm Zipkin server is running
- Check tracing configuration
- Verify sampling probability > 0

### Health Check Failing
- Review application logs
- Check dependencies (database, external services)
- Verify actuator is properly configured

## 📦 Build & Deployment

### Maven Build
```bash
mvn clean package -DskipTests
```

### Docker (Future Enhancement)
```dockerfile
FROM openjdk:21-slim
COPY target/product_service-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

## 🧪 Testing

Run unit tests:
```bash
mvn test
```

Run integration tests:
```bash
mvn verify
```

## 📚 Additional Resources

- [Spring Boot Actuator Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/actuator.html)
- [Micrometer Tracing](https://micrometer.io/docs/tracing)
- [Spring Cloud Netflix](https://spring.io/projects/spring-cloud-netflix)

## 🤝 Contributing

Please read the main project's contributing guidelines.

---

**Part of the Spring Boot 4.0 Microservices Architecture**
