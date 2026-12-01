package ar.unrn;

public class AnalisisMatriz {
    private static void validarCuadrada(int[][] m) {
        if (m == null || m.length == 0) {
            throw new IllegalArgumentException("Matriz nula o vacía");
        }
        int n = m.length;
        for (int[] fila : m) {
            if (fila == null || fila.length != n) {
                throw new IllegalArgumentException("La matriz debe ser cuadrada");
            }
        }
    }

    public static boolean esSimetrica(int[][] m) {
        validarCuadrada(m);
        int n = m.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (m[i][j] != m[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean esIdentidad(int[][] m) {
        validarCuadrada(m);
        int n = m.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int esperado = (i == j) ? 1 : 0;
                if (m[i][j] != esperado) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int traza(int[][] m) {
        validarCuadrada(m);
        int suma = 0;
        for (int i = 0; i < m.length; i++) {
            suma += m[i][i];
        }
        return suma;
    }
}
