package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;

public class EvaluadorPostfijo {
    public int evaluar(String expresion) {
        if (expresion == null || expresion.isBlank()) {
            throw new IllegalArgumentException("La expresión no puede estar vacía");
        }
        Deque<Integer> pila = new ArrayDeque<>();
        String[] tokens = expresion.trim().split("\s+");

        for (String token : tokens) {
            if (esOperador(token)) {
                if (pila.size() < 2) {
                    throw new IllegalArgumentException("Faltan operandos para el operador: " + token);
                }
                int b = pila.pop();
                int a = pila.pop();
                pila.push(aplicar(a, b, token));
            } else {
                try {
                    pila.push(Integer.parseInt(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Token inválido: " + token, e);
                }
            }
        }

        if (pila.size() != 1) {
            throw new IllegalArgumentException("Expresión mal formada: sobran operandos");
        }
        return pila.pop();
    }

    private boolean esOperador(String token) {
        return "+".equals(token) || "-".equals(token) || "*".equals(token) || "/".equals(token);
    }

    private int aplicar(int a, int b, String op) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) {
                    throw new IllegalArgumentException("División por cero");
                }
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Operador desconocido: " + op);
        };
    }
}
