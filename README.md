# SmartShelfX - AI Inventory Forecast & Auto Restock System

A full-stack inventory management system with AI-powered forecasting and automatic restocking capabilities.

## 🚀 Features

- **User Authentication**: Secure signup/login with JWT tokens
- **Inventory Management**: Complete CRUD operations for inventory items
- **Real-time Status Tracking**: Automatic status calculation (In Stock, Low Stock, Out of Stock, Overstocked)
- **AI Forecast Demand**: Predictive demand forecasting
- **Auto-Restock**: Automated restocking capabilities
- **Multi-tenant Support**: Company-wise inventory management
- **Role-based Access**: Different access levels for users

## 🏗️ Tech Stack

### Backend
- **Framework**: Spring Boot 3.4.1
- **Java Version**: 21 (Compatible with Java 25)
- **Database**: MySQL 8.0
- **Security**: Spring Security + JWT Authentication
- **ORM**: Hibernate/JPA
- **Build Tool**: Maven 3.9.5

### Frontend
- **Framework**: React 19
- **Build Tool**: Vite 6.3.5
- **Language**: TypeScript
- **Styling**: Tailwind CSS v4.1.3
- **UI Components**: Custom component library

## 📁 Project Structure

```
SmartShelfX/
├── inventory_ai_backend/       # Spring Boot backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/mayurima/inventoryai/
│   │   │   │       ├── controller/
│   │   │   │       ├── entity/
│   │   │   │       ├── repository/
│   │   │   │       ├── service/
│   │   │   │       ├── dto/
│   │   │   │       └── security/
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   ├── pom.xml
│   └── README.md
│
└── Login_Dashboard/            # React frontend
    ├── src/
    │   ├── components/
    │   ├── services/
    │   ├── styles/
    │   ├── App.tsx
    │   └── main.tsx
    ├── package.json
    └── vite.config.ts
```

## 🔧 Prerequisites

- **Java**: JDK 21 or higher
- **Maven**: 3.9.5 or higher
- **MySQL**: 8.0 or higher
- **Node.js**: 18.x or higher
- **npm**: 9.x or higher

## 📦 Installation

### 1. Clone the Repository
```bash
git clone https://github.com/Mayurima28/SmartShelfX.git
cd SmartShelfX
```

### 2. Database Setup
```sql
-- Create database
CREATE DATABASE inventory_ai;

-- The application will automatically create tables on first run
```

### 3. Backend Setup

```bash
cd inventory_ai_backend

# Configure application.properties
# Edit src/main/resources/application.properties with your database credentials:
# spring.datasource.url=jdbc:mysql://localhost:3306/inventory_ai
# spring.datasource.username=your_username
# spring.datasource.password=your_password

# Build the project
mvn clean package -DskipTests

# Run the backend
java -jar target/SmartShelfX-0.0.1-SNAPSHOT.jar
```

Backend will start on: `http://localhost:8080`

### 4. Frontend Setup

```bash
cd Login_Dashboard

# Install dependencies
npm install

# Start development server
npm run dev
```

Frontend will start on: `http://localhost:3001`

## 🔐 API Endpoints

### Authentication
- `POST /api/signup` - User registration
- `POST /api/login` - User login

### Inventory Management (Requires JWT Token)
- `GET /api/inventory` - Get all inventory items
- `GET /api/inventory/{id}` - Get item by ID
- `POST /api/inventory` - Create new item
- `PUT /api/inventory/{id}` - Update item
- `DELETE /api/inventory/{id}` - Delete item

## 📊 Database Schema

### Users Table
- `user_id` (Primary Key)
- `name` (Full Name)
- `email` (Unique)
- `company_name`
- `contact_number`
- `password_hash`
- `role_id` (Foreign Key)
- `warehouse_location`
- `created_at`

### Inventory Items Table
- `item_id` (Primary Key)
- `item_name`
- `sku` (Stock Keeping Unit)
- `category`
- `quantity`
- `min_stock` (Minimum stock threshold)
- `max_stock` (Maximum stock threshold)
- `price`
- `supplier`
- `last_restocked`
- `status` (In Stock, Low Stock, Out of Stock, Overstocked)
- `forecast_demand`
- `auto_restock_enabled`
- `last_updated`

## 🔒 Security Features

- **JWT Authentication**: Secure token-based authentication
- **CORS Configuration**: Configured for frontend-backend communication
- **Password Encryption**: BCrypt password hashing
- **Role-based Access Control**: Different permissions for different roles

## 🌟 Key Features Explained

### Automatic Status Calculation
The system automatically calculates inventory status:
- **In Stock**: quantity >= maxStock
- **Low Stock**: quantity <= minStock
- **Out of Stock**: quantity = 0
- **Overstocked**: quantity > maxStock

### Forecast Demand
AI-powered demand forecasting with 20% increase prediction for auto-restock enabled items.

## 🚀 Deployment

### Backend Deployment
```bash
# Build production JAR
mvn clean package -DskipTests

# Run with production profile
java -jar target/SmartShelfX-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

### Frontend Deployment
```bash
# Build for production
npm run build

# The dist/ folder contains production-ready files
```

## 🛠️ Development

### Backend Development
```bash
# Run in development mode
mvn spring-boot:run
```

### Frontend Development
```bash
# Run with hot reload
npm run dev
```

## 📝 Environment Variables

### Backend (.env or application.properties)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/inventory_ai
spring.datasource.username=your_username
spring.datasource.password=your_password
jwt.secret=your_jwt_secret_key
jwt.expirationMs=86400000
server.port=8080
```

### Frontend (.env)
```env
VITE_API_BASE_URL=http://localhost:8080/api
```

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License.

## 👥 Authors

- **Mayurima** - [Mayurima28](https://github.com/Mayurima28)

## 🙏 Acknowledgments

- Spring Boot documentation
- React documentation
- Tailwind CSS
- MySQL
- Vite

## 📞 Support

For support, email mayurima28@example.com or open an issue in the repository.

---

Made with ❤️ by Mayurima28
