package modelo.ext;

import java.util.Random;

import modelo.EstadoCelda;
import modelo.FabricaEstados;
import modelo.Muerta;

/**
 * Fábrica de la extensión: toda celda viva (inicial o nacida durante el juego) es "propensa" a enfermarse.
 * Se inyecta el Random para poder reproducir/testear las simulaciones con una semilla.
 */
public class FabricaConEnfermedad implements FabricaEstados {
    private final Random azar;

    public FabricaConEnfermedad(Random azar) {
        this.azar = azar;
    }

    @Override
    public EstadoCelda viva() {
        return new VivaPropensa(this, azar);
    }

    @Override
    public EstadoCelda muerta() {
        return new Muerta(this);
    }
}
