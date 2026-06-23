import 'package:flutter/material.dart'; import 'package:flutter_test/flutter_test.dart'; import 'package:clinic_app/shared/widgets/app_states.dart';
void main(){testWidgets('empty state renders workflow title',(tester)async{await tester.pumpWidget(const MaterialApp(home:EmptyState(title:'No appointments')));expect(find.text('No appointments'),findsOneWidget);});}
