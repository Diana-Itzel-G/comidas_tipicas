import 'package:flutter/material.dart';
import '../tema.dart';

/// Muestra el origen de un platillo (estado o region), con un icono de ubicacion.
class EtiquetaOrigen extends StatelessWidget {
  final String origen;
  final double tamano;
  // Color del texto; sobre fotos oscuras conviene usar blanco
  final Color color;

  const EtiquetaOrigen({
    super.key,
    required this.origen,
    this.tamano = 13,
    this.color = Colores.textoSuave,
  });

  @override
  Widget build(BuildContext context) {
    final esClaro = color == Colors.white;
    return Row(
      mainAxisSize: MainAxisSize.min,
      children: [
        Icon(
          Icons.location_on_outlined,
          size: tamano + 2,
          color: esClaro ? Colores.mostaza : Colores.primario,
        ),
        const SizedBox(width: 2),
        Text(
          origen,
          style: TextStyle(fontSize: tamano, color: color),
        ),
      ],
    );
  }
}
