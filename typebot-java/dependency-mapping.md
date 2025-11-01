# Typebot Node.js to Java Dependency Mapping

## Core Framework Dependencies

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| next | spring-boot-starter-web | Web framework |
| @trpc/server | spring-boot-starter-web | API framework (REST instead of tRPC) |
| prisma | spring-boot-starter-data-jpa | Database ORM |
| next-auth | spring-boot-starter-security | Authentication |
| zod | hibernate-validator | Validation |
| typescript | Java (native) | Type safety |

## Database & ORM

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| @prisma/client | spring-boot-starter-data-jpa | Database client |
| postgresql | postgresql | PostgreSQL driver |
| mysql2 | mysql-connector-java | MySQL driver |

## Authentication & Security

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| next-auth | spring-boot-starter-security | Authentication framework |
| jsonwebtoken | jjwt-api, jjwt-impl, jjwt-jackson | JWT handling |
| bcrypt | spring-security-crypto | Password hashing |
| @auth/core | spring-security-core | Core security |

## HTTP & API

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| axios | spring-boot-starter-webflux (WebClient) | HTTP client |
| cors | spring-boot-starter-web (CORS config) | CORS handling |
| ky | okhttp3 | HTTP client alternative |

## Validation & Serialization

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| zod | hibernate-validator | Schema validation |
| superjson | jackson-databind | JSON serialization |
| papaparse | opencsv | CSV parsing |

## External Integrations

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| stripe | stripe-java | Payment processing |
| openai | openai-java | AI integration |
| nodemailer | spring-boot-starter-mail | Email sending |
| google-auth-library | google-auth-library-java | Google authentication |
| google-spreadsheet | google-sheets-api | Google Sheets integration |

## Utilities

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| nanoid | Java UUID or custom ID generator | ID generation |
| date-fns | java.time.* | Date manipulation |
| lodash | Apache Commons Lang | Utility functions |
| ioredis | spring-boot-starter-data-redis | Redis client |

## Testing

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| vitest | junit-jupiter | Unit testing |
| @playwright/test | selenium-java | E2E testing |
| @types/* | Not needed | Type definitions |

## Build & Development

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| turbo | Maven multi-module | Monorepo build |
| typescript | Java compiler | Compilation |
| @biomejs/biome | spotless-maven-plugin | Code formatting |
| dotenv | spring-boot-configuration-processor | Environment variables |

## Frontend (if keeping React)

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| react | Serve static files or Thymeleaf | Frontend framework |
| @tanstack/react-query | Built into frontend | State management |
| framer-motion | CSS animations | Animations |
| tailwindcss | CSS framework | Styling |

## Specific Typebot Dependencies

| Node.js Package | Java/Maven Equivalent | Purpose |
|----------------|----------------------|---------|
| @paralleldrive/cuid2 | Custom ID generator | Unique ID generation |
| canvas-confetti | Frontend library | UI effects |
| tinycolor2 | Java Color utilities | Color manipulation |
| @dnd-kit/* | Frontend drag-and-drop | UI interactions |