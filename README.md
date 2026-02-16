A distributed system built with Spring Cloud, featuring independent microservices for Order and Product management, unified through an API Gateway and Service Discovery.
🏗️ Architecture Overview
         The system consists of four main components designed to demonstrate a scalable, decoupled microservices environment:
         Eureka Server: The Service Registry where all microservices register themselves.
         API Gateway: The single entry point for all client requests, routing them to the appropriate service.
         Product Microservice: Manages product catalogs and inventory (Database A).
         Order Microservice: Manages customer orders and uses OpenFeign to fetch product details from the Product service (Database B).
🛠️ Tech Stack
    Java 17+ / Spring Boot 3.x
    Spring Cloud 
    Netflix Eureka: Service Discovery
    Spring Cloud Gateway: Centralized Routing
    Spring Cloud OpenFeign: Declarative REST Client for inter-service communication
    Databases: [e.g., MySQL for Orders, PostgreSQL for Products]
    Resilience4j: (Optional) For circuit breaking

🚀 Getting Started
    Prerequisites:    JDK 17 or higher
                        Maven 3.8+
                        Instances of databases running locally
    Execution Order
        For the system to initialize correctly, start the services in this specific order:
        Eureka Server: Starts on port 8761
        Product Service: Registers with Eureka
        Order Service: Registers with Eureka
        API Gateway: Starts on port 8080
        Bash# Example: Starting the Eureka Server
                        cd eureka-server
                        mvn spring-boot:run
🔗 Inter-Service Communication (Feign)
        The Order Service communicates with the Product Service to validate items before placing an order. This is handled via 
        OpenFeign:Java
        @FeignClient(name = "PRODUCT-SERVICE")
        public interface ProductClient {
                @GetMapping("/api/products/{id}")
                ProductDTO getProductById(@PathVariable Long id);
        }
🚦 API Routes
    All requests should be directed through the API Gateway (Port 8080):
    Feature                Gateway Route            Target Service
    Product List           GET /products/**          product-service
    Place Order            POST /orders/**           order-service
    Registry UI            http://localhost:8761     eureka-server
    
📂 Project Structure
├── eureka-server/      # Service Registry
├── api-gateway/        # Central Entry Point
├── product-service/    # Inventory Management (DB 1)
└── order-service/      # Sales Management (DB 2)
📄 License
This project is licensed under the MIT License.
