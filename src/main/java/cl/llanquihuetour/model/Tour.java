package cl.llanquihuetour.model;

public class Tour extends Producto {
    private int duracionHoras;
    private String destino;

    public Tour(String nombre, double precio, int duracionHoras, String destino) {
        super(nombre, precio);
        setDuracionHoras(duracionHoras);
        setDestino(destino);
    }

    public int getDuracionHoras() { return duracionHoras; }
    public final void setDuracionHoras(int duracionHoras) {
        if (duracionHoras <= 0) throw new IllegalArgumentException("Duración inválida.");
        this.duracionHoras = duracionHoras;
    }

    public String getDestino() { return destino; }
    public final void setDestino(String destino) {
        if (destino == null || destino.isBlank()) throw new IllegalArgumentException("Destino vacío.");
        this.destino = destino.trim();
    }

    @Override
    public String getDetalle() {
        return "Duración " + duracionHoras + "h | Destino " + destino;
    }
}
