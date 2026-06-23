import '../../shared/models/user.dart';
bool canAccess(AppUser? user,String? permission)=>permission==null||(user?.can(permission)??false);
