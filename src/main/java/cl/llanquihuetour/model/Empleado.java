package cl.llanquihuetour.model;

public class Empleado extends Persona {
    private String cargo;
    private double sueldo;

    public Empleado(String nombre, Rut rut, Direccion direccion, String telefono,
                    String cargo, double sueldo) {
        super(nombre, rut, direccion, telefono);
        setCargo(cargo);
        setSueldo(sueldo);
    }

    public String getCargo() { return cargo; }
    public final void setCargo(String cargo) {
        if (cargo == null || cargo.isBlank()) throw new IllegalArgumentException("Cargo vacío.");
        this.cargo = cargo.trim();
    }

    public double getSueldo() { return sueldo; }
    public final void setSueldo(double sueldo) {
        if (sueldo <= 0) throw new IllegalArgumentException("Sueldo inválido.");
        this.sueldo = sueldo;
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos() + " | Cargo " + cargo + " | Sueldo $" + sueldo;
    }
}
