package cl.llanquihuetour.model;

public class Reserva implements Registrable {

    private final Tour tour;
    private final GuiaTuristico guia;
    private final Cliente cliente;
    private final int cantidadPersonas;

    public Reserva(Tour tour, GuiaTuristico guia, Cliente cliente, int cantidadPersonas) {
        if (tour == null) throw new IllegalArgumentException("Tour obligatorio.");
        if (guia == null) throw new IllegalArgumentException("Guía obligatoria.");
        if (cliente == null) throw new IllegalArgumentException("Cliente obligatorio.");
        if (cantidadPersonas <= 0) throw new IllegalArgumentException("Cantidad inválida.");
        this.tour = tour;
        this.guia = guia;
        this.cliente = cliente;
        this.cantidadPersonas = cantidadPersonas;
    }

    public Tour getTour() { return tour; }
    public GuiaTuristico getGuia() { return guia; }
    public Cliente getCliente() { return cliente; }
    public int getCantidadPersonas() { return cantidadPersonas; }

    public double calcularTotal() {
        return tour.getPrecio() * cantidadPersonas;
    }

    @Override
    public String registrar() {
        return "Reserva registrada: " + tour.getNombre() + " con " + guia.getNombre();
    }

    @Override
    public String mostrarDatos() {
        return "Reserva | Tour: " + tour.getNombre()
                + " | Guía: " + guia.getNombre()
                + " | Cliente: " + cliente.getNombre()
                + " | Personas: " + cantidadPersonas
                + " | Total: $" + calcularTotal();
    }

    @Override
    public String toString() { return mostrarDatos(); }
}
