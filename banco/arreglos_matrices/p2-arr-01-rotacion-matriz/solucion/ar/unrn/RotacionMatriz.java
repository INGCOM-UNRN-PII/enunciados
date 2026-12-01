package ar.unrn;

public class RotacionMatriz {
    private static void validar(int[][] m) {
        if (m == null || m.length == 0 || m[0] == null || m[0].length == 0) {
            throw new IllegalArgumentException("La matriz no puede ser nula ni vacía");
        }
        int cols = m[0].length;
        for (int[] fila : m) {
            if (fila == null || fila.length != cols) {
                throw new IllegalArgumentException("La matriz debe ser rectangular");
            }
        }
    }

    public static int[][] rotar90Horario(int[][] matriz) {
        validar(matriz);
        int filas = matriz.length;
        int cols = matriz[0].length;
        int[][] res = new int[cols][filas];
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < cols; c++) {
                res[c][filas - 1 - f] = matriz[f][c];
            }
        }
        return res;
    }

    public static int[][] rotar90Antihorario(int[][] matriz) {
        validar(matriz);
        int filas = matriz.length;
        int cols = matriz[0].length;
        int[][] res = new int[cols][filas];
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < cols; c++) {
                res[cols - 1 - c][f] = matriz[f][c];
            }
        }
        return res;
    }
}
