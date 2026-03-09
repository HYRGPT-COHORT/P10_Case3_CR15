# Flight Reservation System

Spring MVC web application for flight search, booking, cancellation, and ticket viewing.

## Stack
- Java 17
- Spring MVC 5 + Spring JDBC
- Hibernate Validator (JSR-380)
- JSP/JSTL
- Maven (WAR packaging)
- MySQL Connector/J

## Project Name and Context Root
- Maven artifact: `FlightReservationSystem`
- WAR output: `target/FlightReservationSystem.war`
- Eclipse/WTP context root: `/FlightReservationSystem`

## Package Overview
- `com.deloitte.skyx.config`: Web MVC, datasource, view resolver, interceptor wiring
- `com.deloitte.skyx.controller`: User/admin authentication and booking controllers
- `com.deloitte.skyx.dao` + `com.deloitte.skyx.dao.impl`: Data access contracts and JDBC implementations
- `com.deloitte.skyx.service` + `com.deloitte.skyx.service.impl`: Business contracts and implementations
- `com.deloitte.skyx.dto`: Form/request/response DTOs
- `com.deloitte.skyx.model`: Domain models (`Flight`, `Booking`, `Ticket`, etc.)
- `com.deloitte.skyx.exception`: Exception types and global exception handler
- `com.deloitte.skyx.interceptor`: Route protection for user/admin sessions

## Build, Test, Run
```bash
mvn clean test
mvn clean package
```

Deploy `target/FlightReservationSystem.war` to Tomcat 9 and open:
- `http://localhost:8080/FlightReservationSystem/home`

## Validation and UI Notes
- Field-level validation errors in login and signup now use compact styling for consistent readability.
- Session-level success/error banners remain prominent.

## Additional Documentation
- Full project documentation: `PROJECT_DOCUMENTATION.md`
- Manual flow script: `USER_FLOW_TEST_SCRIPT.md`
