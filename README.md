# Fitness Tracker Application

A Spring Boot application for tracking fitness activities with JWT-based authentication and MongoDB database.

##  Security Notice

This application has been configured with security best practices. **All sensitive credentials must be provided via environment variables.** No hardcoded credentials are included in this repository.

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker and Docker Compose (for MongoDB)
- MongoDB (or use the provided Docker Compose setup)

##  Project Structure

```
fitness-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/fitnesstrackingapp/fitness_tracker/
│   │   │   ├── config/          # Security and application configuration
│   │   │   ├── controller/      # REST API controllers
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── entity/          # MongoDB entities
│   │   │   ├── jwt/             # JWT authentication logic
│   │   │   ├── repository/      # MongoDB repositories
│   │   │   ├── service/         # Business logic services
│   │   │   └── util/            # Utility classes
│   │   └── resources/
│   │       ├── application-example.yaml  # Template configuration
│   │       └── application.yaml          # Your local config (gitignored)
│   └── test/
├── .env.example                 # Environment variables template
├── .env                         # Your local env vars (gitignored)
├── compose.yaml                 # Docker Compose for MongoDB
└── pom.xml                      # Maven dependencies
```

##  API Endpoints

### Authentication

- `POST /api/v1/auth/register` - Register a new user
- `POST /api/v1/auth/login` - Login and receive JWT token
- `POST /api/v1/auth/logout` - Logout and invalidate token

### User Endpoints (Requires Authentication)

- `GET /api/v1/secured/user/**` - User read operations (requires `user:read`)
- `POST /api/v1/secured/user/**` - User create operations (requires `user:create`)
- `PUT /api/v1/secured/user/**` - User update operations (requires `user:update`)
- `DELETE /api/v1/secured/user/**` - User delete operations (requires `user:delete`)

### Admin Endpoints (Requires Admin Role)

- `GET /api/v1/secured/admin/**` - Admin read operations (requires `admin:read`)
- `POST /api/v1/secured/admin/**` - Admin create operations (requires `admin:create`)
- `PUT /api/v1/secured/admin/**` - Admin update operations (requires `admin:update`)
- `DELETE /api/v1/secured/admin/**` - Admin delete operations (requires `admin:delete`)

##  Security Features

- **JWT-based Authentication**: Secure token-based authentication with HttpOnly cookies
- **Role-based Access Control**: User and Admin roles with granular permissions
- **Password Encryption**: BCrypt password hashing
- **Environment Variables**: All sensitive data stored in environment variables
- **CSRF Protection**: Disabled for stateless JWT API (can be enabled if needed)
- **Stateless Sessions**: No server-side session storage

##  Configuration

### Production Deployment

For production deployment, ensure:

1.  All environment variables are properly set
2.  JWT secret is cryptographically secure (256+ bits)
3.  MongoDB credentials are strong and unique
4.  HTTPS is enabled (configure SSL/TLS)
5.  Database is properly secured and backed up
6.  Application logs don't contain sensitive information
DB Connection Issues


For issues and questions, please open an issue on GitHub.

---

**⚠️ Security Reminder**: Never commit files containing credentials, secrets, or API keys to version control. Always use environment variables or secure secret management solutions.
