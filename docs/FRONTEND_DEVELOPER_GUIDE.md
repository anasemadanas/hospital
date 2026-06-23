# Frontend developer guide

From `frontend/hospital-web`, copy `.env.example` to `.env`, set `VITE_API_BASE_URL`, then run `npm install` and `npm run dev`. The API client owns access-token attachment and refresh-token retry.

Build module screens from shared state, table, modal, and form primitives. Put endpoint/permission/field capability in the module configuration, keep request payloads aligned with backend DTOs, and never expose a button without the matching backend permission.

Use `npm run test`, `npm run test:coverage`, `npm run lint`, `npm run format`, and `npm run build` before delivery.
