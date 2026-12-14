package modelo;

/**
 * Grilla de n x m celdas. Los bordes NO son toroidales: las celdas fuera del tablero no cuentan como vecinas.
 * El modelo no sabe nada de consola ni de archivos.
 */
public class Tablero {
    private final Celda[][] celdas;
    private final int filas;
    private final int columnas;

    public Tablero(EstadoCelda[][] estadosIniciales) {
        if (estadosIniciales == null || estadosIniciales.length == 0 || estadosIniciales[0].length == 0) {
            throw new IllegalArgumentException("El tablero debe tener al menos una celda");
        }
        this.filas = estadosIniciales.length;
        this.columnas = estadosIniciales[0].length;
        this.celdas = new Celda[filas][columnas];
        for (int i = 0; i < filas; i++) {
            if (estadosIniciales[i].length != columnas) {
                throw new IllegalArgumentException("Todas las filas deben tener la misma cantidad de columnas");
            }
            for (int j = 0; j < columnas; j++) {
                celdas[i][j] = new Celda(estadosIniciales[i][j]);
            }
        }
    }

    /**
     * Avanza una generación.
     * @return true si hubo cambios; false si el tablero quedó igual (en ese caso no se modifica).
     */
    public boolean siguienteGeneracion() {
        // Fase 1: calcular todo con el estado actual
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                celdas[i][j].calcularProximo(contarVecinosVivos(i, j));
            }
        }
        // ¿Hubo algún cambio?
        boolean huboCambios = false;
        for (int i = 0; i < filas && !huboCambios; i++) {
            for (int j = 0; j < columnas && !huboCambios; j++) {
                huboCambios = celdas[i][j].cambiara();
            }
        }
        // Fase 2: actualizar el tablero
        if (huboCambios) {
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    celdas[i][j].aplicar();
                }
            }
        }
        return huboCambios;
    }

    private int contarVecinosVivos(int fila, int columna) {
        int vivos = 0;
        for (int di = -1; di <= 1; di++) {
            for (int dj = -1; dj <= 1; dj++) {
                if (di == 0 && dj == 0) {
                    continue;
                }
                int f = fila + di;
                int c = columna + dj;
                if (f >= 0 && f < filas && c >= 0 && c < columnas && celdas[f][c].estaViva()) {
                    vivos++;
                }
            }
        }
        return vivos;
    }

    public int filas() {
        return filas;
    }

    public int columnas() {
        return columnas;
    }

    public char simbolo(int fila, int columna) {
        return celdas[fila][columna].simbolo();
    }
}
