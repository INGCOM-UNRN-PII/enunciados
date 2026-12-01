package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class TokenizadorExpresiones {
    public static List<String> tokenizar(String expresion) {
        if (expresion == null) {
            throw new IllegalArgumentException("Expresión nula");
        }
        List<String> tokens = new ArrayList<>();
        int i = 0;
        int n = expresion.length();
        while (i < n) {
            char c = expresion.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
            } else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '(' || c == ')') {
                tokens.add(String.valueOf(c));
                i++;
            } else if (Character.isDigit(c)) {
                int inicio = i;
                boolean tienePunto = false;
                while (i < n) {
                    char cur = expresion.charAt(i);
                    if (Character.isDigit(cur)) {
                        i++;
                    } else if (cur == '.') {
                        if (tienePunto) {
                            throw new IllegalArgumentException("Número con múltiples puntos");
                        }
                        tienePunto = true;
                        i++;
                        if (i >= n || !Character.isDigit(expresion.charAt(i))) {
                            throw new IllegalArgumentException("Punto decimal sin dígitos posteriores");
                        }
                    } else {
                        break;
                    }
                }
                tokens.add(expresion.substring(inicio, i));
            } else {
                throw new IllegalArgumentException("Carácter inválido: " + c);
            }
        }
        return List.copyOf(tokens);
    }
}
