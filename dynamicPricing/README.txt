Dynamic Pricing Engine

The Dynamic Pricing Engine is a backend system that calculates product prices in real-time based on configurable business rules such as demand, time, and inventory levels.

Tech Stack
--------------------
- Java
- Spring Boot
- Spring Data JPA
- Hibernate Validator
- MySQL
- Lombok

Core Features
----------------------------
Base price configuration for products
Dynamic price calculation
Surge pricing (based on demand)
Time-based pricing (peak hours)
Inventory-based pricing (low stock adjustment)
Admin APIs for rule configuration (Create, Update, Delete)

API Endpoints
------------------------
1. Product APIs 
	Create Product -> POST /products
	Get Product-> GET /products/{id}
	
2 Rule APIs
	Create Rule-> POST /admin/rules
	Get All Rules-> GET /admin/rules
	Update Rule-> PUT /admin/rules/{id}
	Delete Rule ->DELETE /admin/rules/{id}
	
3. Get Dynamic Price
	GET /pricing/{productId}?demand=150&stock=5&hour=19