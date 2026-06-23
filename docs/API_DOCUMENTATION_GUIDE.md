# API documentation guide

Swagger is served at `/swagger-ui.html`; OpenAPI JSON is `/v3/api-docs`. All application responses use `ApiResponse<T>` and paged lists use `PageResponse<T>`. Errors use an API code, safe message, request path, timestamp, and optional validation details.

Use plural `/api/{resource}` paths, stable named query filters, `page`/`size` pagination (maximum 100), and explicit action endpoints for state transitions. Refer to [API consistency review](reviews/API_AND_DTO_REVIEW.md).

Insurance claim lifecycle actions are `POST /api/insurance-claims/{id}/submit`, `/review`, `/approve`, `/reject`, and `/resubmit`; payments are recorded at `/payments`. Financial read models are available at `/api/revenue-cycle/transactions` and `/api/revenue-cycle/dashboard`.

Portal endpoints derive the patient or doctor from the authenticated account link; they never accept an ownership ID from the client. Patient resources are under `/api/patient-portal` (appointments, lab results, radiology reports, prescriptions, billing, notifications); clinician worklists are under `/api/doctor-portal`. A platform administrator provisions the authenticated identity link through `/api/portal-links`.
