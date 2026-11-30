import 'dart:convert';
import 'package:flutter/services.dart' show rootBundle;
import 'package:flutter_test/flutter_test.dart';

import 'package:comidas_tipicas/models/platillo.dart';
import 'package:comidas_tipicas/services/platillo_service.dart';

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();

  late List<Platillo> platillos;

  setUpAll(() async {
    final texto = await rootBundle.loadString('assets/platillos.json');
    platillos = (jsonDecode(texto) as List)
        .map((e) => Platillo.fromJson(e as Map<String, dynamic>))
        .toList();
  });

  test('El JSON se convierte en platillos', () {
    expect(platillos, isNotEmpty);
    expect(platillos.every((p) => p.pasos.isNotEmpty), isTrue);
  });

  test('Hay un platillo destacado', () {
    expect(PlatilloService.destacado(platillos).destacado, isTrue);
  });

  test('La busqueda filtra por estado y categoria', () {
    final oaxaca = PlatilloService.buscar(platillos, texto: 'oaxaca');
    expect(oaxaca.every((p) =>
        p.nombre.toLowerCase().contains('oaxaca') ||
        p.estado.toLowerCase().contains('oaxaca') ||
        p.ingredientes.any((i) => i.toLowerCase().contains('oaxaca'))), isTrue);

    final bebidas = PlatilloService.buscar(platillos, categoria: 'Bebidas');
    expect(bebidas.every((p) => p.categoria == 'Bebidas'), isTrue);
  });
}
