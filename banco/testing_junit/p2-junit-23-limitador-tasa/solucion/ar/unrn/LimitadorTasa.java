package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class LimitadorTasa {
    private final RelojMillis reloj;
    private final int maxPeticiones;
    private final long ventanaMs;
    private final Map<String, Deque<Long>> historial = new HashMap<>();

    public LimitadorTasa(RelojMillis reloj, int maxPeticiones, long ventanaMs) {
        if (reloj == null || maxPeticiones < 1 || ventanaMs < 1) {
            throw new IllegalArgumentException("Parámetros inválidos para LimitadorTasa");
        }
        this.reloj = reloj;
        this.maxPeticiones = maxPeticiones;
        this.ventanaMs = ventanaMs;
    }

    public boolean permitir(String cliente) {
        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("El identificador de cliente es obligatorio");
        }
        long ahora = reloj.millis();
        Deque<Long> marcas = historial.computeIfAbsent(cliente, k -> new ArrayDeque<>());
        long limite = ahora - ventanaMs;
        while (!marcas.isEmpty() && marcas.peekFirst() <= limite) {
            marcas.pollFirst();
        }
        if (marcas.size() < maxPeticiones) {
            marcas.addLast(ahora);
            return true;
        }
        return false;
    }
}
