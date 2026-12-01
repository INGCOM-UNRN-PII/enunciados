package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;

public class EditorTexto {
    private final Deque<Character> izquierda = new ArrayDeque<>();
    private final Deque<Character> derecha = new ArrayDeque<>();

    public void escribir(char c) {
        izquierda.push(c);
    }

    public boolean borrar() {
        if (izquierda.isEmpty()) {
            return false;
        }
        izquierda.pop();
        return true;
    }

    public boolean moverIzquierda() {
        if (izquierda.isEmpty()) {
            return false;
        }
        derecha.push(izquierda.pop());
        return true;
    }

    public boolean moverDerecha() {
        if (derecha.isEmpty()) {
            return false;
        }
        izquierda.push(derecha.pop());
        return true;
    }

    public int posicionCursor() {
        return izquierda.size();
    }

    public String contenido() {
        StringBuilder sb = new StringBuilder(izquierda.size() + derecha.size());
        var it = izquierda.descendingIterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        for (char c : derecha) {
            sb.append(c);
        }
        return sb.toString();
    }
}
