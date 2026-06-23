# Architecture documentation

The backend is a modular monolith using Clean Architecture boundaries: `api` for HTTP, `application` for use cases/DTOs, `domain` for entities/rules/repository ports, and `infrastructure` for JPA, security, audit, SMS, and integration adapters. Flyway owns Oracle schema evolution.

React uses route/config-driven feature screens with Axios token refresh, TanStack Query, React Hook Form, and permission-aware controls. Flutter uses Dio, Riverpod, GoRouter, secure token storage, and permission-guarded clinical routes.

For scale-out constraints and planned hardening, see [Architecture review](reviews/ARCHITECTURE_REVIEW.md).
