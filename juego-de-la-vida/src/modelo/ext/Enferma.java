package modelo.ext;

import modelo.EstadoCelda;
import modelo.FabricaEstados;

/** Celda enferma (se considera viva): en la siguiente generación muere sí o sí. */
public class Enferma implements EstadoCelda {
    private final FabricaEstados fabrica;

    public Enferma(FabricaEstados fabrica) {
        this.fabrica = fabrica;
    }

    @Override
    public boolean estaViva() {
        return true;
    }

    @Override
    public EstadoCelda siguiente(int vecinosVivos) {
        return fabrica.muerta();
    }

    @Override
    public char simbolo() {
        return 'E';
    }
}
