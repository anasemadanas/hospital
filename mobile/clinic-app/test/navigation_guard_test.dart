import 'package:flutter_test/flutter_test.dart'; import 'package:clinic_app/shared/guards/permission_guard.dart'; import 'package:clinic_app/shared/models/user.dart';
void main(){test('navigation guard denies a missing permission',(){const user=AppUser(id:2,name:'Clinic',permissions:{},roles:{'CLINIC'});expect(canAccess(user,'APPOINTMENT_VIEW'),isFalse);});}
