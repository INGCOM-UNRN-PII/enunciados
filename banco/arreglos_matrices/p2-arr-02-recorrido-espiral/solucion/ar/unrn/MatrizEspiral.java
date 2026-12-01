package ar.unrn;

public class MatrizEspiral {
    public static int[] recorrerEspiral(int[][] matriz) {
        if (matriz == null || matriz.length == 0 || matriz[0] == null || matriz[0].length == 0) {
            throw new IllegalArgumentException("Matriz inválida");
        }
        int filas = matriz.length;
        int cols = matriz[0].length;
        for (int[] f : matriz) {
            if (f == null || f.length != cols) {
                throw new IllegalArgumentException("Matriz irregular");
            }
        }
        int[] res = new int[filas * cols];
        int idx = 0;
        int top = 0, bottom = filas - 1, left = 0, right = cols - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) res[idx++] = matriz[top][c];
            top++;
            for (int f = top; f <= bottom; f++) res[idx++] = matriz[f][right];
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) res[idx++] = matriz[bottom][c];
                bottom--;
            }
            if (left <= right) {
                for (int f = bottom; f >= top; f--) res[idx++] = matriz[f][left];
                left++;
            }
        }
        return res;
    }

    public static int[][] generarEspiral(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser positivo");
        }
        int[][] m = new int[n][n];
        int val = 1;
        int top = 0, bottom = n - 1, left = 0, right = n - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) m[top][c] = val++;
            top++;
            for (int f = top; f <= bottom; f++) m[f][right] = val++;
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) m[bottom][c] = val++;
                bottom--;
            }
            if (left <= right) {
                for (int f = bottom; f >= top; f--) m[f][left] = val++;
                left++;
            }
        }
        return m;
    }
}
