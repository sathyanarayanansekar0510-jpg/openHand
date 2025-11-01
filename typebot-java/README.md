# Typebot Java - Spring Boot Conversion

This project is a Java/Spring Boot conversion of the [Typebot](https://github.com/baptisteArno/typebot.io) chatbot platform, originally built with Node.js, Next.js, and TypeScript.

## Project Overview

Typebot is a powerful chatbot builder that allows users to create conversational flows with a visual interface. This Java conversion maintains the same core functionality while leveraging the Spring Boot ecosystem for enterprise-grade scalability and maintainability.

## Architecture

### Original Stack (Node.js)
- **Frontend**: Next.js (React) with TypeScript
- **Backend**: tRPC API with Express.js
- **Database**: PostgreSQL with Prisma ORM
- **Authentication**: NextAuth.js
- **Real-time**: WebSockets
- **File Storage**: S3-compatible storage

### Converted Stack (Java)
- **Backend**: Spring Boot 3.2.0 with Java 21
- **Database**: PostgreSQL with Spring Data JPA/Hibernate
- **Authentication**: Spring Security with JWT
- **Real-time**: Spring WebSocket (STOMP)
- **File Storage**: Spring Cloud AWS or local storage
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Testing**: JUnit 5 with Testcontainers
- **Build Tool**: Maven

## Technology Stack

### Core Dependencies
- **Spring Boot 3.2.0** - Main framework
- **Spring Data JPA** - Database abstraction layer
- **Spring Security** - Authentication and authorization
- **Spring WebSocket** - Real-time communication
- **PostgreSQL** - Primary database
- **Redis** - Caching and session storage
- **Flyway** - Database migrations

### Integration Dependencies
- **Stripe Java** - Payment processing
- **JWT (jjwt)** - JSON Web Token handling
- **Google APIs** - Google Sheets integration
- **OpenCSV** - CSV file processing
- **OkHttp** - HTTP client for external APIs
- **SpringDoc OpenAPI** - API documentation

### Development & Testing
- **Spring Boot DevTools** - Development utilities
- **JUnit 5** - Unit testing framework
- **Testcontainers** - Integration testing with Docker
- **H2 Database** - In-memory database for testing
- **JaCoCo** - Code coverage analysis

## Project Structure

```
typebot-java/
├── src/
│   ├── main/
│   │   ├── java/com/typebot/
│   │   │   ├── controller/          # REST API controllers
│   │   │   ├── service/             # Business logic services
│   │   │   ├── repository/          # Data access layer
│   │   │   ├── model/               # JPA entities
│   │   │   │   ├── enums/           # Enumerations
│   │   │   │   ├── User.java        # User entity
│   │   │   │   ├── Workspace.java   # Workspace entity
│   │   │   │   ├── Typebot.java     # Typebot entity
│   │   │   │   └── ...              # Other entities
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── config/              # Configuration classes
│   │   │   ├── security/            # Security configuration
│   │   │   ├── util/                # Utility classes
│   │   │   └── TypebotApplication.java
│   │   └── resources/
│   │       ├── application.yml      # Main configuration
│   │       ├── application-dev.yml  # Development config
│   │       ├── application-prod.yml # Production config
│   │       ├── application-test.yml # Test config
│   │       └── db/migration/        # Flyway migrations
│   └── test/
│       └── java/                    # Test classes
├── pom.xml                          # Maven configuration
└── README.md
```

## Database Schema

The project includes comprehensive JPA entities that map to the original Prisma schema:

### Core Entities
- **User** - User accounts with authentication and preferences
- **Workspace** - Multi-tenant workspaces with billing and settings
- **Typebot** - Chatbot definitions with flows, variables, and settings
- **PublicTypebot** - Published versions of typebots
- **Result** - Chat session results and analytics

### Supporting Entities
- **Account** - OAuth provider accounts
- **Session** - User sessions
- **ApiToken** - API authentication tokens
- **Credentials** - Encrypted integration credentials
- **DashboardFolder** - Organizational folders
- **Invitation** - Collaboration invitations
- **Webhook** - Webhook configurations
- **BannedIp** - IP blocking for security

## Configuration

### Environment Variables

The application supports configuration through environment variables:

```bash
# Database
DATABASE_URL=jdbc:postgresql://localhost:5432/typebot
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=typebot

# Security
JWT_SECRET=your-jwt-secret-key
ENCRYPTION_SECRET=your-encryption-key

# External Services
STRIPE_SECRET_KEY=sk_test_...
OPENAI_API_KEY=sk-...
GOOGLE_CLIENT_ID=your-google-client-id
GOOGLE_CLIENT_SECRET=your-google-client-secret

# Storage
STORAGE_TYPE=local # or s3, gcs
S3_BUCKET=your-bucket
S3_REGION=us-east-1
S3_ACCESS_KEY=your-access-key
S3_SECRET_KEY=your-secret-key

# Features
BILLING_ENABLED=false
ANALYTICS_ENABLED=true
WHATSAPP_ENABLED=false

# Limits
MAX_TYPEBOTS_PER_WORKSPACE=100
MAX_RESULTS_PER_TYPEBOT=10000
RATE_LIMIT_RPM=60
```

### Profiles

The application supports multiple profiles:

- **dev** - Development environment with debug logging
- **test** - Testing environment with H2 in-memory database
- **prod** - Production environment with optimized settings

## Getting Started

### Prerequisites

- Java 21 or later
- Maven 3.6+
- PostgreSQL 12+
- Redis 6+ (optional, for caching)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd typebot-java
   ```

2. **Set up the database**
   ```bash
   createdb typebot
   ```

3. **Configure environment variables**
   ```bash
   cp .env.example .env
   # Edit .env with your configuration
   ```

4. **Build the project**
   ```bash
   mvn clean install
   ```

5. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080` by default.

### API Documentation

Once the application is running, you can access the API documentation at:
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api-docs`

## Development Status

### ✅ Completed
- [x] Project structure and Maven configuration
- [x] Dependency mapping from Node.js to Java
- [x] Complete JPA entity model (20+ entities)
- [x] Application configuration with profiles
- [x] Database schema mapping
- [x] Build system with Java 21 support

### 🚧 In Progress
- [ ] REST API controllers
- [ ] Service layer implementation
- [ ] Repository layer with Spring Data JPA
- [ ] Spring Security configuration
- [ ] Authentication and authorization
- [ ] Integration with external services

### 📋 Planned
- [ ] WebSocket implementation for real-time features
- [ ] File upload and storage handling
- [ ] Email service integration
- [ ] Comprehensive test suite
- [ ] Docker containerization
- [ ] CI/CD pipeline
- [ ] Performance optimization
- [ ] Monitoring and observability

## Key Differences from Node.js Version

### Architecture Changes
1. **Monolithic vs Microservices**: Converted from separate Next.js apps to a single Spring Boot application
2. **Type Safety**: Leveraged Java's strong typing system instead of TypeScript
3. **Database Access**: Replaced Prisma ORM with Spring Data JPA/Hibernate
4. **API Design**: Converted tRPC to RESTful APIs with OpenAPI documentation

### Technology Substitutions
- **tRPC** → **Spring Web MVC** (REST APIs)
- **NextAuth.js** → **Spring Security** (Authentication)
- **Prisma** → **Spring Data JPA** (ORM)
- **Zod** → **Bean Validation** (Input validation)
- **React Query** → **Frontend integration** (API client)

### Benefits of Java Conversion
1. **Enterprise Readiness**: Better suited for enterprise environments
2. **Performance**: JVM optimizations and mature ecosystem
3. **Scalability**: Built-in support for clustering and load balancing
4. **Monitoring**: Rich ecosystem of monitoring and observability tools
5. **Security**: Mature security frameworks and practices
6. **Team Skills**: Leverages existing Java expertise in organizations

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## Testing

```bash
# Run unit tests
mvn test

# Run integration tests
mvn verify

# Generate coverage report
mvn jacoco:report
```

## Building for Production

```bash
# Create production build
mvn clean package -Pprod

# Run with production profile
java -jar target/typebot-java-3.12.0.jar --spring.profiles.active=prod
```

## License

This project maintains the same license as the original Typebot project.

## Acknowledgments

- Original Typebot project by [Baptiste Arnaud](https://github.com/baptisteArno)
- Spring Boot team for the excellent framework
- All contributors to the Java ecosystem

---

**Note**: This is a conversion project that aims to maintain feature parity with the original Node.js version while leveraging the benefits of the Java/Spring ecosystem. The conversion is ongoing, and contributions are welcome!