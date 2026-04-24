# Food Delivery System

A comprehensive food delivery platform built with **Spring Boot** and **MySQL**, providing a complete solution for managing users, restaurants, menus, orders, and deliveries.

## Features

### 1. **User Management**
   - User registration and authentication
   - Role-based access (Customer, Restaurant Owner, Delivery Agent)
   - User profile management
   - Password encryption with BCrypt

### 2. **Restaurant Management**
   - Restaurant registration and management
   - Restaurant details (cuisine, opening hours, delivery fee, etc.)
   - Restaurant search by city or cuisine
   - Active/inactive restaurant status

### 3. **Menu & Food Items**
   - Add/edit/delete menu items
   - Categorize items (appetizers, mains, desserts, etc.)
   - Track item availability
   - Mark vegetarian items
   - Preparation time tracking

### 4. **Order Management**
   - Place orders with multiple items
   - Track order status (Pending, Confirmed, Preparing, Out for Delivery, Delivered)
   - Automatic tax and delivery fee calculation
   - Support for multiple payment methods
   - Order history tracking

### 5. **Delivery Management**
   - Delivery agent registration and verification
   - Assign delivery agents to orders
   - Track delivery status
   - Delivery agent performance metrics

### 6. **Reviews & Ratings**
   - Customer reviews for restaurants
   - Rating system (1-5 stars)
   - Separate ratings for food quality and delivery quality
   - Review history

### 7. **Admin Dashboard**
   - View all orders, restaurants, users
   - Manage system-wide configurations
   - Generate reports and analytics

## Project Structure

```
food-delivery-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── fooddelivery/
│   │   │           ├── FoodDeliveryApplication.java      (Main application class)
│   │   │           ├── config/
│   │   │           │   └── SecurityConfig.java            (Security configuration)
│   │   │           ├── entity/
│   │   │           │   ├── User.java
│   │   │           │   ├── Restaurant.java
│   │   │           │   ├── MenuItem.java
│   │   │           │   ├── Order.java
│   │   │           │   ├── OrderItem.java
│   │   │           │   ├── Review.java
│   │   │           │   └── DeliveryAgent.java
│   │   │           ├── repository/
│   │   │           │   ├── UserRepository.java
│   │   │           │   ├── RestaurantRepository.java
│   │   │           │   ├── MenuItemRepository.java
│   │   │           │   ├── OrderRepository.java
│   │   │           │   ├── OrderItemRepository.java
│   │   │           │   ├── ReviewRepository.java
│   │   │           │   └── DeliveryAgentRepository.java
│   │   │           ├── service/
│   │   │           │   ├── UserService.java
│   │   │           │   ├── RestaurantService.java
│   │   │           │   ├── MenuItemService.java
│   │   │           │   ├── OrderService.java
│   │   │           │   └── ReviewService.java
│   │   │           ├── controller/
│   │   │           │   ├── AuthController.java
│   │   │           │   ├── RestaurantController.java
│   │   │           │   ├── MenuItemController.java
│   │   │           │   ├── OrderController.java
│   │   │           │   └── ReviewController.java
│   │   │           ├── dto/
│   │   │           │   ├── UserDTO.java
│   │   │           │   ├── RegisterDTO.java
│   │   │           │   ├── RestaurantDTO.java
│   │   │           │   ├── MenuItemDTO.java
│   │   │           │   ├── OrderDTO.java
│   │   │           │   ├── OrderItemDTO.java
│   │   │           │   ├── ReviewDTO.java
│   │   │           │   └── AuthResponse.java
│   │   │           ├── exception/
│   │   │           │   ├── ResourceNotFoundException.java
│   │   │           │   ├── BadRequestException.java
│   │   │           │   └── GlobalExceptionHandler.java
│   │   │           └── security/
│   │   └── resources/
│   │       └── application.properties         (Configuration file)
│   └── test/
├── database_schema.sql                        (MySQL database schema)
├── pom.xml                                    (Maven dependencies)
└── README.md                                  (This file)
```

## Prerequisites

- **Java 17 or higher**
- **Maven 3.6+**
- **MySQL 8.0+**
- **Git** (optional, for version control)

## Installation & Setup

### 1. Clone or Download the Project
```bash
git clone <repository-url>
cd food-delivery-system
```

### 2. Create MySQL Database
```bash
mysql -u root -p
```

Then run the database schema:
```bash
source database_schema.sql;
```

Or manually create the database and tables using the `database_schema.sql` file.

### 3. Update Database Configuration
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/food_delivery_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### 4. Install Dependencies
```bash
mvn clean install
```

### 5. Run the Application
```bash
mvn spring-boot:run
```

Or compile and run:
```bash
mvn clean package
java -jar target/food-delivery-system-1.0.0.jar
```

The application will start on `http://localhost:8080`

## API Endpoints

### Authentication APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login user |
| GET | `/api/auth/user/{id}` | Get user details |
| PUT | `/api/auth/user/{id}` | Update user profile |

### Restaurant APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/restaurants` | Get all restaurants |
| GET | `/api/restaurants/{id}` | Get restaurant details |
| GET | `/api/restaurants/city/{city}` | Get restaurants by city |
| GET | `/api/restaurants/cuisine/{cuisine}` | Get restaurants by cuisine |
| POST | `/api/restaurants` | Create restaurant |
| PUT | `/api/restaurants/{id}` | Update restaurant |
| DELETE | `/api/restaurants/{id}` | Delete restaurant |

### Menu Item APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/menu-items/{id}` | Get menu item |
| GET | `/api/menu-items/restaurant/{restaurantId}` | Get restaurant menu |
| GET | `/api/menu-items/restaurant/{restaurantId}/category/{category}` | Get items by category |
| POST | `/api/menu-items` | Create menu item |
| PUT | `/api/menu-items/{id}` | Update menu item |
| DELETE | `/api/menu-items/{id}` | Delete menu item |

### Order APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/orders/{id}` | Get order details |
| GET | `/api/orders/customer/{customerId}` | Get customer orders |
| GET | `/api/orders/restaurant/{restaurantId}` | Get restaurant orders |
| GET | `/api/orders/status/{status}` | Get orders by status |
| POST | `/api/orders` | Create order |
| PUT | `/api/orders/{id}/status/{status}` | Update order status |
| PUT | `/api/orders/{id}/assign-delivery/{agentId}` | Assign delivery agent |

### Review APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/reviews/{id}` | Get review |
| GET | `/api/reviews/restaurant/{restaurantId}` | Get restaurant reviews |
| GET | `/api/reviews/customer/{customerId}` | Get customer reviews |
| POST | `/api/reviews` | Create review |

## Sample API Requests

### Register a User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "customer@example.com",
    "password": "password123",
    "firstName": "John",
    "lastName": "Doe",
    "phoneNumber": "9876543210",
    "address": "123 Main St",
    "city": "New York",
    "zipCode": "10001",
    "role": "CUSTOMER"
  }'
```

### Get All Restaurants
```bash
curl http://localhost:8080/api/restaurants
```

### Create an Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "restaurantId": 1,
    "deliveryAddress": "456 Oak Ave",
    "orderItems": [
      {
        "menuItemId": 1,
        "quantity": 2,
        "specialInstructions": "No onions"
      }
    ],
    "paymentMethod": "CREDIT_CARD"
  }'
```

## Database Schema Overview

### Users Table
Stores user information with roles (Customer, Restaurant Owner, Delivery Agent)

### Restaurants Table
Stores restaurant details, linked to owner user

### Menu Items Table
Stores food items for each restaurant

### Orders Table
Stores order information with status tracking

### Order Items Table
Stores individual items within each order

### Reviews Table
Stores customer reviews and ratings for restaurants

### Delivery Agents Table
Stores delivery agent information and status

## Technology Stack

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: MySQL 8.0
- **ORM**: JPA/Hibernate
- **Security**: Spring Security with BCrypt
- **Build Tool**: Maven
- **Additional Libraries**: 
  - Lombok (for reducing boilerplate)
  - Jackson (for JSON processing)
  - JWT (for authentication tokens)

## Future Enhancements

- [ ] Real-time order tracking with WebSocket
- [ ] Payment gateway integration (Stripe, PayPal)
- [ ] Email/SMS notifications
- [ ] Admin dashboard UI
- [ ] Mobile app integration
- [ ] Recommendation engine
- [ ] Advanced analytics and reporting
- [ ] Multi-language support
- [ ] Chat support between customers and restaurants

## Troubleshooting

### Issue: Database Connection Failed
**Solution**: Ensure MySQL is running and credentials in `application.properties` are correct.

### Issue: Port 8080 Already in Use
**Solution**: Change port in `application.properties`:
```properties
server.port=8081
```

### Issue: Build Failure
**Solution**: Clear Maven cache and rebuild:
```bash
mvn clean install
```

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see LICENSE file for details.

## Contact

For issues, questions, or suggestions, please open an issue on GitHub or contact the development team.

---

**Version**: 1.0.0
**Last Updated**: 2024
"# se-project-" 
