package ar.unrn;

public class StockInsuficienteException extends Exception {
    private final int disponible;
    private final int solicitado;

    public StockInsuficienteException(int disponible, int solicitado) {
        super("Stock insuficiente: disponible=" + disponible + ", solicitado=" + solicitado);
        this.disponible = disponible;
        this.solicitado = solicitado;
    }

    public int disponible() { return disponible; }
    public int solicitado() { return solicitado; }
}
