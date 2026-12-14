package modelo;

/**
 * Patrón STATE: cada estado sabe cómo evoluciona y cómo se muestra.
 * Para agregar un estado nuevo basta con crear una clase que implemente esta interfaz.
 */
public interface EstadoCelda {
    /** Indica si, para el conteo de vecinos, la celda se considera viva. */
    boolean estaViva();

    /**
     * Devuelve el estado de la próxima generación.
     * Convención: si no hay cambio se devuelve {@code this} (así Tablero puede detectar si hubo cambios).
     */
    EstadoCelda siguiente(int vecinosVivos);

    /** Carácter con el que se muestra la celda. */
    char simbolo();
}
