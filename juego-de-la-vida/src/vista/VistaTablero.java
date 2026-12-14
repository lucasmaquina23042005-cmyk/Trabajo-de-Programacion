package vista;

import modelo.Tablero;

/** Contrato de presentación. Hoy hay una consola; mañana podría haber una GUI Swing/JavaFX. */
public interface VistaTablero {
    void mostrar(Tablero tablero, int generacion);

    void mostrarMensaje(String mensaje);
}
