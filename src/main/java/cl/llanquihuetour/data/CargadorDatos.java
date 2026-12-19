package cl.llanquihuetour.data;

import cl.llanquihuetour.model.*;
import cl.llanquihuetour.utils.ArchivoUtil;

import java.io.IOException;
import java.util.List;

public class CargadorDatos {

    private final GestorEntidades gestor;

    public CargadorDatos(GestorEntidades gestor) {
        if (gestor == null) throw new IllegalArgumentException("Gestor obligatorio.");
        this.gestor = gestor;
    }

    public void cargarTodo(String carpeta) throws IOException, RutInvalidoException {
        cargarClientes(carpeta + "/clientes.txt");
        cargarGuias(carpeta + "/guias.txt");
        cargarProveedores(carpeta + "/proveedores.txt");
        cargarTours(carpeta + "/tours.txt");
        cargarPaquetes(carpeta + "/paquetes.txt");
    }

    private void cargarClientes(String ruta) throws IOException, RutInvalidoException {
        for (String linea : ArchivoUtil.leerLineas(ruta)) {
            String[] p = linea.split("\\|");
            Cliente cliente = new Cliente(p[0], new Rut(p[1]),
                    new Direccion(p[2], p[3], p[4]), p[5], p[6], new Tarjeta(p[7], p[8]));
            gestor.agregar(cliente);
            gestor.indexarPorRut(p[1], cliente);
        }
    }

    private void cargarGuias(String ruta) throws IOException, RutInvalidoException {
        for (String linea : ArchivoUtil.leerLineas(ruta)) {
            String[] p = linea.split("\\|");
            GuiaTuristico guia = new GuiaTuristico(p[0], new Rut(p[1]),
                    new Direccion(p[2], p[3], p[4]), p[5], p[6],
                    Double.parseDouble(p[7]), p[8]);
            gestor.agregar(guia);
            gestor.indexarPorRut(p[1], guia);
        }
    }

    private void cargarProveedores(String ruta) throws IOException, RutInvalidoException {
        for (String linea : ArchivoUtil.leerLineas(ruta)) {
            String[] p = linea.split("\\|");
            Proveedor proveedor = new Proveedor(p[0], new Rut(p[1]),
                    new Direccion(p[2], p[3], p[4]), p[5], p[6], p[7]);
            gestor.agregar(proveedor);
            gestor.indexarPorRut(p[1], proveedor);
        }
    }

    private void cargarTours(String ruta) throws IOException {
        for (String linea : ArchivoUtil.leerLineas(ruta)) {
            String[] p = linea.split("\\|");
            Tour tour = new Tour(p[0], Double.parseDouble(p[1]), Integer.parseInt(p[2]), p[3]);
            gestor.agregar(tour);
        }
    }

    private void cargarPaquetes(String ruta) throws IOException {
        for (String linea : ArchivoUtil.leerLineas(ruta)) {
            String[] p = linea.split("\\|");
            PaqueteTuristico paquete = new PaqueteTuristico(p[0], Double.parseDouble(p[1]), p[2]);
            for (int i = 3; i < p.length; i++) {
                paquete.agregarActividad(p[i]);
            }
            gestor.agregar(paquete);
        }
    }
}
