package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;

public class VerificadorPalindromo {
    public static boolean esPalindromo(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }
        Deque<Character> pila = new ArrayDeque<>();
        Deque<Character> cola = new ArrayDeque<>();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                char norm = Character.toLowerCase(c);
                pila.push(norm);
                cola.addLast(norm);
            }
        }
        while (!pila.isEmpty()) {
            if (!pila.pop().equals(cola.pollFirst())) {
                return false;
            }
        }
        return true;
    }
}
