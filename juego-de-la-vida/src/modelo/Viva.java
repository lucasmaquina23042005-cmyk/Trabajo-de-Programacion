package modelo;

/** Celda viva: con 2 o 3 vecinos vivos sobrevive; en otro caso muere (soledad o sobrepoblación). */
public class Viva implements EstadoCelda {
    protected final FabricaEstados fabrica;

    public Viva(FabricaEstados fabrica) {
        this.fabrica = fabrica;
    }

    @Override
    public boolean estaViva() {
        return true;
    }

    @Override
    public EstadoCelda siguiente(int vecinosVivos) {
        return (vecinosVivos == 2 || vecinosVivos == 3) ? this : fabrica.muerta();
    }

    @Override
    public char simbolo() {
        return 'O';
    }
}
