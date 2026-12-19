package cl.llanquihuetour.model;

public class Cliente extends Persona {
    private String correo;
    private final Tarjeta tarjeta;

    public Cliente(String nombre, Rut rut, Direccion direccion, String telefono,
                   String correo, Tarjeta tarjeta) {
        super(nombre, rut, direccion, telefono);
        setCorreo(correo);
        if (tarjeta == null) throw new IllegalArgumentException("Tarjeta obligatoria.");
        this.tarjeta = tarjeta;
    }

    public String getCorreo() { return correo; }
    public final void setCorreo(String correo) {
        if (correo == null || !correo.contains("@")) throw new IllegalArgumentException("Correo inválido.");
        this.correo = correo.trim();
    }

    public Tarjeta getTarjeta() { return tarjeta; }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos() + " | Correo " + correo + " | " + tarjeta;
    }
}
