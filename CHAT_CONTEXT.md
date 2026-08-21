# URL Shortener Project - Context & Progress

## Project Overview
Building a URL Shortener + Analytics Microservices application using Java and Spring Boot. 
The architecture includes an API Gateway, Auth Service, Shortener Service, and Analytics Service communicating via Kafka.

## Current Progress (Phase 1: Shortener Service)
We are currently building out the core **Shortener Service** using Spring Boot, Spring Data JPA, and PostgreSQL.

### 1. Base62 Encoder (`Base62Encoder.java`)
- **Location:** `com.urlshortner.shortner_service.service`
- **Purpose:** Converts a Base-10 database auto-incremented ID (e.g., `1000`) into a short Base-62 string (e.g., `aB3`).
- **Status:** ✅ Completed

### 2. Entity (`UrlMapping.java`)
- **Location:** `com.urlshortner.shortner_service.entity`
- **Purpose:** The database schema blueprint. Represents the `url_mappings` table.
- **Key Features:** Uses `@GeneratedValue(strategy = GenerationType.IDENTITY)` to auto-increment the ID, which we feed into our Base62 Encoder.
- **Status:** ✅ Completed

### 3. Repository (`UrlMappingRepository.java`)
- **Location:** `com.urlshortner.shortner_service.repository`
- **Purpose:** The interface that talks to the database. Extends `JpaRepository`.
- **Key Features:** Added the magic `findByShortCode(String shortCode)` method to automatically query URLs by their short code.
- **Status:** ✅ Completed

### 4. Service (`UrlShortnerService.java`)
- **Location:** `com.urlshortner.shortner_service.service`
- **Purpose:** The core business logic. 
- **Workflow:** 
  1. Save the long URL with a temporary short code to get the database ID.
  2. Encode the ID using `Base62Encoder`.
  3. Update the database record with the real short code.
- **Status:** 🚧 In Progress

## Next Steps
1. Finish the `UrlShortnerService.java` implementation.
2. Create `UrlController.java` to expose the REST API endpoints (`POST /api/urls` and `GET /{shortCode}`).
3. Connect the application to a PostgreSQL database (updating `application.properties` and `pom.xml`).
