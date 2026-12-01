package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class Paginador<T> {
    private final List<T> elementos;
    private final int tamanioPagina;

    public Paginador(List<T> elementos, int tamanioPagina) {
        if (elementos == null || tamanioPagina < 1) {
            throw new IllegalArgumentException("Elementos no nulos y tamaño de página >= 1");
        }
        this.elementos = new ArrayList<>(elementos);
        this.tamanioPagina = tamanioPagina;
    }

    public int totalPaginas() {
        if (elementos.isEmpty()) {
            return 0;
        }
        return (elementos.size() + tamanioPagina - 1) / tamanioPagina;
    }

    public Pagina<T> obtenerPagina(int numeroPagina) {
        int totalPags = totalPaginas();
        if (elementos.isEmpty()) {
            if (numeroPagina != 0) {
                throw new IllegalArgumentException("Número de página inválido para lista vacía");
            }
            return new Pagina<>(List.of(), 0, tamanioPagina, 0, 0);
        }
        if (numeroPagina < 0 || numeroPagina >= totalPags) {
            throw new IllegalArgumentException("Número de página fuera de rango: " + numeroPagina);
        }
        int desde = numeroPagina * tamanioPagina;
        int hasta = Math.min(desde + tamanioPagina, elementos.size());
        return new Pagina<>(elementos.subList(desde, hasta), numeroPagina, tamanioPagina, elementos.size(), totalPags);
    }
}
