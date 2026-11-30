package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;

public class HistorialNavegador {
    private final Deque<String> pilaAtras = new ArrayDeque<>();
    private final Deque<String> pilaAdelante = new ArrayDeque<>();
    private String actual;

    public HistorialNavegador(String urlInicial) {
        validarUrl(urlInicial);
        this.actual = urlInicial;
    }

    public void visitar(String url) {
        validarUrl(url);
        pilaAtras.push(actual);
        actual = url;
        pilaAdelante.clear();
    }

    public String atras() {
        if (!puedeIrAtras()) {
            throw new IllegalStateException("No hay páginas anteriores");
        }
        pilaAdelante.push(actual);
        actual = pilaAtras.pop();
        return actual;
    }

    public String adelante() {
        if (!puedeIrAdelante()) {
            throw new IllegalStateException("No hay páginas siguientes");
        }
        pilaAtras.push(actual);
        actual = pilaAdelante.pop();
        return actual;
    }

    public String urlActual() {
        return actual;
    }

    public boolean puedeIrAtras() {
        return !pilaAtras.isEmpty();
    }

    public boolean puedeIrAdelante() {
        return !pilaAdelante.isEmpty();
    }

    private void validarUrl(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("La URL no puede ser vacía");
        }
    }
}
