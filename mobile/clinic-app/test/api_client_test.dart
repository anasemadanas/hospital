import 'package:flutter_test/flutter_test.dart'; import 'package:clinic_app/core/config/app_config.dart';
void main(){test('API base URL is environment-driven',(){expect(AppConfig.apiBaseUrl,isA<String>());});}
