package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

public class HistorialComandos {
    private final Deque<Comando> undoStack = new ArrayDeque<>();
    private final Deque<Comando> redoStack = new ArrayDeque<>();

    public void ejecutar(Comando cmd) {
        Objects.requireNonNull(cmd);
        cmd.ejecutar();
        undoStack.push(cmd);
        redoStack.clear();
    }

    public boolean deshacer() {
        if (undoStack.isEmpty()) return false;
        Comando cmd = undoStack.pop();
        cmd.deshacer();
        redoStack.push(cmd);
        return true;
    }

    public boolean rehacer() {
        if (redoStack.isEmpty()) return false;
        Comando cmd = redoStack.pop();
        cmd.ejecutar();
        undoStack.push(cmd);
        return true;
    }
}
