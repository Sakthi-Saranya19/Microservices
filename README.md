A distributed system built with Spring Cloud, featuring independent microservices for Order and Product management, unified through an API Gateway and Service Discovery.🏗️ Architecture OverviewThe system consists of four main components designed to demonstrate a scalable, decoupled microservices environment:Eureka Server: The Service Registry where all microservices register themselves.API Gateway: The single entry point for all client requests, routing them to the appropriate service.Product Microservice: Manages product catalogs and inventory (Database A).Order Microservice: Manages customer orders and uses OpenFeign to fetch product details from the Product service (Database B).🛠️ Tech StackJava 17+ / Spring Boot 3.xSpring Cloud Netflix Eureka: Service DiscoverySpring Cloud Gateway: Centralized RoutingSpring Cloud OpenFeign: Declarative REST Client for inter-service communicationDatabases: [e.g., MySQL for Orders, PostgreSQL for Products]Resilience4j: (Optional) For circuit breaking🚀 Getting StartedPrerequisitesJDK 17 or higherMaven 3.8+Instances of [Your Databases] running locallyExecution OrderFor the system to initialize correctly, start the services in this specific order:Eureka Server: Starts on port 8761Product Service: Registers with EurekaOrder Service: Registers with EurekaAPI Gateway: Starts on port 8080Bash# Example: Starting the Eureka Server
cd eureka-server
mvn spring-boot:run
🔗 Inter-Service Communication (Feign)The Order Service communicates with the Product Service to validate items before placing an order. This is handled via OpenFeign:Java@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductClient {
    @GetMapping("/api/products/{id}")
    ProductDTO getProductById(@PathVariable Long id);
}
🚦 API RoutesAll requests should be directed through the API Gateway (Port 8080):FeatureGateway RouteTarget ServiceProduct ListGET /products/**product-servicePlace OrderPOST /orders/**order-serviceRegistry UIhttp://localhost:8761eureka-server📂 Project StructurePlaintext.
├── eureka-server/      # Service Registry
├── api-gateway/        # Central Entry Point
├── product-service/    # Inventory Management (DB 1)
└── order-service/      # Sales Management (DB 2)
📄 LicenseThis project is licensed under the MIT License.
