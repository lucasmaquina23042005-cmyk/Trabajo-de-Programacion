package modelo;

/**
 * Una celda del tablero. No tiene lógica de reglas: delega todo en su {@link EstadoCelda}.
 * Trabaja en dos fases (calcular / aplicar) para que todas las celdas se calculen
 * con el estado de la generación actual.
 */
public class Celda {
    private EstadoCelda estado;
    private EstadoCelda proximo;

    public Celda(EstadoCelda estadoInicial) {
        this.estado = estadoInicial;
        this.proximo = estadoInicial;
    }

    /** Fase 1: calcula el próximo estado SIN modificar el actual. */
    public void calcularProximo(int vecinosVivos) {
        proximo = estado.siguiente(vecinosVivos);
    }

    /** Indica si el próximo estado calculado es distinto del actual. */
    public boolean cambiara() {
        return proximo != estado;
    }

    /** Fase 2: pasa a la nueva generación. */
    public void aplicar() {
        estado = proximo;
    }

    public boolean estaViva() {
        return estado.estaViva();
    }

    public char simbolo() {
        return estado.simbolo();
    }
}
