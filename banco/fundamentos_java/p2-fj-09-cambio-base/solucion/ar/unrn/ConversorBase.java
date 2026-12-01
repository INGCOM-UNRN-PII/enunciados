package ar.unrn;

public class ConversorBase {
    private static final String DIGITOS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static String aBase(int numero, int base) {
        if (base < 2 || base > 36) {
            throw new IllegalArgumentException("Base fuera de rango [2..36]: " + base);
        }
        if (numero == 0) {
            return "0";
        }
        boolean negativo = numero < 0;
        long n = negativo ? -(long) numero : numero;
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            int resto = (int) (n % base);
            sb.append(DIGITOS.charAt(resto));
            n /= base;
        }
        if (negativo) {
            sb.append('-');
        }
        return sb.reverse().toString();
    }

    public static int desdeBase(String texto, int base) {
        if (base < 2 || base > 36) {
            throw new IllegalArgumentException("Base fuera de rango [2..36]: " + base);
        }
        if (texto == null) {
            throw new IllegalArgumentException("Texto nulo");
        }
        String s = texto.trim().toUpperCase();
        if (s.isEmpty() || s.equals("-")) {
            throw new IllegalArgumentException("Texto vacío");
        }
        int idx = 0;
        boolean negativo = false;
        if (s.charAt(0) == '-') {
            negativo = true;
            idx = 1;
        }
        long acum = 0;
        for (int i = idx; i < s.length(); i++) {
            int val = DIGITOS.indexOf(s.charAt(i));
            if (val < 0 || val >= base) {
                throw new IllegalArgumentException("Dígito inválido para base " + base + ": " + s.charAt(i));
            }
            acum = acum * base + val;
            if (!negativo && acum > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Overflow");
            }
            if (negativo && -acum < Integer.MIN_VALUE) {
                throw new IllegalArgumentException("Overflow");
            }
        }
        return (int) (negativo ? -acum : acum);
    }
}
