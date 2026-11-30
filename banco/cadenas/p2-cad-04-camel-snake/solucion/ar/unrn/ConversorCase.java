package ar.unrn;

import java.util.Locale;

public class ConversorCase {
    public static String camelASnake(String camel) {
        if (camel == null || camel.isBlank()) {
            throw new IllegalArgumentException("Cadena vacía");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < camel.length(); i++) {
            char c = camel.charAt(i);
            if (Character.isUpperCase(c)) {
                if (i > 0) {
                    sb.append('_');
                }
                sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static String snakeACamel(String snake) {
        if (snake == null || snake.isBlank()) {
            throw new IllegalArgumentException("Cadena vacía");
        }
        String[] partes = snake.split("_");
        StringBuilder sb = new StringBuilder();
        for (String p : partes) {
            if (p.isEmpty()) {
                continue;
            }
            String lower = p.toLowerCase(Locale.ROOT);
            if (sb.length() == 0) {
                sb.append(lower);
            } else {
                sb.append(Character.toUpperCase(lower.charAt(0))).append(lower.substring(1));
            }
        }
        if (sb.length() == 0) {
            throw new IllegalArgumentException("Sin palabras válidas");
        }
        return sb.toString();
    }
}
