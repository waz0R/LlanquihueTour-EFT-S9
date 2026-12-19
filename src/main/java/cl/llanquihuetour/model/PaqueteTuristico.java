package cl.llanquihuetour.model;

import java.util.ArrayList;
import java.util.List;

public class PaqueteTuristico extends Producto {
    private final List<String> actividades = new ArrayList<>();
    private String responsable;

    public PaqueteTuristico(String nombre, double precio, String responsable) {
        super(nombre, precio);
        setResponsable(responsable);
    }

    public String getResponsable() { return responsable; }
    public final void setResponsable(String responsable) {
        if (responsable == null || responsable.isBlank()) {
            throw new IllegalArgumentException("Responsable vacío.");
        }
        this.responsable = responsable.trim();
    }

    public void agregarActividad(String actividad) {
        if (actividad == null || actividad.isBlank()) {
            throw new IllegalArgumentException("Actividad vacía.");
        }
        actividades.add(actividad.trim());
    }

    public List<String> getActividades() { return List.copyOf(actividades); }

    @Override
    public String getDetalle() {
        return "Responsable " + responsable + " | Actividades " + actividades;
    }
}
