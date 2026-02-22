# API Gateway Service

A Spring Cloud Gateway implementation that serves as the entry point for all microservices in the ecosystem, providing intelligent routing, load balancing, and service discovery integration.

## 📋 Overview

The API Gateway is built using Spring Cloud Gateway (WebFlux) and acts as a reverse proxy, routing incoming requests to appropriate microservices based on predefined routes. It integrates seamlessly with Eureka Service Registry for dynamic service discovery and load balancing.

## 🛠️ Technology Stack

- **Framework:** Spring Boot 3.5.11
- **Cloud:** Spring Cloud 2025.0.1
- **Gateway:** Spring Cloud Gateway (WebFlux)
- **Service Discovery:** Netflix Eureka Client
- **Java Version:** 21
- **Reactive Stack:** Project Reactor

## 🚀 Features

- ✅ **Reactive Gateway:** Built on Spring WebFlux for non-blocking, asynchronous request handling
- ✅ **Dynamic Routing:** Automatic route discovery via Eureka service registry
- ✅ **Load Balancing:** Client-side load balancing with Ribbon/Spring Cloud LoadBalancer
- ✅ **Service Discovery:** Seamless integration with Eureka for service resolution
- ✅ **Path-based Routing:** Intelligent routing based on URL patterns
- ✅ **Centralized Entry Point:** Single point of entry for all microservices

## 🔧 Configuration

### Application Properties

```properties
# Service Name
spring.application.name=Api-Gateway

# Eureka Client Configuration
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
eureka.instance.prefer-ip-address=true

# Spring Cloud Gateway Configuration
spring.cloud.gateway.server.webflux.discovery.locator.enabled=true
spring.cloud.gateway.server.webflux.discovery.locator.lower-case-service-id=true

# Server Port
server.port=3333
```

### Route Configuration

The gateway defines custom routes for microservices:

#### 1. **Notification Service Route**
- **Path Pattern:** `/notification/**`
- **Target Service:** `notification-service`
- **Load Balanced:** Yes (`lb://` prefix)

#### 2. **Product Service Route**
- **Path Pattern:** `/place/**`
- **Target Service:** `product-service`
- **Load Balanced:** Yes (`lb://` prefix)

## 📡 Routing Architecture

```
Client Request
     ⬇️
API Gateway (Port 3333)
     ⬇️
Eureka Service Registry
     ⬇️
┌────────────────┬─────────────────┐
⬇️               ⬇️                 ⬇️
Notification    Product         (Future Services)
Service         Service
```

## 🚦 How It Works

1. **Client Request:** All client requests hit the API Gateway at `http://localhost:3333`
2. **Path Matching:** Gateway matches the request path to configured routes
3. **Service Discovery:** Resolves service name to actual instance via Eureka
4. **Load Balancing:** Distributes requests across available service instances
5. **Request Forwarding:** Forwards the request to the selected service instance
6. **Response Handling:** Returns the response back to the client

## 🌐 API Endpoints

### Direct Service Access via Gateway

| Endpoint | Routes To | Example |
|----------|-----------|---------|
| `http://localhost:3333/notification/**` | Notification Service | `http://localhost:3333/notification/send` |
| `http://localhost:3333/place/**` | Product Service | `http://localhost:3333/place/products` |

### Dynamic Discovery Routes

The gateway also supports automatic routing using service names:
- `http://localhost:3333/NOTIFICATION-SERVICE/**`
- `http://localhost:3333/PRODUCT-SERVICE/**`

*Note: Service names are case-insensitive due to `lower-case-service-id` configuration*

## 🏃 Running the Service

### Prerequisites
- Java 21 installed
- Maven 3.8+ installed
- Service Registry (Eureka) running on port 8761

### Steps

1. **Navigate to the project directory**
   ```bash
   cd Api-Gateway
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   Or run the JAR directly:
   ```bash
   java -jar target/Api-Gateway-0.0.1-SNAPSHOT.jar
   ```

4. **Verify the service is running**
   - Check Eureka Dashboard: http://localhost:8761
   - API Gateway should appear as `API-GATEWAY` in registered instances

## 📊 Dependencies

```xml
<!-- Spring Cloud Gateway -->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-gateway-server-webflux</artifactId>
</dependency>

<!-- Eureka Client -->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
</dependency>
```

## 🧪 Testing

### Testing Routes

1. **Test Notification Service Route**
   ```bash
   curl http://localhost:3333/notification/health
   ```

2. **Test Product Service Route**
   ```bash
   curl http://localhost:3333/place/products
   ```

3. **Test Dynamic Service Discovery**
   ```bash
   curl http://localhost:3333/notification-service/health
   ```

## 🔍 Key Components

### 1. ApiGatewayApplication.java
Main Spring Boot application class with `@EnableDiscoveryClient` annotation for Eureka integration.

### 2. GatewayConfig.java
Configuration class defining custom routes using `RouteLocatorBuilder`:
- Routes incoming requests to appropriate microservices
- Implements path-based routing
- Integrates with Eureka for service resolution

## 🎯 Use Cases

- **Single Entry Point:** Centralized access to all microservices
- **Security:** Implement authentication/authorization at gateway level (future enhancement)
- **Rate Limiting:** Control API usage (future enhancement)
- **Request/Response Transformation:** Modify requests/responses (future enhancement)
- **Circuit Breaking:** Handle service failures gracefully (future enhancement)

## 🔗 Service Dependencies

```
Service Registry (Eureka) ← API Gateway
                                 ↓
                    ┌────────────┴────────────┐
                    ⬇️                        ⬇️
            Notification Service      Product Service
```

## 🐛 Troubleshooting

### Common Issues

1. **Gateway not starting**
   - Ensure Eureka Server is running on port 8761
   - Check if port 3333 is available

2. **Routes not working**
   - Verify target services are registered with Eureka
   - Check service names match exactly in Eureka dashboard

3. **Connection refused errors**
   - Ensure target microservices are running
   - Verify Eureka configuration points to the correct URL

## 📈 Future Enhancements

- [ ] Add authentication & authorization filters
- [ ] Implement rate limiting
- [ ] Add circuit breaker pattern (Resilience4j)
- [ ] Request/Response logging
- [ ] API versioning support
- [ ] CORS configuration
- [ ] Request timeout configuration
- [ ] Custom error handling

## 📚 Additional Resources

- [Spring Cloud Gateway Documentation](https://spring.io/projects/spring-cloud-gateway)
- [Netflix Eureka Documentation](https://cloud.spring.io/spring-cloud-netflix/reference/html/)
- [Spring WebFlux Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/web-reactive.html)

## 👨‍💻 Development

### Adding New Routes

To add a new route, update `GatewayConfig.java`:

```java
.route("new-service-route", r -> r
    .path("/new-path/**")
    .uri("lb://new-service"))
```

### Key Configuration Points

- **Port:** Configured in `application.properties` (default: 3333)
- **Eureka URL:** Points to Service Registry
- **Auto-discovery:** Enabled for dynamic routing

---

**Built with Spring Cloud Gateway for scalable microservices architecture** 🚀
