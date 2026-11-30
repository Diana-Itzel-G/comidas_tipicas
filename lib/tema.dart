import 'package:flutter/material.dart';

/// Paleta de colores de la app, inspirada en la cocina mexicana:
/// rojo chile, naranja, mostaza, menta, crema y café.
class Colores {
  static const Color primario = Color(0xFFE0391F); // rojo chile
  static const Color primarioSuave = Color(0xFFDDEFE4); // menta clara
  static const Color naranja = Color(0xFFF27A1A);
  static const Color mostaza = Color(0xFFE8A90C);
  static const Color oliva = Color(0xFFA68C0A);
  static const Color menta = Color(0xFFA8D5BA);
  static const Color texto = Color(0xFF5A1E08); // cafe chocolate
  static const Color textoSuave = Color(0xFF8A6450);
  static const Color fondo = Color(0xFFFBF3EC); // crema
  static const Color borde = Color(0xFFEADBD0);
}

/// Tema general de la app.
ThemeData temaApp() {
  return ThemeData(
    useMaterial3: true,
    colorScheme: ColorScheme.fromSeed(
      seedColor: Colores.primario,
      primary: Colores.primario,
      secondary: Colores.naranja,
      tertiary: Colores.mostaza,
      surface: Colores.fondo,
    ),
    scaffoldBackgroundColor: Colores.fondo,
    appBarTheme: const AppBarTheme(
      backgroundColor: Colores.fondo,
      foregroundColor: Colores.texto,
      elevation: 0,
      scrolledUnderElevation: 0,
      centerTitle: false,
    ),
    progressIndicatorTheme: const ProgressIndicatorThemeData(
      color: Colores.naranja,
    ),
    textTheme: ThemeData.light().textTheme.apply(
          bodyColor: Colores.texto,
          displayColor: Colores.texto,
        ),
  );
}
