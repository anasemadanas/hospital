# Testing guide

Backend: `mvn test`; quality/reporting: `mvn verify -Pquality`. The repository includes representative JWT, RBAC, audit, SMS, controller, repository-contract, migration-contract, and optional Oracle integration samples.

Web: run `npm run test`, `npm run test:coverage`, `npm run lint`, `npm run format`, and `npm run build`. Flutter: run `flutter analyze` and `flutter test --coverage`.

CI executes these paths in `.github/workflows/quality.yml`. Oracle-backed integration tests are intentionally opt-in until a dedicated Oracle test environment/Testcontainers policy is approved.
