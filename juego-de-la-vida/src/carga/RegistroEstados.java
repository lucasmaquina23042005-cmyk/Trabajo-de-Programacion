package carga;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.function.Supplier;

import excepciones.EstadoDesconocidoException;
import modelo.EstadoCelda;

/**
 * Asocia un símbolo (carácter del archivo) con la forma de crear su estado.
 * Evita un switch gigante: un estado nuevo = una clase + una línea de registro.
 */
public class RegistroEstados {

    private static class Entrada {
        final Supplier<EstadoCelda> creador;
        final int peso;

        Entrada(Supplier<EstadoCelda> creador, int peso) {
            this.creador = creador;
            this.peso = peso;
        }
    }

    private final Map<Character, Entrada> entradas = new LinkedHashMap<>();

    /**
     * @param pesoAleatorio probabilidad relativa de aparecer en un tablero aleatorio (0 = nunca; útil para alias).
     */
    public void registrar(char simbolo, Supplier<EstadoCelda> creador, int pesoAleatorio) {
        entradas.put(simbolo, new Entrada(creador, pesoAleatorio));
    }

    public EstadoCelda crear(char simbolo) throws EstadoDesconocidoException {
        Entrada e = entradas.get(simbolo);
        if (e == null) {
            throw new EstadoDesconocidoException(simbolo);
        }
        return e.creador.get();
    }

    public EstadoCelda aleatorio(Random azar) {
        int total = 0;
        for (Entrada e : entradas.values()) {
            total += e.peso;
        }
        if (total <= 0) {
            throw new IllegalStateException("No hay estados registrados para generar tableros aleatorios");
        }
        int sorteo = azar.nextInt(total);
        for (Entrada e : entradas.values()) {
            if (sorteo < e.peso) {
                return e.creador.get();
            }
            sorteo -= e.peso;
        }
        throw new IllegalStateException("inalcanzable");
    }
}
