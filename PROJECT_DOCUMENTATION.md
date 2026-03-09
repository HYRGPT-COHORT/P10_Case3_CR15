# Flight Reservation System - Project Documentation

## 1. Purpose
Flight Reservation System is a Spring MVC web application that supports:
- user/admin authentication,
- flight search,
- booking creation with passenger details,
- ticket generation,
- booking cancellation with seat release,
- role-based route protection.

## 2. High-Level Architecture
Layered architecture:
- Controller layer (`controller`): handles HTTP requests and view models.
- Service layer (`service`, `service.impl`): business rules and flow orchestration.
- DAO layer (`dao`, `dao.impl`): JDBC persistence operations.
- View layer (`src/main/webapp/WEB-INF/views`): JSP pages.
- Cross-cutting (`config`, `interceptor`, `exception`): web config, auth interceptors, exception handling.

## 3. Technology Choices
- Java 17
- Spring MVC + Spring JDBC
- Hibernate Validator
- JSP/JSTL
- MySQL
- Maven WAR packaging

## 4. Module Summary
- `config`: `AppConfig`, `WebAppInitializer`
- `controller`: auth, admin, dashboard, booking endpoints
- `service`: `AuthService`, `FlightService`
- `dao`: user/flight/booking/ticket contracts and JDBC implementations
- `dto`: request and response DTOs
- `model`: core entities
- `exception`: custom exceptions + `GlobalExceptionHandler`
- `interceptor`: `AdminAuthInterceptor`, `UserAuthInterceptor`

## 5. Request Flow
1. Request reaches DispatcherServlet.
2. Interceptors validate session and role where required.
3. Controller validates form DTOs (`@Valid` + `BindingResult`).
4. Service applies business rules.
5. DAO executes SQL via `JdbcTemplate`.
6. Controller returns JSP view name or redirect.

## 6. Authentication and Authorization
- Signup endpoint creates users with encoded password (BCrypt).
- Login validates role, email, and password hash.
- Session stores role/email/userId.
- Interceptors guard `/admin/**` and protected `/user/**` routes.

## 7. Booking Lifecycle
1. Search flights by source/destination.
2. Validate availability and journey date.
3. Create booking and decrement seats.
4. Save passenger details and create tickets.
5. View bookings/tickets.
6. Cancel confirmed booking and release seats back to flight.

## 8. Error Handling
`GlobalExceptionHandler` centralizes common exceptions and maps them to user-facing error messages/pages.

## 9. Build and Deployment
Commands:
```bash
mvn clean test
mvn clean package
```
WAR:
- `target/FlightReservationSystem.war`

Tomcat context root:
- `/FlightReservationSystem`

## 10. Main Endpoints (Representative)
- `/home`
- `/user/signup` (GET/POST)
- `/user/login` (GET/POST)
- `/user/logout` (GET)
- `/user/dashboard`
- `/user/bookings`
- `/user/flight/booking`
- `/admin/dashboard`

## 11. Testing
Current unit tests validate key controller and service behavior in:
- `AuthControllerTest`
- `AuthServiceImplTest`
- `FlightServiceImplTest`

## 12. Operational Notes
- DB connection properties are externalized in `src/main/resources/query.properties`.
- Keep credentials and environment-specific values out of source control where possible.
- Re-run `mvn clean package` after project-name changes so generated artifacts align with updated naming.
