package ar.unrn;

public class ValidadorCuit {
    private static final int[] PESOS = {5, 4, 3, 2, 7, 6, 5, 4, 3, 2};

    private static String extraerDigitosSiFormatoValido(String cuit) {
        if (cuit == null) return null;
        if (cuit.matches("\\d{11}")) {
            return cuit;
        }
        if (cuit.matches("\\d{2}-\\d{8}-\\d")) {
            return cuit.replace("-", "");
        }
        return null;
    }

    public static boolean esCuitValido(String cuit) {
        String d = extraerDigitosSiFormatoValido(cuit);
        if (d == null) return false;
        int suma = 0;
        for (int i = 0; i < 10; i++) {
            suma += (d.charAt(i) - '0') * PESOS[i];
        }
        int dv = 11 - (suma % 11);
        if (dv == 11) dv = 0;
        else if (dv == 10) dv = 9;
        return dv == (d.charAt(10) - '0');
    }

    public static String formatearCuit(String cuit) {
        if (!esCuitValido(cuit)) {
            throw new IllegalArgumentException("CUIT inválido: " + cuit);
        }
        String d = extraerDigitosSiFormatoValido(cuit);
        return d.substring(0, 2) + "-" + d.substring(2, 10) + "-" + d.substring(10);
    }
}
