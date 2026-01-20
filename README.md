# Minimal E-Commerce Backend

A lightweight Spring Boot REST API for a minimal e-commerce platform with product management, shopping cart, order processing, and payment integration.

## Overview

This project provides a backend service for an e-commerce application with the following core features:
- **Product Management**: Browse and manage product catalog
- **Shopping Cart**: Add/remove items and manage cart
- **Order Management**: Create and track orders
- **Payment Processing**: Integrated payment handling with webhook support
- **User Management**: Basic user account support

## Tech Stack

- **Framework**: Spring Boot 3.x
- **Language**: Java 17+
- **Build Tool**: Maven
- **Database**: JPA/Hibernate (configurable)
- **HTTP Client**: RestTemplate
- **API**: RESTful JSON endpoints

## Project Structure

```
src/
├── main/
│   ├── java/com/vanditabyaa0908/youtube/minimalecommercebackend/
│   │   ├── config/              # Spring configuration
│   │   ├── controller/          # REST API endpoints
│   │   ├── dto/                 # Data Transfer Objects
│   │   ├── model/               # JPA entities
│   │   ├── repository/          # Data access layer
│   │   ├── service/             # Business logic
│   │   ├── webhook/             # Webhook handlers
│   │   └── MinimalEcommerceBackendApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/                    # Unit & integration tests
```

## API Endpoints

### Products
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create new product (admin)
- `PUT /api/products/{id}` - Update product (admin)
- `DELETE /api/products/{id}` - Delete product (admin)

### Cart
- `GET /api/cart` - Get current user's cart
- `POST /api/cart` - Add item to cart
- `DELETE /api/cart/{itemId}` - Remove item from cart
- `PUT /api/cart/{itemId}` - Update cart item quantity

### Orders
- `GET /api/orders` - Get user's orders
- `GET /api/orders/{id}` - Get order details
- `POST /api/orders` - Create new order
- `PUT /api/orders/{id}` - Update order status

### Payments
- `POST /api/payments` - Initiate payment
- `GET /api/payments/{id}` - Get payment status
- `POST /api/webhooks/payment` - Payment webhook handler

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Git

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/vanditabyaa09/minimalEcommerce.git
   cd minimalEcommerceBackend
   ```

2. **Build the project**
   ```bash
   ./mvnw clean install
   ```

3. **Configure application properties**
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.application.name=minimal-ecommerce-backend
   spring.jpa.hibernate.ddl-auto=update
   spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
   spring.datasource.username=root
   spring.datasource.password=your-password
   ```

4. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```
   
   The API will be available at `http://localhost:8080`

## Development

### Building
```bash
./mvnw clean package
```

### Running Tests
```bash
./mvnw test
```

### Running with Maven Wrapper
```bash
# On macOS/Linux
./mvnw spring-boot:run

# On Windows
mvnw.cmd spring-boot:run
```

## Database Setup

### MySQL Example
```sql
CREATE DATABASE ecommerce;
USE ecommerce;
```

Configure connection in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

## Key Components

### Models
- **Product**: Represents items in the catalog
- **User**: Customer account information
- **Order**: Customer orders with order items
- **OrderItem**: Individual items within an order
- **CartItem**: Items in user's shopping cart
- **Payment**: Payment transaction records

### Services
- **ProductService**: Product catalog operations
- **CartService**: Shopping cart management
- **OrderService**: Order processing and management
- **PaymentService**: Payment processing
- **MockPaymentClient**: Mock payment gateway for testing

### Controllers
- **ProductController**: Product endpoints
- **CartController**: Cart management endpoints
- **OrderController**: Order endpoints
- **PaymentController**: Payment endpoints
- **PaymentWebhookController**: Webhook receiver for payment notifications

## Payment Integration

The application includes a mock payment client for testing. To integrate with a real payment provider:

1. Replace `MockPaymentClient` with actual provider SDK
2. Update `PaymentService` with provider-specific logic
3. Configure payment webhook endpoint in provider dashboard
4. Update `PaymentWebhookController` to handle provider's webhook format

## Error Handling

The API returns standard HTTP status codes:
- `200 OK` - Successful request
- `201 Created` - Resource created
- `400 Bad Request` - Invalid input
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error

## Security Notes

⚠️ **This is a minimal demo project. For production:**
- Implement authentication (Spring Security, JWT)
- Add authorization/role-based access control
- Validate and sanitize all inputs
- Use HTTPS for all endpoints
- Secure sensitive data (passwords, payment info)
- Implement rate limiting
- Add CORS configuration if needed

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## Troubleshooting

### Common Issues

**Port already in use**
```bash
# Change port in application.properties
server.port=8081
```

**Database connection error**
- Verify MySQL/database is running
- Check credentials in `application.properties`
- Ensure database exists

**Build failure**
```bash
# Clean and rebuild
./mvnw clean install -DskipTests
```

## Roadmap

- [ ] User authentication & authorization
- [ ] Product reviews and ratings
- [ ] Inventory management
- [ ] Email notifications
- [ ] Order tracking
- [ ] Advanced payment options
- [ ] Admin dashboard

## License

This project is open source and available under the MIT License.

## Author

Vandita Byaa ([GitHub](https://github.com/vanditabyaa09))

## Support

For issues, questions, or suggestions, please open an issue on [GitHub Issues](https://github.com/vanditabyaa09/minimalEcommerce/issues).

---

**Last Updated**: January 2026

