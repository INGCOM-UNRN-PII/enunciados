package ar.unrn;

public class ProductoMatrices {
    private static void validarRectangular(int[][] m) {
        if (m == null || m.length == 0 || m[0] == null || m[0].length == 0) {
            throw new IllegalArgumentException("Matriz nula o vacía");
        }
        int cols = m[0].length;
        for (int[] fila : m) {
            if (fila == null || fila.length != cols) {
                throw new IllegalArgumentException("Matriz irregular");
            }
        }
    }

    public static int[][] multiplicar(int[][] a, int[][] b) {
        validarRectangular(a);
        validarRectangular(b);
        int filasA = a.length;
        int colsA = a[0].length;
        int filasB = b.length;
        int colsB = b[0].length;
        if (colsA != filasB) {
            throw new IllegalArgumentException("Dimensiones incompatibles para producto");
        }
        int[][] c = new int[filasA][colsB];
        for (int i = 0; i < filasA; i++) {
            for (int k = 0; k < colsA; k++) {
                for (int j = 0; j < colsB; j++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return c;
    }
}
