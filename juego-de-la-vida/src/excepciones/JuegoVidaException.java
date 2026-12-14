package excepciones;

/** Excepción base de la aplicación. Permite capturar cualquier error "esperable" en un solo lugar (Main). */
public class JuegoVidaException extends Exception {
    public JuegoVidaException(String mensaje) {
        super(mensaje);
    }
}
