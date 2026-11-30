package ar.unrn;

import java.util.LinkedList;

public class ColaPrioridadTurnos {
    private final LinkedList<Turno> turnos = new LinkedList<>();

    public void encolar(Turno turno) {
        if (turno == null) {
            throw new IllegalArgumentException("El turno no puede ser nulo");
        }
        int pos = 0;
        for (Turno existente : turnos) {
            if (turno.prioridad() < existente.prioridad()) {
                break;
            }
            pos++;
        }
        turnos.add(pos, turno);
    }

    public Turno atenderSiguiente() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay turnos pendientes");
        }
        return turnos.removeFirst();
    }

    public Turno verSiguiente() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay turnos pendientes");
        }
        return turnos.getFirst();
    }

    public int tamanio() {
        return turnos.size();
    }

    public boolean estaVacia() {
        return turnos.isEmpty();
    }
}
