package modelo.ext;

import modelo.EstadoCelda;
import modelo.FabricaEstados;

/** Celda latente (se considera muerta): con exactamente 1 vecino vivo pasa a Viva. */
public class Latente implements EstadoCelda {
    private final FabricaEstados fabrica;

    public Latente(FabricaEstados fabrica) {
        this.fabrica = fabrica;
    }

    @Override
    public boolean estaViva() {
        return false;
    }

    @Override
    public EstadoCelda siguiente(int vecinosVivos) {
        return (vecinosVivos == 1) ? fabrica.viva() : this;
    }

    @Override
    public char simbolo() {
        return 'X';
    }
}
