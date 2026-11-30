package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidadorBalanceo {
    public static boolean estaBalanceado(String expresion) {
        if (expresion == null) {
            return false;
        }
        Deque<Character> pila = new ArrayDeque<>();
        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                pila.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (pila.isEmpty()) {
                    return false;
                }
                char apertura = pila.pop();
                if (!coinciden(apertura, c)) {
                    return false;
                }
            }
        }
        return pila.isEmpty();
    }

    private static boolean coinciden(char a, char b) {
        return (a == '(' && b == ')') || (a == '[' && b == ']') || (a == '{' && b == '}');
    }
}
