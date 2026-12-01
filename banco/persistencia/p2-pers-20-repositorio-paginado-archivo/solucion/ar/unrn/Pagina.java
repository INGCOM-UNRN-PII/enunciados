package ar.unrn;

import java.util.List;

public record Pagina<T>(int numeroPagina, int tamanioPagina, List<T> elementos, boolean tieneSiguiente) {
}
