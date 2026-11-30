import 'package:flutter/material.dart';
import '../data/platillo_data.dart';
import '../models/platillo.dart';
import '../services/platillo_service.dart';
import '../tema.dart';
import '../widgets/boton_principal.dart';
import '../widgets/chip_categoria.dart';
import '../widgets/encabezado_seccion.dart';
import '../widgets/estado_vacio.dart';
import '../widgets/etiqueta_origen.dart';
import '../widgets/imagen_platillo.dart';
import '../widgets/tarjeta_platillo.dart';
import 'catalogo_screen.dart';
import 'detalle_platillo.dart';
import 'regiones_screen.dart';

/// Pantalla 1: inicio con platillo destacado, categorias y seleccion.
class InicioScreen extends StatefulWidget {
  const InicioScreen({super.key});

  @override
  State<InicioScreen> createState() => _InicioScreenState();
}

class _InicioScreenState extends State<InicioScreen> {
  // El Future se crea una sola vez para no leer el JSON en cada rebuild
  late final Future<List<Platillo>> _futuro;

  @override
  void initState() {
    super.initState();
    _futuro = PlatilloData.cargar();
  }

  void _irA(Widget pantalla) {
    Navigator.push(context, MaterialPageRoute(builder: (context) => pantalla));
  }

  // Banner grande con el platillo destacado
  Widget _banner(Platillo platillo) {
    return Padding(
      padding: const EdgeInsets.fromLTRB(20, 8, 20, 0),
      child: GestureDetector(
        onTap: () => DetallePlatilloScreen.abrir(context, platillo),
        child: ClipRRect(
          borderRadius: BorderRadius.circular(22),
          child: SizedBox(
            height: 210,
            child: Stack(
              fit: StackFit.expand,
              children: [
                ImagenPlatillo(url: platillo.imagen, radio: 0),
                const DecoratedBox(
                  decoration: BoxDecoration(
                    gradient: LinearGradient(
                      begin: Alignment.topCenter,
                      end: Alignment.bottomCenter,
                      colors: [Color(0x00000000), Color(0xDD5A1E08)],
                      stops: [0.4, 1],
                    ),
                  ),
                ),
                Positioned(
                  left: 16,
                  right: 16,
                  bottom: 16,
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    mainAxisSize: MainAxisSize.min,
                    children: [
                      const Text(
                        'PLATILLO DESTACADO',
                        style: TextStyle(
                          color: Colores.mostaza,
                          fontSize: 11,
                          letterSpacing: 1.4,
                          fontWeight: FontWeight.w700,
                        ),
                      ),
                      const SizedBox(height: 4),
                      Text(
                        platillo.nombre,
                        style: const TextStyle(
                          color: Colors.white,
                          fontSize: 22,
                          fontWeight: FontWeight.w700,
                        ),
                      ),
                      const SizedBox(height: 4),
                      EtiquetaOrigen(origen: platillo.estado, color: Colors.white),
                    ],
                  ),
                ),
              ],
            ),
          ),
        ),
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text(
              'Comidas Típicas',
              style: TextStyle(fontWeight: FontWeight.w700, fontSize: 22),
            ),
            Text(
              'Sabores de México',
              style: TextStyle(fontSize: 13, color: Colores.textoSuave),
            ),
          ],
        ),
        actions: [
          IconButton(
            tooltip: 'Regiones',
            icon: const Icon(Icons.map_outlined),
            onPressed: () => _irA(const RegionesScreen()),
          ),
        ],
      ),
      body: FutureBuilder<List<Platillo>>(
        future: _futuro,
        builder: (context, snapshot) {
          if (snapshot.connectionState == ConnectionState.waiting) {
            return const Center(child: CircularProgressIndicator());
          }
          if (snapshot.hasError || !snapshot.hasData || snapshot.data!.isEmpty) {
            return const EstadoVacio(
              icono: Icons.error_outline_rounded,
              titulo: 'No pudimos cargar los platillos',
              mensaje: 'Intenta de nuevo más tarde.',
            );
          }

          final platillos = snapshot.data!;
          final destacado = PlatilloService.destacado(platillos);
          final categorias = PlatilloService.categorias(platillos);
          final seleccion =
              platillos.where((p) => p.id != destacado.id).toList();

          return ListView(
            padding: const EdgeInsets.only(bottom: 32),
            children: [
              _banner(destacado),
              const EncabezadoSeccion(
                icono: Icons.category_rounded,
                titulo: 'Categorías',
                subtitulo: 'Elige qué se te antoja',
              ),
              SizedBox(
                height: 48,
                child: ListView.separated(
                  scrollDirection: Axis.horizontal,
                  padding: const EdgeInsets.symmetric(horizontal: 20),
                  itemCount: categorias.length,
                  separatorBuilder: (context, indice) => const SizedBox(width: 8),
                  itemBuilder: (context, indice) {
                    final categoria = categorias[indice];
                    return ChipCategoria(
                      texto: categoria,
                      onTap: () => _irA(
                        CatalogoScreen(categoriaInicial: categoria),
                      ),
                    );
                  },
                ),
              ),
              const EncabezadoSeccion(
                icono: Icons.restaurant_menu_rounded,
                titulo: 'Nuestra selección',
                subtitulo: 'Platillos de todo el país',
              ),
              // Cuadricula de 2 en 2; shrinkWrap porque ya esta dentro de un ListView
              GridView.builder(
                shrinkWrap: true,
                physics: const NeverScrollableScrollPhysics(),
                padding: const EdgeInsets.symmetric(horizontal: 20),
                gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
                  crossAxisCount: 2,
                  mainAxisSpacing: 14,
                  crossAxisSpacing: 14,
                  childAspectRatio: 0.72,
                ),
                itemCount: seleccion.length,
                itemBuilder: (context, indice) {
                  final platillo = seleccion[indice];
                  return TarjetaPlatillo(
                    platillo: platillo,
                    onTap: () => DetallePlatilloScreen.abrir(context, platillo),
                  );
                },
              ),
              Padding(
                padding: const EdgeInsets.fromLTRB(20, 28, 20, 0),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.stretch,
                  children: [
                    BotonPrincipal(
                      texto: 'Ver catálogo completo',
                      icono: Icons.grid_view_rounded,
                      onPressed: () => _irA(const CatalogoScreen()),
                    ),
                    const SizedBox(height: 12),
                    BotonPrincipal(
                      texto: 'Explorar por regiones',
                      icono: Icons.map_outlined,
                      relleno: false,
                      onPressed: () => _irA(const RegionesScreen()),
                    ),
                  ],
                ),
              ),
            ],
          );
        },
      ),
    );
  }
}