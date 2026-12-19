package cl.llanquihuetour.model;

public class Direccion {
    private String calle;
    private String ciudad;
    private String region;

    public Direccion(String calle, String ciudad, String region) {
        setCalle(calle);
        setCiudad(ciudad);
        setRegion(region);
    }

    public String getCalle() { return calle; }
    public final void setCalle(String calle) {
        if (calle == null || calle.isBlank()) throw new IllegalArgumentException("Calle vacía.");
        this.calle = calle.trim();
    }

    public String getCiudad() { return ciudad; }
    public final void setCiudad(String ciudad) {
        if (ciudad == null || ciudad.isBlank()) throw new IllegalArgumentException("Ciudad vacía.");
        this.ciudad = ciudad.trim();
    }

    public String getRegion() { return region; }
    public final void setRegion(String region) {
        if (region == null || region.isBlank()) throw new IllegalArgumentException("Región vacía.");
        this.region = region.trim();
    }

    @Override
    public String toString() { return calle + ", " + ciudad + ", " + region; }
}
