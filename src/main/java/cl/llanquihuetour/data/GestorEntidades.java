package cl.llanquihuetour.data;

import cl.llanquihuetour.model.Registrable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestorEntidades {

    private final List<Registrable> entidades = new ArrayList<>();
    private final Map<String, Registrable> porRut = new HashMap<>();

    public void agregar(Registrable entidad) {
        if (entidad == null) throw new IllegalArgumentException("Entidad nula.");
        entidades.add(entidad);
    }

    public void indexarPorRut(String rut, Registrable entidad) {
        if (rut == null || entidad == null) throw new IllegalArgumentException("Datos incompletos.");
        porRut.put(rut, entidad);
    }

    public List<Registrable> getEntidades() {
        return List.copyOf(entidades);
    }

    public int size() {
        return entidades.size();
    }

    public Registrable buscarPorRut(String rut) {
        return porRut.get(rut);
    }

    public List<Registrable> filtrarPorNombre(String texto) {
        List<Registrable> resultado = new ArrayList<>();
        String filtro = texto == null ? "" : texto.toLowerCase();
        for (Registrable entidad : entidades) {
            if (entidad.mostrarDatos().toLowerCase().contains(filtro)) {
                resultado.add(entidad);
            }
        }
        return resultado;
    }

    public String generarReporte() {
        StringBuilder reporte = new StringBuilder();
        int contador = 1;
        for (Registrable entidad : entidades) {
            reporte.append(contador++).append(". ").append(entidad.mostrarDatos()).append('\n');
            if (entidad instanceof cl.llanquihuetour.model.Cliente) {
                reporte.append("   -> Cliente con tarjeta registrada.\n");
            } else if (entidad instanceof cl.llanquihuetour.model.GuiaTuristico guia) {
                reporte.append("   -> Guía con idioma: ").append(guia.getIdioma()).append('\n');
            } else if (entidad instanceof cl.llanquihuetour.model.Proveedor proveedor) {
                reporte.append("   -> Proveedor de ").append(proveedor.getServicio()).append('\n');
            } else if (entidad instanceof cl.llanquihuetour.model.Tour tour) {
                reporte.append("   -> Tour de ").append(tour.getDuracionHoras()).append("h.\n");
            } else if (entidad instanceof cl.llanquihuetour.model.PaqueteTuristico paquete) {
                reporte.append("   -> Paquete con ").append(paquete.getActividades().size()).append(" actividades.\n");
            } else if (entidad instanceof cl.llanquihuetour.model.Reserva reserva) {
                reporte.append("   -> Reserva por ").append(reserva.getCantidadPersonas()).append(" personas.\n");
            }
        }
        return reporte.toString();
    }
}
