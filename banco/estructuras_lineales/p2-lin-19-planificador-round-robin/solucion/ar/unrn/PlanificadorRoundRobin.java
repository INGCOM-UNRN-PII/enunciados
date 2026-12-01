package ar.unrn;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class PlanificadorRoundRobin {
    private final int quantum;
    private final Deque<Proceso> cola = new ArrayDeque<>();

    public PlanificadorRoundRobin(int quantum) {
        if (quantum <= 0) {
            throw new IllegalArgumentException("El quantum debe ser positivo");
        }
        this.quantum = quantum;
    }

    public void agregarProceso(Proceso proceso) {
        if (proceso == null) {
            throw new IllegalArgumentException("El proceso no puede ser nulo");
        }
        cola.addLast(proceso);
    }

    public List<String> ejecutarTodo() {
        List<String> traza = new ArrayList<>();
        while (!cola.isEmpty()) {
            Proceso actual = cola.pollFirst();
            traza.add(actual.id());
            actual.consumir(quantum);
            if (actual.tiempoRestante() > 0) {
                cola.addLast(actual);
            }
        }
        return List.copyOf(traza);
    }

    public int pendientes() {
        return cola.size();
    }
}
