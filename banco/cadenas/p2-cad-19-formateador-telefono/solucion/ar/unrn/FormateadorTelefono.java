package ar.unrn;

public class FormateadorTelefono {
    private static String extraerNacional(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        StringBuilder limpio = new StringBuilder();
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if (Character.isDigit(c)) {
                limpio.append(c);
            } else if (c == '+' && limpio.length() == 0) {
                limpio.append(c);
            } else if (c == ' ' || c == '-' || c == '(' || c == ')') {
                continue;
            } else {
                return null;
            }
        }
        String s = limpio.toString();
        if (s.startsWith("+549")) s = s.substring(4);
        else if (s.startsWith("+54")) s = s.substring(3);
        else if (s.startsWith("549") && s.length() == 13) s = s.substring(3);
        else if (s.startsWith("54") && s.length() == 12) s = s.substring(2);
        else if (s.startsWith("0") && s.length() == 11) s = s.substring(1);

        if (s.length() != 10) {
            return null;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return null;
        }
        return s;
    }

    public static boolean esValido(String raw) {
        return extraerNacional(raw) != null;
    }

    public static String normalizar(String raw) {
        String nac = extraerNacional(raw);
        if (nac == null) {
            throw new IllegalArgumentException("Teléfono inválido: " + raw);
        }
        return "+54 9 " + nac;
    }
}
