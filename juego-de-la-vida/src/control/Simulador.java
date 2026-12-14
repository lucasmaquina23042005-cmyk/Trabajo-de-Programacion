package control;

import excepciones.ParametroInvalidoException;
import modelo.Tablero;
import vista.VistaTablero;

/** Coordina modelo y vista: avanza generaciones, las muestra y se detiene si no hay cambios. */
public class Simulador {
    private final Tablero tablero;
    private final VistaTablero vista;
    private int generacion = 0;

    public Simulador(Tablero tablero, VistaTablero vista) {
        this.tablero = tablero;
        this.vista = vista;
    }

    public void ejecutarGeneraciones(int cantidad, long intervaloMs) throws ParametroInvalidoException {
        if (cantidad < 0) {
            throw new ParametroInvalidoException("La cantidad de generaciones no puede ser negativa");
        }
        correr(cantidad, intervaloMs);
    }

    /** Corre hasta que el tablero se estabilice (o hasta que el usuario corte con Ctrl+C). */
    public void ejecutarIndefinidamente(long intervaloMs) throws ParametroInvalidoException {
        correr(Long.MAX_VALUE, intervaloMs);
    }

    private void correr(long maximo, long intervaloMs) throws ParametroInvalidoException {
        if (intervaloMs < 0) {
            throw new ParametroInvalidoException("El intervalo no puede ser negativo");
        }
        vista.mostrar(tablero, generacion);
        long ejecutadas = 0;
        while (ejecutadas < maximo) {
            if (!tablero.siguienteGeneracion()) {
                vista.mostrarMensaje("Sin cambios: el tablero se estabilizó en la generación " + generacion + ".");
                return;
            }
            generacion++;
            ejecutadas++;
            vista.mostrar(tablero, generacion);
            if (ejecutadas < maximo && !pausar(intervaloMs)) {
                return;
            }
        }
    }

    private boolean pausar(long ms) {
        if (ms == 0) {
            return true;
        }
        try {
            Thread.sleep(ms);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
}
