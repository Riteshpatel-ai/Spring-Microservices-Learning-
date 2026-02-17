# Service Registry - Eureka Server

Netflix Eureka Server implementation for service discovery and registration in a microservices architecture.

## 📋 Overview

The Service Registry acts as the central hub for all microservices to register themselves and discover other services. This is a critical component that enables dynamic service discovery, load balancing, and fault tolerance.

## 🎯 Features

- ✅ Service Registration & Discovery
- ✅ Health Check Monitoring
- ✅ Service Instance Metadata
- ✅ RESTful Dashboard
- ✅ Self-Preservation Mode
- ✅ Zone-Aware Load Balancing

## ⚙️ Configuration

### Application Properties
```properties
spring.application.name=Service-Registry
server.port=8761
eureka.client.register-with-eureka=false
```

### Key Settings
- **Port:** 8761 (Default Eureka port)
- **Self-Registration:** Disabled (standalone mode)
- **Dashboard:** Enabled by default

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
java -jar target/Service-Registry-0.0.1-SNAPSHOT.jar
```

## 🌐 Accessing the Dashboard

Once started, access the Eureka Dashboard at:
```
http://localhost:8761
```

The dashboard displays:
- Registered service instances
- Instance status and metadata
- Lease information
- System status

## 📊 Technical Stack

- **Spring Boot:** 4.0.2
- **Spring Cloud:** 2025.1.0
- **Netflix Eureka Server**
- **Java:** 21

## 🔗 Dependencies

```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-eureka-server</artifactId>
</dependency>
```

## 📡 API Endpoints

| Endpoint | Description |
|----------|-------------|
| `/` | Eureka Dashboard UI |
| `/eureka/apps` | All registered applications (XML) |
| `/eureka/apps/{appId}` | Specific application info |
| `/eureka/instances/{instanceId}` | Instance details |

## 🔧 Advanced Configuration

### Cluster Mode
To run Eureka in cluster mode for high availability:
```properties
eureka.client.register-with-eureka=true
eureka.client.fetch-registry=true
eureka.client.service-url.defaultZone=http://peer1:8761/eureka,http://peer2:8761/eureka
```

### Self-Preservation
```properties
eureka.server.enable-self-preservation=true
eureka.server.renewal-percent-threshold=0.85
```

## 📝 Client Integration

Services can register with this Eureka server by adding:

```properties
eureka.client.service-url.defaultZone=http://localhost:8761/eureka
eureka.instance.prefer-ip-address=true
```

## 🐛 Troubleshooting

### Services Not Appearing
- Check network connectivity to port 8761
- Verify `eureka.client.service-url.defaultZone` in client services
- Check firewall rules

### Dashboard Not Loading
- Ensure port 8761 is not blocked
- Verify the service is running: `netstat -an | find "8761"`

## 📚 Additional Resources

- [Netflix Eureka Documentation](https://github.com/Netflix/eureka/wiki)
- [Spring Cloud Netflix](https://spring.io/projects/spring-cloud-netflix)

## 🤝 Contributing

Please read the main project's contributing guidelines.

---

**Part of the Spring Boot 4.0 Microservices Architecture**
