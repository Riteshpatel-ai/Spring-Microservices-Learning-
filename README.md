# Microservices Architecture with Spring Boot 4.0

A comprehensive microservices ecosystem built with Spring Boot 4.0.2, Spring Cloud 2025.1.0, and modern distributed system patterns.

## 🏗️ Architecture Overview

This project demonstrates a production-ready microservices architecture with service discovery, centralized monitoring, distributed tracing, and notification capabilities.

## 📦 Services

| Service | Description | Port | Technology Stack |
|---------|-------------|------|------------------|
| [Service Registry](./Service_Registry) | Eureka Server for service discovery | 8761 | Spring Cloud Netflix Eureka |
| [Admin Server](./Admin-Server) | Centralized monitoring & management | 8081 | Spring Boot Admin |
| [Product Service](./Product_Servies) | Product management microservice | Dynamic | Spring Boot, Actuator, Zipkin |
| [Notification Service](./Notification-services) | Notification handling service | 8082 | Spring Boot, Actuator, Zipkin |

## 🚀 Quick Start

### Prerequisites
- Java 21
- Maven 3.8+
- Git

### Running the Services

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd MicroServices
   ```

2. **Start Service Registry (Required First)**
   ```bash
   cd Service_Registry
   mvn spring-boot:run
   ```
   Access at: http://localhost:8761

3. **Start Admin Server**
   ```bash
   cd Admin-Server
   mvn spring-boot:run
   ```
   Access at: http://localhost:8081

4. **Start Product Service**
   ```bash
   cd Product_Servies
   mvn spring-boot:run
   ```

5. **Start Notification Service**
   ```bash
   cd Notification-services
   mvn spring-boot:run
   ```

### Optional: Zipkin Server for Distributed Tracing

To enable distributed tracing visualization, download and run Zipkin server:

1. **Download Zipkin Server**
   - Download from: [Zipkin Server 3.5.1](https://repo1.maven.org/maven2/io/zipkin/zipkin-server/3.5.1/)
   - Or use direct link: https://repo1.maven.org/maven2/io/zipkin/zipkin-server/3.5.1/zipkin-server-3.5.1-exec.jar

2. **Run Zipkin Server**
   ```bash
   java -jar zipkin-server-3.5.1-exec.jar
   ```
   Access Zipkin UI at: http://localhost:9411

**Note:** Zipkin server JAR is not included in this repository due to file size (125 MB). Download it separately if you need distributed tracing.

## 🔧 Technology Stack

- **Framework:** Spring Boot 4.0.2
- **Cloud:** Spring Cloud 2025.1.0
- **Java Version:** 21
- **Service Discovery:** Netflix Eureka
- **Monitoring:** Spring Boot Admin 4.0.0
- **Distributed Tracing:** Zipkin with Brave
- **Observability:** Micrometer, Spring Actuator

## 📊 Key Features

- ✅ Service Discovery & Registration
- ✅ Centralized Health Monitoring
- ✅ Distributed Tracing
- ✅ Actuator Endpoints for Metrics
- ✅ Auto-scaling Ready
- ✅ Cloud-Native Architecture

## 🔗 Service Dependencies

```
Service Registry (Eureka)
    ↓
Admin Server ← Product Service
             ← Notification Service
```

## 📝 Development

### Building All Services
```bash
mvn clean install
```

### Running Tests
```bash
mvn test
```

## 🌐 Accessing Services

- **Eureka Dashboard:** http://localhost:8761
- **Admin Dashboard:** http://localhost:8081
- **Notification Service:** http://localhost:8082

## 📚 Documentation

Detailed documentation for each service is available in their respective directories:
- [Service Registry Documentation](./Service_Registry/README.md)
- [Admin Server Documentation](./Admin-Server/README.md)
- [Product Service Documentation](./Product_Servies/README.md)
- [Notification Service Documentation](./Notification-services/README.md)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License.

## 👥 Authors

- Spring Boot Microservices Team

---

**Built with ❤️ using Spring Boot 4.0 & Spring Cloud**
