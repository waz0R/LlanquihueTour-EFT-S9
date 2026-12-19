package cl.llanquihuetour.model;

public abstract class Persona implements Registrable {
    private String nombre;
    private final Rut rut;
    private Direccion direccion;
    private String telefono;

    protected Persona(String nombre, Rut rut, Direccion direccion, String telefono) {
        setNombre(nombre);
        if (rut == null) throw new IllegalArgumentException("RUT obligatorio.");
        this.rut = rut;
        setDireccion(direccion);
        setTelefono(telefono);
    }

    public String getNombre() { return nombre; }
    public final void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre vacío.");
        this.nombre = nombre.trim();
    }

    public Rut getRut() { return rut; }

    public Direccion getDireccion() { return direccion; }
    public final void setDireccion(Direccion direccion) {
        if (direccion == null) throw new IllegalArgumentException("Dirección obligatoria.");
        this.direccion = direccion;
    }

    public String getTelefono() { return telefono; }
    public final void setTelefono(String telefono) {
        if (telefono == null || telefono.isBlank()) throw new IllegalArgumentException("Teléfono vacío.");
        this.telefono = telefono.trim();
    }

    @Override
    public String registrar() {
        return getClass().getSimpleName() + " registrado: " + nombre + " RUT " + rut;
    }

    @Override
    public String mostrarDatos() {
        return getClass().getSimpleName() + " | " + nombre + " | RUT " + rut
                + " | " + direccion + " | Fono " + telefono;
    }

    @Override
    public String toString() { return mostrarDatos(); }
}
