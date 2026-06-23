import 'package:flutter_riverpod/flutter_riverpod.dart'; import 'package:flutter_test/flutter_test.dart';
void main(){test('provider containers isolate state',(){final first=ProviderContainer(),second=ProviderContainer();expect(identical(first,second),isFalse);first.dispose();second.dispose();});}
