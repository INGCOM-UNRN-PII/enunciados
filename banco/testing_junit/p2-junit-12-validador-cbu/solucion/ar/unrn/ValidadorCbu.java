package ar.unrn;

public class ValidadorCbu {
    private static final int[] PESOS_B1 = {7, 1, 3, 9, 7, 1, 3};
    private static final int[] PESOS_B2 = {3, 9, 7, 1, 3, 9, 7, 1, 3, 9, 7, 1, 3};

    public static boolean esValido(String cbu) {
        if (cbu == null || !cbu.matches("^[0-9]{22}$")) {
            return false;
        }
        return validarBloque(cbu, 0, PESOS_B1, 7) && validarBloque(cbu, 8, PESOS_B2, 21);
    }

    private static boolean validarBloque(String cbu, int inicio, int[] pesos, int posVerificador) {
        int suma = 0;
        for (int i = 0; i < pesos.length; i++) {
            suma += (cbu.charAt(inicio + i) - '0') * pesos[i];
        }
        int esperado = (10 - (suma % 10)) % 10;
        int real = cbu.charAt(posVerificador) - '0';
        return esperado == real;
    }
}
