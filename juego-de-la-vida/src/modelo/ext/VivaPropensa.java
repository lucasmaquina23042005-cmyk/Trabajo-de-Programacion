package modelo.ext;

import java.util.Random;

import modelo.FabricaEstados;
import modelo.EstadoCelda;
import modelo.Viva;

/**
 * Celda viva que puede enfermarse con una probabilidad del 25%.
 * Si no se enferma, evoluciona como una Viva normal (se reutiliza el comportamiento con super).
 * Extiende Viva sin modificarla.
 */
public class VivaPropensa extends Viva {
    private static final double PROBABILIDAD_ENFERMAR = 0.25;
    private final Random azar;

    public VivaPropensa(FabricaEstados fabrica, Random azar) {
        super(fabrica);
        this.azar = azar;
    }

    @Override
    public EstadoCelda siguiente(int vecinosVivos) {
        if (azar.nextDouble() < PROBABILIDAD_ENFERMAR) {
            return new Enferma(fabrica);
        }
        return super.siguiente(vecinosVivos);
    }
}
