# Flutter developer guide

From `mobile/clinic-app`, run `flutter pub get`, then `flutter run --dart-define=API_BASE_URL=https://host/api`. The app uses Dio refresh-token handling, secure storage, Riverpod auth state, and GoRouter guards.

New workflows should use API-backed repositories/providers rather than mock clinical data, include loading/error/empty states, and check the matching permission before rendering or navigating to privileged actions. Run `flutter analyze` and `flutter test --coverage`.
