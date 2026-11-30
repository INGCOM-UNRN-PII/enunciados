package ar.unrn;

public class NumerosRomanos {
    private static final int[] VALORES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] SIMBOLOS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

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
}
