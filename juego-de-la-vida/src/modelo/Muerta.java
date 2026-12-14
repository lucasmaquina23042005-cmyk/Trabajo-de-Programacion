package modelo;

/** Celda muerta: con exactamente 3 vecinos vivos nace (reproducción). */
public class Muerta implements EstadoCelda {
    private final FabricaEstados fabrica;

    public Muerta(FabricaEstados fabrica) {
        this.fabrica = fabrica;
    }

    @Override
    public boolean estaViva() {
        return false;
    }

    @Override
    public EstadoCelda siguiente(int vecinosVivos) {
        return (vecinosVivos == 3) ? fabrica.viva() : this;
    }

    @Override
    public char simbolo() {
        return '.';
    }
}
