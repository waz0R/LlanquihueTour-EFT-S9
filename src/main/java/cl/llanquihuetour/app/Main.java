package cl.llanquihuetour.app;

import cl.llanquihuetour.data.CargadorDatos;
import cl.llanquihuetour.data.GestorEntidades;
import cl.llanquihuetour.model.Cliente;
import cl.llanquihuetour.model.Tarjeta;
import cl.llanquihuetour.model.Rut;
import cl.llanquihuetour.model.Direccion;
import cl.llanquihuetour.model.OrdenDeCompra;
import cl.llanquihuetour.model.Producto;
import cl.llanquihuetour.model.Registrable;
import cl.llanquihuetour.model.GuiaTuristico;
import cl.llanquihuetour.model.Reserva;
import cl.llanquihuetour.model.RutInvalidoException;
import cl.llanquihuetour.model.Tour;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final String DATOS = "datos";

    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        try {
            new CargadorDatos(gestor).cargarTodo(DATOS);
        } catch (IOException | RutInvalidoException | IllegalArgumentException e) {
            System.out.println("No se pudieron cargar los datos: " + e.getMessage());
            return;
        }

        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;
        while (continuar) {
            mostrarMenu(gestor.size());
            if (!scanner.hasNextLine()) break;
            String opcion = scanner.nextLine().trim();
            switch (opcion) {
                case "1" -> verTodos(gestor);
                case "2" -> buscar(gestor, scanner);
                case "3" -> filtrar(gestor, scanner);
                case "4" -> registrarCliente(gestor, scanner);
                case "5" -> registrarGuia(gestor, scanner);
                case "6" -> crearOrden(gestor, scanner);
                case "7" -> crearReserva(gestor, scanner);
                case "8" -> continuar = false;
                default -> System.out.println("Opción inválida.");
            }
        }
        System.out.println("Hasta luego.");
    }

    private static void mostrarMenu(int cantidad) {
        System.out.println("\n=== Llanquihue Tour - EFT ===");
        System.out.println("Entidades cargadas: " + cantidad);
        System.out.println("1. Ver todas las entidades");
        System.out.println("2. Buscar por RUT");
        System.out.println("3. Filtrar por texto");
        System.out.println("4. Registrar cliente");
        System.out.println("5. Registrar guía turístico");
        System.out.println("6. Crear orden de compra");
        System.out.println("7. Crear reserva");
        System.out.println("8. Salir");
        System.out.print("Opción: ");
    }

    private static void verTodos(GestorEntidades gestor) {
        System.out.println("\n--- Todas las entidades ---");
        System.out.println(gestor.generarReporte());
    }

    private static void buscar(GestorEntidades gestor, Scanner scanner) {
        System.out.print("RUT: ");
        Registrable entidad = gestor.buscarPorRut(scanner.nextLine().trim());
        System.out.println(entidad == null ? "No encontrado." : entidad.mostrarDatos());
    }

    private static void filtrar(GestorEntidades gestor, Scanner scanner) {
        System.out.print("Texto a buscar: ");
        List<Registrable> resultados = gestor.filtrarPorNombre(scanner.nextLine());
        if (resultados.isEmpty()) {
            System.out.println("Sin resultados.");
            return;
        }
        for (Registrable entidad : resultados) {
            System.out.println("- " + entidad.mostrarDatos());
        }
    }

    private static void registrarCliente(GestorEntidades gestor, Scanner scanner) {
        try {
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("RUT (12345678-9): ");
            Rut rut = new Rut(scanner.nextLine());
            System.out.print("Calle: ");
            String calle = scanner.nextLine();
            System.out.print("Ciudad: ");
            String ciudad = scanner.nextLine();
            System.out.print("Región: ");
            String region = scanner.nextLine();
            System.out.print("Teléfono: ");
            String telefono = scanner.nextLine();
            System.out.print("Correo: ");
            String correo = scanner.nextLine();
            System.out.print("Número tarjeta (12-16 dígitos): ");
            String numeroTarjeta = scanner.nextLine();
            System.out.print("Titular tarjeta: ");
            String titular = scanner.nextLine();

            Cliente cliente = new Cliente(nombre, rut, new Direccion(calle, ciudad, region),
                    telefono, correo, new Tarjeta(numeroTarjeta, titular));
            gestor.agregar(cliente);
            gestor.indexarPorRut(rut.toString(), cliente);
            System.out.println(cliente.registrar());
        } catch (RutInvalidoException | IllegalArgumentException e) {
            System.out.println("No se pudo registrar el cliente: " + e.getMessage());
        }
    }

    private static void registrarGuia(GestorEntidades gestor, Scanner scanner) {
        try {
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("RUT (12345678-9): ");
            Rut rut = new Rut(scanner.nextLine());
            System.out.print("Calle: ");
            String calle = scanner.nextLine();
            System.out.print("Ciudad: ");
            String ciudad = scanner.nextLine();
            System.out.print("Región: ");
            String region = scanner.nextLine();
            System.out.print("Teléfono: ");
            String telefono = scanner.nextLine();
            System.out.print("Cargo: ");
            String cargo = scanner.nextLine();
            System.out.print("Sueldo: ");
            double sueldo = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Idioma: ");
            String idioma = scanner.nextLine();

            GuiaTuristico guia = new GuiaTuristico(nombre, rut, new Direccion(calle, ciudad, region),
                    telefono, cargo, sueldo, idioma);
            gestor.agregar(guia);
            gestor.indexarPorRut(rut.toString(), guia);
            System.out.println(guia.registrar());
        } catch (NumberFormatException e) {
            System.out.println("Sueldo inválido.");
        } catch (RutInvalidoException | IllegalArgumentException e) {
            System.out.println("No se pudo registrar el guía: " + e.getMessage());
        }
    }

    private static void crearOrden(GestorEntidades gestor, Scanner scanner) {
        System.out.print("RUT del cliente: ");
        Registrable entidad = gestor.buscarPorRut(scanner.nextLine().trim());
        if (!(entidad instanceof Cliente cliente)) {
            System.out.println("El RUT no corresponde a un cliente.");
            return;
        }
        OrdenDeCompra orden = new OrdenDeCompra(cliente);
        System.out.print("Nombre del tour (ej. Lago Llanquihue): ");
        String nombreTour = scanner.nextLine().trim();
        boolean encontrado = false;
        for (Registrable item : gestor.getEntidades()) {
            if (item instanceof Tour tour && tour.getNombre().equalsIgnoreCase(nombreTour)) {
                orden.agregarProducto((Producto) item);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Tour no encontrado.");
            return;
        }
        System.out.println("Orden creada: " + orden);
    }
    private static void crearReserva(GestorEntidades gestor, Scanner scanner) {
        System.out.print("RUT del cliente: ");
        Registrable entidadCliente = gestor.buscarPorRut(scanner.nextLine().trim());
        if (!(entidadCliente instanceof Cliente cliente)) {
            System.out.println("El RUT no corresponde a un cliente.");
            return;
        }

        System.out.print("RUT del guía: ");
        Registrable entidadGuia = gestor.buscarPorRut(scanner.nextLine().trim());
        if (!(entidadGuia instanceof GuiaTuristico guia)) {
            System.out.println("El RUT no corresponde a un guía turístico.");
            return;
        }

        System.out.print("Nombre del tour: ");
        String nombreTour = scanner.nextLine().trim();
        Tour tour = null;
        for (Registrable item : gestor.getEntidades()) {
            if (item instanceof Tour candidato && candidato.getNombre().equalsIgnoreCase(nombreTour)) {
                tour = candidato;
                break;
            }
        }
        if (tour == null) {
            System.out.println("Tour no encontrado.");
            return;
        }

        System.out.print("Cantidad de personas: ");
        try {
            int cantidad = Integer.parseInt(scanner.nextLine().trim());
            Reserva reserva = new Reserva(tour, guia, cliente, cantidad);
            gestor.agregar(reserva);
            System.out.println(reserva);
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo crear la reserva: " + e.getMessage());
        }
    }

}
