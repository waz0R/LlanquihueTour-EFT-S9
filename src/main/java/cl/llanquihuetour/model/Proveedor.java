package cl.llanquihuetour.model;

public class Proveedor extends Persona {
    private String empresa;
    private String servicio;

    public Proveedor(String nombre, Rut rut, Direccion direccion, String telefono,
                     String empresa, String servicio) {
        super(nombre, rut, direccion, telefono);
        setEmpresa(empresa);
        setServicio(servicio);
    }

    public String getEmpresa() { return empresa; }
    public final void setEmpresa(String empresa) {
        if (empresa == null || empresa.isBlank()) throw new IllegalArgumentException("Empresa vacía.");
        this.empresa = empresa.trim();
    }

    public String getServicio() { return servicio; }
    public final void setServicio(String servicio) {
        if (servicio == null || servicio.isBlank()) throw new IllegalArgumentException("Servicio vacío.");
        this.servicio = servicio.trim();
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos() + " | Empresa " + empresa + " | Servicio " + servicio;
    }
}
