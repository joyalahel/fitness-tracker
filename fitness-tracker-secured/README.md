# Fitness Tracker Application

A Spring Boot application for tracking fitness activities with JWT-based authentication and MongoDB database.

## 🔒 Security Notice

This application has been configured with security best practices. **All sensitive credentials must be provided via environment variables.** No hardcoded credentials are included in this repository.

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker and Docker Compose (for MongoDB)
- MongoDB (or use the provided Docker Compose setup)

## 🚀 Quick Start

### 1. Clone the Repository

```bash
git clone <your-repository-url>
cd fitness-tracker
```

### 2. Set Up Environment Variables

#### For Local Development

Create a file `src/main/resources/application.yaml` based on the example:

```bash
cp src/main/resources/application-example.yaml src/main/resources/application.yaml
```

Edit `application.yaml` and replace the placeholders with your actual values:

```yaml
spring:
  data:
    mongodb:
      authentication-database: admin
      username: your_mongodb_username
      password: your_secure_password
      database: fitness-tracker
      port: 27017
      host: localhost

jwt:
  secret: your_generated_jwt_secret_here
  cookie:
    name: subproblem
    expirationDate: 86400000
```

#### Generate a Secure JWT Secret

Use OpenSSL to generate a cryptographically secure JWT secret:

```bash
openssl rand -base64 64
```

Copy the output and use it as your `JWT_SECRET` value.

### 3. Set Up Docker Environment

Create a `.env` file in the project root:

```bash
cp .env.example .env
```

Edit `.env` and set your MongoDB credentials:

```env
MONGO_INITDB_DATABASE=fitness-tracker
MONGO_INITDB_ROOT_USERNAME=admin
MONGO_INITDB_ROOT_PASSWORD=your_secure_password

MONGODB_USERNAME=admin
MONGODB_PASSWORD=your_secure_password
MONGODB_DATABASE=fitness-tracker
MONGODB_HOST=localhost
MONGODB_PORT=27017

JWT_SECRET=your_generated_jwt_secret_here
JWT_COOKIE_NAME=subproblem
JWT_EXPIRATION=86400000
```

### 4. Start MongoDB with Docker Compose

```bash
docker-compose -f compose.yaml up -d
```

### 5. Build and Run the Application

```bash
./mvnw clean install
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## 📁 Project Structure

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

## 🔐 API Endpoints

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

## 🛡️ Security Features

- **JWT-based Authentication**: Secure token-based authentication with HttpOnly cookies
- **Role-based Access Control**: User and Admin roles with granular permissions
- **Password Encryption**: BCrypt password hashing
- **Environment Variables**: All sensitive data stored in environment variables
- **CSRF Protection**: Disabled for stateless JWT API (can be enabled if needed)
- **Stateless Sessions**: No server-side session storage

## 🔧 Configuration

### Application Properties

The application uses Spring Boot's externalized configuration. You can override properties using:

1. **application.yaml** (local development)
2. **Environment variables** (production)
3. **Command-line arguments**

### Environment Variables Reference

| Variable | Description | Example |
|----------|-------------|---------|
| `MONGODB_USERNAME` | MongoDB username | `admin` |
| `MONGODB_PASSWORD` | MongoDB password | `securepass123` |
| `MONGODB_DATABASE` | Database name | `fitness-tracker` |
| `MONGODB_HOST` | MongoDB host | `localhost` |
| `MONGODB_PORT` | MongoDB port | `27017` |
| `JWT_SECRET` | JWT signing secret (base64, 256+ bits) | `generated_secret` |
| `JWT_COOKIE_NAME` | JWT cookie name | `subproblem` |
| `JWT_EXPIRATION` | Token expiration in milliseconds | `86400000` (24h) |

## 🧪 Testing

Run the test suite:

```bash
./mvnw test
```

## 📦 Building for Production

### Create JAR file

```bash
./mvnw clean package
```

The JAR file will be created in `target/fitness-tracker-0.0.1-SNAPSHOT.jar`

### Run the JAR

```bash
java -jar target/fitness-tracker-0.0.1-SNAPSHOT.jar
```

### Production Deployment

For production deployment, ensure:

1. ✅ All environment variables are properly set
2. ✅ JWT secret is cryptographically secure (256+ bits)
3. ✅ MongoDB credentials are strong and unique
4. ✅ HTTPS is enabled (configure SSL/TLS)
5. ✅ Database is properly secured and backed up
6. ✅ Application logs don't contain sensitive information

## 🚫 What NOT to Commit

The following files are automatically excluded by `.gitignore`:

- `application.yaml` (contains credentials)
- `.env` (contains environment variables)
- `target/` (build artifacts)
- IDE-specific files (`.idea`, `.vscode`, etc.)

**Always verify before committing:**

```bash
git status
```

## 🐛 Troubleshooting

### MongoDB Connection Issues

1. Verify MongoDB is running: `docker ps`
2. Check connection string in `application.yaml`
3. Ensure credentials match between `.env` and `application.yaml`

### JWT Token Issues

1. Verify JWT secret is properly set
2. Check token expiration time
3. Ensure cookies are enabled in your client

### Build Failures

1. Clean and rebuild: `./mvnw clean install`
2. Verify Java version: `java -version` (should be 17+)
3. Check Maven version: `./mvnw -version`

## 📄 License

[Add your license here]

## 👥 Contributors

[Add contributors here]

## 📞 Support

For issues and questions, please open an issue on GitHub.

---

**⚠️ Security Reminder**: Never commit files containing credentials, secrets, or API keys to version control. Always use environment variables or secure secret management solutions.
