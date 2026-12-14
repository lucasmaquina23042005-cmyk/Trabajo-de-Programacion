package app;

import java.nio.file.Paths;
import java.util.Random;

import carga.CargadorTablero;
import carga.RegistroEstados;
import carga.TableroAleatorio;
import carga.TableroDesdeArchivo;
import control.Simulador;
import excepciones.JuegoVidaException;
import excepciones.ParametroInvalidoException;
import modelo.FabricaBasica;
import modelo.FabricaEstados;
import modelo.Tablero;
import modelo.ext.Enferma;
import modelo.ext.FabricaConEnfermedad;
import modelo.ext.Latente;
import vista.VistaConsola;
import vista.VistaTablero;

/** Interfaz de línea de comandos. Es el único lugar que conoce las clases concretas y las "cablea". */
public class Main {

    public static void main(String[] args) {
        try {
            ejecutar(args);
        } catch (JuegoVidaException e) {
            System.err.println("Error: " + e.getMessage());
            System.err.println("Use --ayuda para ver las opciones.");
            System.exit(1);
        }
    }

    private static void ejecutar(String[] args) throws JuegoVidaException {
        if (args.length == 0) {
            mostrarAyuda();
            return;
        }
        String archivo = null;
        String dimensiones = null;
        Integer generaciones = null;
        long intervalo = 500;
        boolean extendido = false;
        Long semilla = null;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--archivo":
                    archivo = valor(args, ++i);
                    break;
                case "--aleatorio":
                    dimensiones = valor(args, ++i);
                    break;
                case "--generaciones":
                    generaciones = entero(valor(args, ++i), "generaciones");
                    break;
                case "--intervalo":
                    intervalo = entero(valor(args, ++i), "intervalo");
                    break;
                case "--semilla":
                    semilla = (long) entero(valor(args, ++i), "semilla");
                    break;
                case "--extendido":
                    extendido = true;
                    break;
                case "--ayuda":
                    mostrarAyuda();
                    return;
                default:
                    throw new ParametroInvalidoException("Opción desconocida: " + args[i]);
            }
        }
        if ((archivo == null) == (dimensiones == null)) {
            throw new ParametroInvalidoException("Indique exactamente una de las opciones --archivo o --aleatorio");
        }

        Random azar = (semilla == null) ? new Random() : new Random(semilla);
        RegistroEstados registro = new RegistroEstados();
        if (extendido) {
            configurarExtendido(registro, new FabricaConEnfermedad(azar));
        } else {
            configurarBasico(registro, new FabricaBasica());
        }

        CargadorTablero cargador;
        if (archivo != null) {
            cargador = new TableroDesdeArchivo(Paths.get(archivo), registro);
        } else {
            int[] dim = dimensiones(dimensiones);
            cargador = new TableroAleatorio(dim[0], dim[1], registro, azar);
        }

        Tablero tablero = cargador.cargar();
        VistaTablero vista = new VistaConsola();
        Simulador simulador = new Simulador(tablero, vista);
        if (generaciones == null) {
            simulador.ejecutarIndefinidamente(intervalo);
        } else {
            simulador.ejecutarGeneraciones(generaciones, intervalo);
        }
    }

    /** Estados de la solución base. Los símbolos 'x' (minúscula) es alias de viva por compatibilidad con el enunciado. */
    private static void configurarBasico(RegistroEstados registro, FabricaEstados fabrica) {
        registro.registrar('.', fabrica::muerta, 3);
        registro.registrar('O', fabrica::viva, 1);
        registro.registrar('x', fabrica::viva, 0);
    }

    /** Para agregar un estado nuevo: una clase que implemente EstadoCelda + una línea acá. */
    private static void configurarExtendido(RegistroEstados registro, FabricaEstados fabrica) {
        registro.registrar('.', fabrica::muerta, 6);
        registro.registrar('O', fabrica::viva, 2);
        registro.registrar('x', fabrica::viva, 0);
        registro.registrar('X', () -> new Latente(fabrica), 1);
        registro.registrar('E', () -> new Enferma(fabrica), 1);
    }

    private static String valor(String[] args, int i) throws ParametroInvalidoException {
        if (i >= args.length) {
            throw new ParametroInvalidoException("Falta el valor de la opción " + args[i - 1]);
        }
        return args[i];
    }

    private static int entero(String texto, String nombre) throws ParametroInvalidoException {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new ParametroInvalidoException("El valor de " + nombre + " debe ser un entero: " + texto);
        }
    }

    private static int[] dimensiones(String texto) throws ParametroInvalidoException {
        String[] partes = texto.split("x");
        if (partes.length != 2) {
            throw new ParametroInvalidoException("Las dimensiones deben tener la forma FILASxCOLUMNAS (ej: 10x20)");
        }
        return new int[] { entero(partes[0], "filas"), entero(partes[1], "columnas") };
    }

    private static void mostrarAyuda() {
        System.out.println("Juego de la Vida");
        System.out.println("Uso: java -cp out app.Main (--archivo RUTA | --aleatorio FILASxCOLUMNAS) [opciones]");
        System.out.println("  --generaciones N   cantidad de generaciones (si se omite, corre hasta estabilizarse)");
        System.out.println("  --intervalo MS     pausa entre generaciones en milisegundos (por defecto 500)");
        System.out.println("  --extendido        habilita estados Latente (X) y Enferma (E) y la regla de enfermedad");
        System.out.println("  --semilla N        semilla del generador aleatorio (resultados reproducibles)");
        System.out.println("  --ayuda            muestra esta ayuda");
    }
}
