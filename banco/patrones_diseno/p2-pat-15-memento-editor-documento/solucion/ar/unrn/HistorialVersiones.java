package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.Optional;

public class HistorialVersiones {
    private final Deque<MementoDocumento> pila = new ArrayDeque<>();

    public void guardarSnapshot(MementoDocumento memento) {
        pila.push(Objects.requireNonNull(memento));
    }

    public Optional<MementoDocumento> deshacerUltimo() {
        return pila.isEmpty() ? Optional.empty() : Optional.of(pila.pop());
    }

    public int cantidadSnapshots() {
        return pila.size();
    }
}
