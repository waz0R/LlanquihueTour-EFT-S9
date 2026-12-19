package cl.llanquihuetour.model;

public class GuiaTuristico extends Empleado {
    private String idioma;

    public GuiaTuristico(String nombre, Rut rut, Direccion direccion, String telefono,
                         String cargo, double sueldo, String idioma) {
        super(nombre, rut, direccion, telefono, cargo, sueldo);
        setIdioma(idioma);
    }

    public String getIdioma() { return idioma; }
    public final void setIdioma(String idioma) {
        if (idioma == null || idioma.isBlank()) throw new IllegalArgumentException("Idioma vacío.");
        this.idioma = idioma.trim();
    }

    @Override
    public String registrar() {
        return "Guía turístico registrado: " + getNombre() + " (" + idioma + ")";
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos() + " | Idioma " + idioma;
    }
}
