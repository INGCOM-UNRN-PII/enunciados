package ar.unrn;

import java.util.List;

public final class Pagina<T> {
    private final List<T> contenido;
    private final int numeroPagina;
    private final int tamanioPagina;
    private final int totalElementos;
    private final int totalPaginas;

    public Pagina(List<T> contenido, int numeroPagina, int tamanioPagina, int totalElementos, int totalPaginas) {
        this.contenido = List.copyOf(contenido);
        this.numeroPagina = numeroPagina;
        this.tamanioPagina = tamanioPagina;
        this.totalElementos = totalElementos;
        this.totalPaginas = totalPaginas;
    }

    public List<T> contenido() {
        return contenido;
    }

    public int numeroPagina() {
        return numeroPagina;
    }

    public int tamanioPagina() {
        return tamanioPagina;
    }

    public int totalElementos() {
        return totalElementos;
    }

    public int totalPaginas() {
        return totalPaginas;
    }

    public boolean tieneSiguiente() {
        return numeroPagina + 1 < totalPaginas;
    }

    public boolean tieneAnterior() {
        return numeroPagina > 0;
    }
}
