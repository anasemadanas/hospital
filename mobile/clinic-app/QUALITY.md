# Quality commands

- `flutter analyze`
- `flutter test --coverage`

The test suite includes widget-state, provider-container, API configuration, RBAC, and navigation-guard samples. Auth integration tests should use a test API base URL supplied through `--dart-define=API_BASE_URL=...` and never production credentials.
