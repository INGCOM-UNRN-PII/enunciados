package ar.unrn;

import java.util.Map;

public class ConversorRomanos {
    private static final int[] VALORES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] SIMBOLOS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
    private static final Map<Character, Integer> MAPA = Map.of(
        'I', 1, 'V', 5, 'X', 10, 'L', 50, 'C', 100, 'D', 500, 'M', 1000
    );

    public static String aRomano(int numero) {
        if (numero < 1 || numero > 3999) {
            throw new IllegalArgumentException("Número fuera de rango [1, 3999]: " + numero);
        }
        StringBuilder sb = new StringBuilder();
        int restante = numero;
        for (int i = 0; i < VALORES.length; i++) {
            while (restante >= VALORES[i]) {
                sb.append(SIMBOLOS[i]);
                restante -= VALORES[i];
            }
        }
        return sb.toString();
    }

    public static int aArabigo(String romano) {
        if (romano == null || romano.isBlank()) {
            throw new IllegalArgumentException("Romano obligatorio");
        }
        String s = romano.trim().toUpperCase();
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            Integer actual = MAPA.get(s.charAt(i));
            if (actual == null) {
                throw new IllegalArgumentException("Carácter inválido: " + s);
            }
            if (i + 1 < s.length()) {
                Integer siguiente = MAPA.get(s.charAt(i + 1));
                if (siguiente == null) {
                    throw new IllegalArgumentException("Carácter inválido: " + s);
                }
                if (actual < siguiente) {
                    total -= actual;
                    continue;
                }
            }
            total += actual;
        }
        if (total < 1 || total > 3999 || !aRomano(total).equals(s)) {
            throw new IllegalArgumentException("Forma romana no canónica: " + romano);
        }
        return total;
    }
}
