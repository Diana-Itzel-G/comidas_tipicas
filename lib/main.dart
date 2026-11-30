import 'package:flutter/material.dart';
import 'screens/inicio_screen.dart';
import 'tema.dart';

void main() {
  runApp(const ComidasTipicasApp());
}

class ComidasTipicasApp extends StatelessWidget {
  const ComidasTipicasApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Comidas Típicas',
      debugShowCheckedModeBanner: false,
      theme: temaApp(),
      home: const InicioScreen(),
    );
  }
}
