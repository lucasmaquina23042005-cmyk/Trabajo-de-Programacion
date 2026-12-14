package carga;

import excepciones.JuegoVidaException;
import modelo.Tablero;

/** Estrategia para obtener el tablero inicial (archivo, aleatorio, ...). */
public interface CargadorTablero {
    Tablero cargar() throws JuegoVidaException;
}
