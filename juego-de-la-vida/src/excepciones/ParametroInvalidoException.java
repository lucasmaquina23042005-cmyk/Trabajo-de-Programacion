package excepciones;

/** Un parámetro (dimensiones, generaciones, intervalo, opción de línea de comandos) es inválido. */
public class ParametroInvalidoException extends JuegoVidaException {
    public ParametroInvalidoException(String mensaje) {
        super(mensaje);
    }
}
