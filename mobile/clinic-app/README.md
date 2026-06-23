# Clinic App

Flutter doctor/clinic application. Supply the backend with `--dart-define=API_BASE_URL=https://your-host/api`; no API address is hardcoded.

Run `flutter pub get` and `flutter run --dart-define=API_BASE_URL=...`. The app includes Dio refresh-token handling, Riverpod auth state, GoRouter guards, and API-backed clinical workflow foundations.

Run `flutter analyze` and `flutter test --coverage` before review. See the repository [Flutter developer guide](../../docs/FLUTTER_DEVELOPER_GUIDE.md) and [testing guide](../../docs/TESTING_GUIDE.md).
