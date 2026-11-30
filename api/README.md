# Comidas Típicas API

API REST con CRUD completo para la app **Comidas Típicas** (Flutter).

Spring Boot 4.1.1 · Java 21

Está conectada a la base de datos MySQL **comidas_tipicas** (tablas `platillos`, `ingredientes` y `pasos`) con Spring Data JPA. Los cambios que hagas con POST, PUT o DELETE se guardan en la base.

## Requisitos

- MySQL 8 corriendo en `localhost:3306`.
- La base creada con el script `comidas_tipicas_mysql.sql`, con `id INT NOT NULL AUTO_INCREMENT` en la tabla `platillos`.

## Ejecutar

Desde la raíz del repositorio, en PowerShell. Cambia `tu_contraseña` por la contraseña de tu usuario `root` de MySQL. Si usas otro usuario, define también `$env:DB_USER`.

```powershell
cd api
$env:DB_PASSWORD = "tu_contraseña"
.\mvnw.cmd spring-boot:run
```

La API queda en **http://localhost:8081**. Usa el puerto 8081 para no chocar con otras APIs en el 8080.

## Endpoints

| Método | Ruta | Respuesta |
| --- | --- | --- |
| GET | `/` | Mensaje de bienvenida |
| GET | `/api/platillos` | Todos los platillos (200) |
| GET | `/api/platillos/{id}` | Un platillo (200) o 404 |
| GET | `/api/platillos/estado/{estado}` | Platillos de un estado (200) |
| GET | `/api/platillos/categoria/{categoria}` | Platillos de una categoría (200) |
| GET | `/api/platillos/destacados` | Platillos destacados (200) |
| POST | `/api/platillos` | Crea un platillo (201) o 400 si faltan datos |
| PUT | `/api/platillos/{id}` | Actualiza un platillo (200), 404 si no existe o 400 si faltan datos |
| DELETE | `/api/platillos/{id}` | Elimina un platillo (204) o 404 |

## Cuerpo para POST y PUT

Son obligatorios: `nombre`, `estado`, `region`, `categoria`, `imagen`, `descripcion` y `tiempo`. Los campos `destacado`, `ingredientes` y `pasos` son opcionales.

```json
{
  "nombre": "Pozole Rojo",
  "estado": "Guerrero",
  "region": "Sur",
  "categoria": "Sopas",
  "imagen": "assets/imagenes/pozole-rojo.jpg",
  "descripcion": "Caldo de maíz cacahuazintle con carne de cerdo y chile guajillo.",
  "tiempo": "180 min",
  "destacado": false,
  "ingredientes": ["1 kg de maíz pozolero", "1 kg de carne de cerdo", "4 chiles guajillo"],
  "pasos": ["Cocer el maíz hasta que reviente.", "Agregar la carne y el chile licuado.", "Servir con rábano, lechuga y orégano."]
}
```

Cada platillo tiene los mismos campos que usa la app: `id`, `nombre`, `estado`, `region`, `categoria`, `imagen`, `descripcion`, `tiempo`, `destacado`, `ingredientes`, `pasos`.

## Desde el emulador de Android

El emulador no reconoce `localhost` como tu computadora. Usa `http://10.0.2.2:8081/api/platillos`.
