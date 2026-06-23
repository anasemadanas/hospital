# API, DTO, validation, and pagination review

The API convention is `/api/{resource}`, camel-case JSON, `ApiResponse<T>`, and `PageResponse<T>`. Controllers should use plural nouns, `GET /{id}`, `POST`, `PUT /{id}`, and `DELETE /{id}` only where a lifecycle operation is supported. State transitions should be explicit action endpoints such as `/approve` or `/discharge`.

All list APIs should accept `page`, `size`, named filters, and stable sort fields. The server now caps `size` at 100. New DTOs should be records, request/response-specific, bean-validated, and never expose entities directly. Several legacy/generated operational endpoints have uneven CRUD/detail coverage; normalize these contract-by-contract rather than add client-side workarounds.
