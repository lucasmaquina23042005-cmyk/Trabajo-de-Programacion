package excepciones;

/** El archivo de estado inicial no respeta el formato esperado. */
public class FormatoInvalidoException extends JuegoVidaException {
    public FormatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
