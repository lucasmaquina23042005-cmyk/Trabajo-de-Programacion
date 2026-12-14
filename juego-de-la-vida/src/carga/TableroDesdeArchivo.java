package carga;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

import excepciones.FormatoInvalidoException;
import excepciones.JuegoVidaException;
import modelo.EstadoCelda;
import modelo.Tablero;

/**
 * Formato: primera línea "filas columnas"; luego una línea por fila con un símbolo por celda.
 * Los símbolos válidos son los registrados en el {@link RegistroEstados}.
 */
public class TableroDesdeArchivo implements CargadorTablero {
    private final Path ruta;
    private final RegistroEstados registro;

    public TableroDesdeArchivo(Path ruta, RegistroEstados registro) {
        this.ruta = ruta;
        this.registro = registro;
    }

    @Override
    public Tablero cargar() throws JuegoVidaException {
        List<String> lineas = leerLineas();
        if (lineas.isEmpty()) {
            throw new FormatoInvalidoException("El archivo está vacío");
        }
        int[] dimensiones = leerDimensiones(lineas.get(0));
        int filas = dimensiones[0];
        int columnas = dimensiones[1];
        if (lineas.size() - 1 != filas) {
            throw new FormatoInvalidoException("Se esperaban " + filas + " filas y hay " + (lineas.size() - 1));
        }
        EstadoCelda[][] estados = new EstadoCelda[filas][columnas];
        for (int i = 0; i < filas; i++) {
            String linea = lineas.get(i + 1).trim();
            if (linea.length() != columnas) {
                throw new FormatoInvalidoException("La fila " + (i + 1) + " tiene " + linea.length()
                        + " columnas y se esperaban " + columnas);
            }
            for (int j = 0; j < columnas; j++) {
                estados[i][j] = registro.crear(linea.charAt(j));
            }
        }
        return new Tablero(estados);
    }

    private List<String> leerLineas() throws JuegoVidaException {
        List<String> lineas;
        try {
            lineas = Files.readAllLines(ruta);
        } catch (NoSuchFileException e) {
            throw new JuegoVidaException("El archivo no existe: " + ruta);
        } catch (IOException e) {
            throw new JuegoVidaException("No se pudo leer el archivo " + ruta + ": " + e.getMessage());
        }
        // se ignoran las líneas en blanco del final
        while (!lineas.isEmpty() && lineas.get(lineas.size() - 1).trim().isEmpty()) {
            lineas.remove(lineas.size() - 1);
        }
        return lineas;
    }

    private int[] leerDimensiones(String linea) throws FormatoInvalidoException {
        String[] partes = linea.trim().split("\\s+");
        if (partes.length != 2) {
            throw new FormatoInvalidoException("La primera línea debe ser \"filas columnas\"");
        }
        try {
            int filas = Integer.parseInt(partes[0]);
            int columnas = Integer.parseInt(partes[1]);
            if (filas <= 0 || columnas <= 0) {
                throw new FormatoInvalidoException("Las dimensiones deben ser mayores a cero");
            }
            return new int[] { filas, columnas };
        } catch (NumberFormatException e) {
            throw new FormatoInvalidoException("Las dimensiones deben ser números enteros");
        }
    }
}
