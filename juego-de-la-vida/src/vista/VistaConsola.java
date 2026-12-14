package vista;

import modelo.Tablero;

/** Muestra el tablero por consola: '.' muerta, 'O' viva, 'X' latente, 'E' enferma. */
public class VistaConsola implements VistaTablero {
    @Override
    public void mostrar(Tablero tablero, int generacion) {
        StringBuilder sb = new StringBuilder();
        sb.append("Generación ").append(generacion).append('\n');
        for (int i = 0; i < tablero.filas(); i++) {
            for (int j = 0; j < tablero.columnas(); j++) {
                sb.append(tablero.simbolo(i, j));
            }
            sb.append('\n');
        }
        System.out.println(sb);
    }

    @Override
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
