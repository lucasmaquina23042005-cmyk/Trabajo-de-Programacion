package carga;

import java.util.Random;

import excepciones.ParametroInvalidoException;
import modelo.EstadoCelda;
import modelo.Tablero;

/** Genera un tablero con estados al azar, tomados de los estados registrados (según su peso). */
public class TableroAleatorio implements CargadorTablero {
    private final int filas;
    private final int columnas;
    private final RegistroEstados registro;
    private final Random azar;

    public TableroAleatorio(int filas, int columnas, RegistroEstados registro, Random azar) {
        this.filas = filas;
        this.columnas = columnas;
        this.registro = registro;
        this.azar = azar;
    }

    @Override
    public Tablero cargar() throws ParametroInvalidoException {
        if (filas <= 0 || columnas <= 0) {
            throw new ParametroInvalidoException("Las dimensiones deben ser mayores a cero");
        }
        EstadoCelda[][] estados = new EstadoCelda[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                estados[i][j] = registro.aleatorio(azar);
            }
        }
        return new Tablero(estados);
    }
}
