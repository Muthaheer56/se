# Food Delivery System - Quick Start Guide

## 🚀 Quick Setup (5 minutes)

### Step 1: Setup MySQL Database

1. **Install MySQL** (if not already installed)
   - Download from: https://dev.mysql.com/downloads/mysql/

2. **Create Database**
   ```bash
   mysql -u root -p < database_schema.sql
   ```
   Or manually:
   ```bash
   mysql -u root -p
   > CREATE DATABASE IF NOT EXISTS food_delivery_db;
   > USE food_delivery_db;
   > (Copy and paste content from database_schema.sql)
   ```

### Step 2: Configure Database Connection

Open `src/main/resources/application.properties` and update:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/food_delivery_db
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

### Step 3: Build and Run

```bash
# Navigate to project directory
cd food-delivery-system

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start at: **http://localhost:8080**

---

## 📱 Using the Web Interface

1. Open **http://localhost:8080** in your browser
2. **Search for restaurants** by city
3. **View restaurant details** and menu
4. **Create an account** or login
5. **Place orders** and track delivery

---

## 🧪 Testing with Postman/cURL

### 1. Register a User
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

### 2. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "customer@example.com",
    "password": "password123"
  }'
```

### 3. Get All Restaurants
```bash
curl http://localhost:8080/api/restaurants
```

### 4. Search Restaurants by City
```bash
curl http://localhost:8080/api/restaurants/city/NewYork
```

### 5. Create Restaurant (as owner)
```bash
curl -X POST http://localhost:8080/api/restaurants \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Pizza Palace",
    "address": "456 Park Ave",
    "city": "New York",
    "phoneNumber": "5551234567",
    "description": "Best pizza in town",
    "cuisineType": "Italian",
    "openingTime": "10:00:00",
    "closingTime": "22:00:00",
    "minimumOrderValue": 10.0,
    "deliveryFee": 2.5
  }'
```

### 6. Create Menu Item
```bash
curl -X POST http://localhost:8080/api/menu-items \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Margherita Pizza",
    "description": "Classic pizza with mozzarella",
    "price": 12.99,
    "category": "Pizza",
    "isVegetarian": true,
    "isAvailable": true,
    "preparationTime": 30,
    "restaurantId": 1
  }'
```

### 7. Create Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "restaurantId": 1,
    "deliveryAddress": "789 Main Ave",
    "subtotal": 25.98,
    "orderItems": [
      {
        "menuItemId": 1,
        "quantity": 2,
        "specialInstructions": "Extra cheese"
      }
    ],
    "paymentMethod": "CREDIT_CARD"
  }'
```

### 8. Get Order Status
```bash
curl http://localhost:8080/api/orders/1
```

### 9. Update Order Status
```bash
curl -X PUT http://localhost:8080/api/orders/1/status/CONFIRMED
```

### 10. Add Review
```bash
curl -X POST http://localhost:8080/api/reviews \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": 1,
    "restaurantId": 1,
    "customerId": 1,
    "rating": 5,
    "comment": "Excellent service and delicious food!",
    "foodQuality": 5,
    "deliveryQuality": 4
  }'
```

---

## 🗄️ Database Tables Overview

| Table | Purpose |
|-------|---------|
| users | Stores all users (customers, owners, agents) |
| restaurants | Restaurant details and information |
| menu_items | Food items in each restaurant |
| orders | Customer orders |
| order_items | Items within each order |
| reviews | Customer reviews and ratings |
| delivery_agents | Delivery agent information |

---

## 🔐 User Roles

1. **CUSTOMER** - Can browse restaurants, place orders, and review
2. **RESTAURANT_OWNER** - Can manage restaurants and menus
3. **DELIVERY_AGENT** - Can accept and complete deliveries
4. **ADMIN** - System administrator with full access

---

## 📝 Important Notes

- Default password encoding: BCrypt
- All timestamps in UTC
- Delivery fee is added automatically from restaurant settings
- Tax is calculated as 5% of subtotal
- Order statuses: PENDING → CONFIRMED → PREPARING → OUT_FOR_DELIVERY → DELIVERED
- Reviews can only be created after order delivery

---

## ⚠️ Troubleshooting

### Port 8080 Already in Use
```properties
# In application.properties, change to:
server.port=8081
```

### MySQL Connection Error
- Check if MySQL is running
- Verify credentials in application.properties
- Ensure database exists: `CREATE DATABASE food_delivery_db;`

### Build Errors
```bash
# Clear and rebuild
mvn clean install -DskipTests
```

### CORS Issues (Frontend-Backend)
- CORS is enabled for all origins in SecurityConfig
- Change if needed for production

---

## 🎯 Next Steps

1. ✅ Set up the database
2. ✅ Configure application.properties
3. ✅ Build and run the project
4. ✅ Test APIs with Postman or cURL
5. ⏳ Develop mobile app integration
6. ⏳ Deploy to cloud (AWS, Azure, Heroku)

---

## 📚 API Documentation

Full API documentation is available in README.md

## 💡 Tips for Development

- Use Postman for API testing
- Enable debug logging: `logging.level.com.fooddelivery=DEBUG`
- Check application logs for errors
- Use database GUI tools (MySQL Workbench, DataGrip)

---

**Happy Coding! 🎉**
