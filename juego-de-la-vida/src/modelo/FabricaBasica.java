package modelo;

/** Fábrica de la solución base: solo estados Viva y Muerta. */
public class FabricaBasica implements FabricaEstados {
    @Override
    public EstadoCelda viva() {
        return new Viva(this);
    }

    @Override
    public EstadoCelda muerta() {
        return new Muerta(this);
    }
}
