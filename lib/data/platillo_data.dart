import 'dart:convert';
import 'package:flutter/services.dart' show rootBundle;
import '../models/platillo.dart';

/// Carpeta data: se encarga solo de leer el archivo JSON de assets.
class PlatilloData {
  static const String _ruta = 'assets/platillos.json';

  // Se guarda la lista ya leida para no abrir el archivo en cada pantalla
  static List<Platillo>? _cache;

  /// Lee assets/platillos.json y lo convierte en una lista de Platillo.
  static Future<List<Platillo>> cargar() async {
    if (_cache != null) return _cache!;
    final texto = await rootBundle.loadString(_ruta);
    final lista = jsonDecode(texto) as List<dynamic>;
    _cache = lista
        .map((elemento) => Platillo.fromJson(elemento as Map<String, dynamic>))
        .toList();
    return _cache!;
  }
}
