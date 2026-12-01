package ar.unrn;

public class Impresora {
    private final int capacidadHojas;
    private int hojasDisponibles;
    private int nivelTinta;
    private boolean atascada;
    private int totalPaginasImpresas;

    public Impresora(int capacidadHojas) {
        if (capacidadHojas <= 0) {
            throw new IllegalArgumentException("La capacidad de hojas debe ser positiva");
        }
        this.capacidadHojas = capacidadHojas;
        this.hojasDisponibles = 0;
        this.nivelTinta = 100;
        this.atascada = false;
        this.totalPaginasImpresas = 0;
    }

    public void cargarHojas(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad de hojas debe ser positiva");
        }
        hojasDisponibles = Math.min(capacidadHojas, hojasDisponibles + cantidad);
    }

    public void recargarTinta(int porcentaje) {
        if (porcentaje <= 0) {
            throw new IllegalArgumentException("El porcentaje de recarga debe ser positivo");
        }
        nivelTinta = Math.min(100, nivelTinta + porcentaje);
    }

    public void imprimir(int paginas) {
        if (paginas <= 0) {
            throw new IllegalArgumentException("La cantidad de páginas debe ser positiva");
        }
        if (atascada) {
            throw new IllegalStateException("La impresora está atascada");
        }
        if (hojasDisponibles < paginas || nivelTinta < paginas) {
            throw new IllegalStateException("Insumos insuficientes para imprimir");
        }
        hojasDisponibles -= paginas;
        nivelTinta -= paginas;
        totalPaginasImpresas += paginas;
    }

    public void simularAtasco() {
        this.atascada = true;
    }

    public void desatascar() {
        this.atascada = false;
    }

    public boolean estaAtascada() {
        return atascada;
    }

    public int hojasDisponibles() {
        return hojasDisponibles;
    }

    public int nivelTinta() {
        return nivelTinta;
    }

    public int totalPaginasImpresas() {
        return totalPaginasImpresas;
    }
}
