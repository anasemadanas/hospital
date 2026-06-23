import 'package:flutter_test/flutter_test.dart';
import 'package:clinic_app/shared/guards/permission_guard.dart';
import 'package:clinic_app/shared/models/user.dart';
void main(){group('RBAC guard',(){test('allows only granted permissions',(){const user=AppUser(id:1,name:'Doctor',permissions:{'PATIENT_VIEW'},roles:{'DOCTOR'});expect(canAccess(user,'PATIENT_VIEW'),isTrue);expect(canAccess(user,'PATIENT_DELETE'),isFalse);});});}
