## Food Delivery System - Architecture Guide

### System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                        Web Client (HTML/CSS/JS)                 │
│                    (http://localhost:8080)                      │
└────────────────────────────┬────────────────────────────────────┘
                             │ HTTP/REST
┌────────────────────────────▼────────────────────────────────────┐
│                    Spring Boot Application                       │
│                   (localhost:8080/api/*)                         │
├─────────────────────────────────────────────────────────────────┤
│  Controllers → Services → Repositories → MySQL Database         │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │              Controller Layer (REST APIs)                │  │
│  │  ├─ AuthController                                       │  │
│  │  ├─ RestaurantController                                 │  │
│  │  ├─ MenuItemController                                   │  │
│  │  ├─ OrderController                                      │  │
│  │  └─ ReviewController                                     │  │
│  └──────────────────────────────────────────────────────────┘  │
│                             │                                    │
│  ┌──────────────────────────▼──────────────────────────────┐  │
│  │             Service Layer (Business Logic)              │  │
│  │  ├─ UserService                                          │  │
│  │  ├─ RestaurantService                                    │  │
│  │  ├─ MenuItemService                                      │  │
│  │  ├─ OrderService                                         │  │
│  │  └─ ReviewService                                        │  │
│  └──────────────────────────────────────────────────────────┘  │
│                             │                                    │
│  ┌──────────────────────────▼──────────────────────────────┐  │
│  │          Repository Layer (Data Access)                 │  │
│  │  ├─ UserRepository                                       │  │
│  │  ├─ RestaurantRepository                                 │  │
│  │  ├─ MenuItemRepository                                   │  │
│  │  ├─ OrderRepository                                      │  │
│  │  ├─ OrderItemRepository                                  │  │
│  │  ├─ ReviewRepository                                     │  │
│  │  └─ DeliveryAgentRepository                              │  │
│  └──────────────────────────────────────────────────────────┘  │
│                             │                                    │
│  ┌──────────────────────────▼──────────────────────────────┐  │
│  │            Entity Layer (Data Models)                    │  │
│  │  ├─ User                                                 │  │
│  │  ├─ Restaurant                                           │  │
│  │  ├─ MenuItem                                             │  │
│  │  ├─ Order                                                │  │
│  │  ├─ OrderItem                                            │  │
│  │  ├─ Review                                               │  │
│  │  └─ DeliveryAgent                                        │  │
│  └──────────────────────────────────────────────────────────┘  │
│                             │                                    │
└─────────────────────────────┼────────────────────────────────────┘
                              │ JDBC/Hibernate
┌─────────────────────────────▼────────────────────────────────────┐
│                    MySQL Database                                 │
│  ┌──────────────────────────────────────────────────────────┐   │
│  │  Tables: users, restaurants, menu_items, orders,         │   │
│  │  order_items, reviews, delivery_agents                   │   │
│  └──────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
```

### Component Relationships

```
User (1) ──────┐
               ├─→ Restaurant (1) ──→ MenuItem (1) ──→ Order (1) ──→ OrderItem (many)
               │                                        │
DeliveryAgent ──→ Order ──────────────────────────→ Review
```

### API Flow Example: Creating an Order

```
1. Customer Login
   POST /api/auth/login → Returns User ID & Token

2. Browse Restaurants
   GET /api/restaurants/city/{city} → Returns list of restaurants

3. View Menu
   GET /api/menu-items/restaurant/{restaurantId} → Returns menu items

4. Create Order
   POST /api/orders
   {
     customerId: 1,
     restaurantId: 1,
     orderItems: [...],
     deliveryAddress: "..."
   }

5. Track Order
   GET /api/orders/{orderId} → Returns order status

6. Update Status (Restaurant/Admin)
   PUT /api/orders/{id}/status/CONFIRMED

7. Leave Review (After Delivery)
   POST /api/reviews → Submit rating and feedback
```

### Database Relationships

```
┌─────────────────────────────────────────────────────┐
│ USERS                                               │
│ user_id (PK) | email | password | role | ...        │
└─────────┬───────────────────────────────────────────┘
          │
          ├─→ RESTAURANTS (owner_id FK)
          │   restaurant_id (PK) | name | cuisine | ...
          │
          ├─→ ORDERS (customer_id FK)
          │   order_id (PK) | status | total | ...
          │
          └─→ DELIVERY_AGENTS (user_id FK)
              agent_id (PK) | license | vehicle | ...

┌─────────────────────────────────────────────────────┐
│ RESTAURANTS                                         │
│ restaurant_id (PK) | owner_id (FK) | ...            │
└────┬───────────────────────────────────────────────┘
     │
     └─→ MENU_ITEMS (restaurant_id FK)
         item_id (PK) | name | price | ...

┌─────────────────────────────────────────────────────┐
│ ORDERS                                              │
│ order_id (PK) | customer_id (FK) | ...              │
└────┬───────────────────────────────────────────────┘
     │
     ├─→ ORDER_ITEMS (order_id FK)
     │   order_item_id (PK) | menu_item_id (FK) | qty | ...
     │
     └─→ REVIEWS (order_id FK)
         review_id (PK) | rating | comment | ...
```

### Security Architecture

```
┌──────────────────────────────────────────┐
│  HTTP Request                            │
└────────────────────┬─────────────────────┘
                     │
┌────────────────────▼─────────────────────┐
│  CORS Filter                             │
│  (Allows all origins for development)    │
└────────────────────┬─────────────────────┘
                     │
┌────────────────────▼─────────────────────┐
│  Spring Security Filter                  │
│  (Checks permissions)                    │
└────────────────────┬─────────────────────┘
                     │
┌────────────────────▼─────────────────────┐
│  Public Routes (No Auth Required)        │
│  • /api/auth/register                    │
│  • /api/auth/login                       │
│  • /api/restaurants/**                   │
└────────────────────┬─────────────────────┘
                     │
        ┌────────────┴────────────┐
        │                         │
   YES (Public)          NO (Protected)
        │                         │
        ▼                         ▼
   Allow Access         Check JWT Token
                             │
                    ┌────────┴────────┐
                    │                 │
               Valid Token        Invalid
                    │                 │
                    ▼                 ▼
              Allow Access      Return 401
```

### Data Flow: Placing an Order

```
CLIENT REQUEST
     │
     ▼
OrderController.createOrder(OrderDTO)
     │
     ├─→ Validate customer exists (UserService)
     ├─→ Validate restaurant exists (RestaurantService)
     ├─→ Check minimum order value
     │
     ▼
OrderService.createOrder(OrderDTO)
     │
     ├─→ Create Order entity
     ├─→ Calculate totals:
     │   • Subtotal (from items)
     │   • Tax (5% of subtotal)
     │   • Delivery fee (from restaurant)
     │   • Total = subtotal + tax + delivery fee
     │
     ├─→ Save Order to database
     │
     ├─→ For each item in order:
     │   ├─→ Create OrderItem
     │   ├─→ Link to MenuItem
     │   └─→ Save OrderItem
     │
     ▼
Return OrderDTO to client
```

### User Workflows

#### Customer Workflow
```
1. Register Account
   ├─ Email, Password, Address
   └─ Role: CUSTOMER

2. Browse & Search
   ├─ Get all restaurants
   ├─ Filter by city
   └─ Filter by cuisine

3. Place Order
   ├─ Select restaurant
   ├─ Choose items
   ├─ Specify delivery address
   ├─ Select payment method
   └─ Create order

4. Track Order
   ├─ View order status
   ├─ See delivery progress
   └─ Estimated delivery time

5. Review
   ├─ Rate restaurant (1-5)
   ├─ Rate food quality
   ├─ Rate delivery quality
   └─ Add comments
```

#### Restaurant Owner Workflow
```
1. Register Account
   ├─ Email, Password
   └─ Role: RESTAURANT_OWNER

2. Create Restaurant
   ├─ Name, Address, Phone
   ├─ Cuisine type
   ├─ Opening/Closing hours
   ├─ Minimum order value
   └─ Delivery fee

3. Manage Menu
   ├─ Add items with price
   ├─ Categorize items
   ├─ Toggle availability
   └─ Update preparation time

4. Process Orders
   ├─ View incoming orders
   ├─ Confirm/Prepare
   ├─ Assign delivery agent
   └─ Mark as ready

5. Analytics
   ├─ View order history
   ├─ Check reviews
   └─ Monitor ratings
```

#### Delivery Agent Workflow
```
1. Register Account
   ├─ License number
   ├─ Vehicle type
   └─ Role: DELIVERY_AGENT

2. Get Verified
   ├─ Admin verification
   └─ Status: VERIFIED

3. Accept Deliveries
   ├─ View available orders
   ├─ Accept order
   └─ Status: OUT_FOR_DELIVERY

4. Complete Delivery
   ├─ Track location
   ├─ Update progress
   └─ Mark as delivered

5. Ratings
   ├─ Receive customer ratings
   └─ Track performance metrics
```

### Scalability Considerations

For production, consider:

1. **Database Optimization**
   - Add indexes for frequently queried fields
   - Use connection pooling
   - Implement caching (Redis)

2. **API Optimization**
   - Implement pagination
   - Add request rate limiting
   - Use compression

3. **Security**
   - Implement JWT tokens
   - Add HTTPS/SSL
   - Validate all inputs

4. **Performance**
   - Cache restaurant and menu data
   - Use async processing for emails
   - Implement database replication

5. **Monitoring**
   - Add logging (Log4j2, SLF4J)
   - Monitor database performance
   - Track API response times

---

**Architecture designed for scalability and maintainability**
