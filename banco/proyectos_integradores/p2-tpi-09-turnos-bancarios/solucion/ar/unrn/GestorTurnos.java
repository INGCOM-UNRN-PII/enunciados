package ar.unrn;

import java.util.Comparator;
import java.util.Optional;
import java.util.PriorityQueue;

public class GestorTurnos {
    private static final class Entrada {
        final Turno turno;
        final long secuencia;

        Entrada(Turno turno, long secuencia) {
            this.turno = turno;
            this.secuencia = secuencia;
        }
    }

    private final PriorityQueue<Entrada> cola = new PriorityQueue<>(
            Comparator.comparingInt((Entrada e) -> e.turno.prioridad().nivel()).reversed()
                    .thenComparingLong(e -> e.secuencia));
    private long secuencia = 0;
    private int atendidos = 0;

    public Turno emitirTurno(PrioridadTurno prioridad) {
        if (prioridad == null) {
            throw new IllegalArgumentException("Prioridad nula");
        }
        secuencia++;
        Turno turno = new Turno("T-" + secuencia, prioridad);
        cola.add(new Entrada(turno, secuencia));
        return turno;
    }

    public Optional<Turno> atenderSiguiente() {
        Entrada e = cola.poll();
        if (e == null) {
            return Optional.empty();
        }
        atendidos++;
        return Optional.of(e.turno);
    }

    public int enEspera() {
        return cola.size();
    }

    public int atendidosTotal() {
        return atendidos;
    }
}
