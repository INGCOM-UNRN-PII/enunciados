package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidadorDelimitadores {
    public boolean estaBalanceado(String expresion) {
        if (expresion == null) {
            throw new IllegalArgumentException("La expresión no puede ser nula");
        }
        Deque<Character> pila = new ArrayDeque<>();
        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                pila.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (pila.isEmpty() || !coincide(pila.pop(), c)) {
                    return false;
                }
            }
        }
        return pila.isEmpty();
    }

    private boolean coincide(char apertura, char cierre) {
        return (apertura == '(' && cierre == ')')
                || (apertura == '[' && cierre == ']')
                || (apertura == '{' && cierre == '}');
    }
}
