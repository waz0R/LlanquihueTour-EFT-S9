package cl.llanquihuetour.model;

public class Rut {
    private final String numero;
    private final char dv;

    public Rut(String texto) throws RutInvalidoException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new RutInvalidoException("El RUT no puede estar vacío.");
        }
        String limpio = texto.replace(".", "").replace(" ", "").toUpperCase();
        if (!limpio.matches("\\d{7,8}-[0-9K]")) {
            throw new RutInvalidoException("Formato inválido. Use 12345678-9.");
        }
        String[] partes = limpio.split("-");
        char esperado = calcularDigito(partes[0]);
        if (esperado != partes[1].charAt(0)) {
            throw new RutInvalidoException("Dígito verificador incorrecto.");
        }
        this.numero = partes[0];
        this.dv = esperado;
    }

    private char calcularDigito(String numero) {
        int suma = 0;
        int factor = 2;
        for (int i = numero.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(numero.charAt(i)) * factor;
            factor = factor == 7 ? 2 : factor + 1;
        }
        int resto = 11 - (suma % 11);
        if (resto == 11) return '0';
        if (resto == 10) return 'K';
        return (char) ('0' + resto);
    }

    public String getNumero() { return numero; }
    public char getDv() { return dv; }

    @Override
    public String toString() { return numero + "-" + dv; }
}
