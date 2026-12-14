package excepciones;

/** Se pidió crear un estado para un símbolo que no está registrado. */
public class EstadoDesconocidoException extends JuegoVidaException {
    public EstadoDesconocidoException(char simbolo) {
        super("Símbolo de estado desconocido: '" + simbolo + "'");
    }
}
