package cl.llanquihuetour.model;

public abstract class Producto implements Registrable {
    private String nombre;
    private double precio;

    protected Producto(String nombre, double precio) {
        setNombre(nombre);
        setPrecio(precio);
    }

    public String getNombre() { return nombre; }
    public final void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre vacío.");
        this.nombre = nombre.trim();
    }

    public double getPrecio() { return precio; }
    public final void setPrecio(double precio) {
        if (precio <= 0) throw new IllegalArgumentException("Precio inválido.");
        this.precio = precio;
    }

    public abstract String getDetalle();

    @Override
    public String registrar() {
        return getClass().getSimpleName() + " registrado: " + nombre;
    }

    @Override
    public String mostrarDatos() {
        return getClass().getSimpleName() + " | " + nombre + " | $" + precio + " | " + getDetalle();
    }

    @Override
    public String toString() { return mostrarDatos(); }
}
