package ar.unrn;

public class ValidadorIsbn {
    public static boolean esIsbn10Valido(String isbn) {
        if (isbn == null) {
            return false;
        }
        String limpio = isbn.replace("-", "").replace(" ", "");
        if (limpio.length() != 10) {
            return false;
        }
        int suma = 0;
        for (int i = 0; i < 10; i++) {
            char c = limpio.charAt(i);
            int valor;
            if (i == 9 && (c == 'X' || c == 'x')) {
                valor = 10;
            } else if (c >= '0' && c <= '9') {
                valor = c - '0';
            } else {
                return false;
            }
            suma += (10 - i) * valor;
        }
        return suma % 11 == 0;
    }
}
