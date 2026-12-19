package cl.llanquihuetour.model;

public class Tarjeta {
    private final String numero;
    private final String titular;

    public Tarjeta(String numero, String titular) {
        if (numero == null || !numero.matches("\\d{12,16}")) {
            throw new IllegalArgumentException("Número de tarjeta inválido.");
        }
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("Titular vacío.");
        }
        this.numero = numero;
        this.titular = titular.trim();
    }

    public String getNumero() { return numero; }
    public String getTitular() { return titular; }
    public String getUltimosCuatro() { return numero.substring(numero.length() - 4); }

    @Override
    public String toString() {
        return "Tarjeta ****" + getUltimosCuatro() + " titular " + titular;
    }
}
