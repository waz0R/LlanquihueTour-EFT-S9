package cl.llanquihuetour.model;

public class RutInvalidoException extends Exception {
    private static final long serialVersionUID = 1L;

    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}
