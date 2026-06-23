# Backend developer guide

Run from `backend/hospital-api` with Java 21 and Oracle configuration: `mvn spring-boot:run`. Use `application-dev.yml` for development and `application-prod.yml` only with required environment variables.

Add a module through request/response DTOs, a transactional application service, domain entities/ports, JPA adapter, and RBAC-protected controller. Return `ApiResponse<T>` and `PageResponse<T>`; validate requests with Jakarta Bean Validation. Use `BusinessException` for client-correctable business rules and publish audit events for security-relevant mutations.

Run `mvn test` and `mvn verify -Pquality` before review.
