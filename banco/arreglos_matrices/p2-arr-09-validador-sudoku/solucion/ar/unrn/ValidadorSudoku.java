package ar.unrn;

public class ValidadorSudoku {
    private static void validarDimension(int[][] tablero) {
        if (tablero == null || tablero.length != 9) {
            throw new IllegalArgumentException("El tablero debe ser 9x9");
        }
        for (int[] f : tablero) {
            if (f == null || f.length != 9) {
                throw new IllegalArgumentException("El tablero debe ser 9x9");
            }
        }
    }

    public static boolean esFilaValida(int[][] tablero, int fila) {
        validarDimension(tablero);
        if (fila < 0 || fila >= 9) {
            throw new IllegalArgumentException("Fila fuera de rango");
        }
        boolean[] visto = new boolean[10];
        for (int c = 0; c < 9; c++) {
            int v = tablero[fila][c];
            if (v < 0 || v > 9) return false;
            if (v != 0) {
                if (visto[v]) return false;
                visto[v] = true;
            }
        }
        return true;
    }

    public static boolean esColumnaValida(int[][] tablero, int col) {
        validarDimension(tablero);
        if (col < 0 || col >= 9) {
            throw new IllegalArgumentException("Columna fuera de rango");
        }
        boolean[] visto = new boolean[10];
        for (int f = 0; f < 9; f++) {
            int v = tablero[f][col];
            if (v < 0 || v > 9) return false;
            if (v != 0) {
                if (visto[v]) return false;
                visto[v] = true;
            }
        }
        return true;
    }

    public static boolean esSubcuadriculaValida(int[][] tablero, int filaInicio, int colInicio) {
        validarDimension(tablero);
        if (filaInicio < 0 || filaInicio > 6 || filaInicio % 3 != 0 ||
            colInicio < 0 || colInicio > 6 || colInicio % 3 != 0) {
            throw new IllegalArgumentException("Inicio de subcuadrícula inválido");
        }
        boolean[] visto = new boolean[10];
        for (int f = filaInicio; f < filaInicio + 3; f++) {
            for (int c = colInicio; c < colInicio + 3; c++) {
                int v = tablero[f][c];
                if (v < 0 || v > 9) return false;
                if (v != 0) {
                    if (visto[v]) return false;
                    visto[v] = true;
                }
            }
        }
        return true;
    }

    public static boolean esTableroValido(int[][] tablero) {
        validarDimension(tablero);
        for (int i = 0; i < 9; i++) {
            if (!esFilaValida(tablero, i) || !esColumnaValida(tablero, i)) {
                return false;
            }
        }
        for (int f = 0; f < 9; f += 3) {
            for (int c = 0; c < 9; c += 3) {
                if (!esSubcuadriculaValida(tablero, f, c)) {
                    return false;
                }
            }
        }
        return true;
    }
}
