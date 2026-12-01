package ar.unrn;

public class DiferenciaLinea {
    private final int numeroLinea;
    private final String lineaIzquierda;
    private final String lineaDerecha;

    public DiferenciaLinea(int numeroLinea, String lineaIzquierda, String lineaDerecha) {
        this.numeroLinea = numeroLinea;
        this.lineaIzquierda = lineaIzquierda;
        this.lineaDerecha = lineaDerecha;
    }

    public int numeroLinea() {
        return numeroLinea;
    }

    public String lineaIzquierda() {
        return lineaIzquierda;
    }

    public String lineaDerecha() {
        return lineaDerecha;
    }
}
