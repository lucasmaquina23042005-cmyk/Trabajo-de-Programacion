package modelo;

/**
 * Punto de extensión: los estados NO hacen "new" de otros estados, se los piden a una fábrica.
 * Así se puede cambiar qué clase concreta representa "viva" sin modificar las clases existentes
 * (por ejemplo, para que las celdas que nacen puedan enfermarse).
 */
public interface FabricaEstados {
    EstadoCelda viva();

    EstadoCelda muerta();
}
