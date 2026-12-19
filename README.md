# Llanquihue Tour — Evaluación Final Transversal (Semana 9)

Prototipo de software orientado a objetos para la agencia Llanquihue Tour. El sistema modela clientes, guías, proveedores, tours y paquetes turísticos, cargando los datos desde archivos de texto, gestionando las entidades con colecciones de Java y permitiendo registrar reservas con un guía ya existente.

## Estructura de paquetes

- `cl.llanquihuetour.model`: entidades del dominio (`Persona`, `Cliente`, `Empleado`, `GuiaTuristico`, `Proveedor`, `Direccion`, `Rut`, `Tarjeta`, `Producto`, `Tour`, `PaqueteTuristico`, `OrdenDeCompra`, `Reserva`).
- `cl.llanquihuetour.utils`: utilidades de lectura de archivos (`ArchivoUtil`).
- `cl.llanquihuetour.data`: carga de datos y gestión de colecciones (`CargadorDatos`, `GestorEntidades`).
- `cl.llanquihuetour.app`: clase principal con menú de consola (`Main`).

## Clases principales

- `Registrable`: interfaz con `registrar()` y `mostrarDatos()`.
- `Persona`: clase base abstracta de las personas; `Cliente`, `Empleado`, `GuiaTuristico` y `Proveedor` heredan de ella.
- `Rut`: valida formato y dígito verificador; usa `RutInvalidoException`.
- `Tarjeta`, `Direccion`: composición dentro de `Cliente` y `Persona`.
- `Producto`: clase base abstracta de `Tour` y `PaqueteTuristico`.
- `OrdenDeCompra`, `Reserva`: compone un cliente y una lista de productos; calcula total.
- `GestorEntidades`: administra `List<Registrable>`, permite búsqueda por RUT con `HashMap`, filtrado por texto y reporte con `instanceof`.

## Datos de prueba

Los datos se cargan desde la carpeta `datos`:

- `clientes.txt`
- `guias.txt`
- `proveedores.txt`
- `tours.txt`
- `paquetes.txt`

## Clonar y ejecutar

```bash
git clone https://github.com/waz0R/LlanquihueTour-Semana9-EFT.git
cd LlanquihueTourEFT
./run.sh
```

También puedes ejecutar desde IntelliJ la clase `cl.llanquihuetour.app.Main`.

## Funcionalidades del menú

1. Ver todas las entidades.
2. Buscar por RUT.
3. Filtrar por texto.
4. Crear orden de compra.
5. Crear reserva con guía registrado.
6. Salir.

## Ajustes según retroalimentación recibida

- Se usa una sola representación del guía: `GuiaTuristico`.
- `Reserva` compone un `Tour`, un `GuiaTuristico`, un `Cliente` y la cantidad de personas.
- `Main` es el único punto de entrada del sistema.
- La creación de reservas selecciona un guía ya registrado desde el menú.
- El video de presentación se entrega como archivo `.mp4` en AVA; el repositorio queda listo para compartir su enlace.
