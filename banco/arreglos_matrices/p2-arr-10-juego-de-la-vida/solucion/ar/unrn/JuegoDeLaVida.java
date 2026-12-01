package ar.unrn;

public class JuegoDeLaVida {
    private static void validar(boolean[][] tablero) {
        if (tablero == null || tablero.length == 0 || tablero[0] == null || tablero[0].length == 0) {
            throw new IllegalArgumentException("Tablero nulo o vacío");
        }
        int cols = tablero[0].length;
        for (boolean[] f : tablero) {
            if (f == null || f.length != cols) {
                throw new IllegalArgumentException("Tablero irregular");
            }
        }
    }

    public static int contarVecinasVivas(boolean[][] tablero, int fila, int col) {
        validar(tablero);
        int filas = tablero.length;
        int cols = tablero[0].length;
        if (fila < 0 || fila >= filas || col < 0 || col >= cols) {
            throw new IllegalArgumentException("Coordenada fuera de rango");
        }
        int vivas = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) continue;
                int nf = fila + df;
                int nc = col + dc;
                if (nf >= 0 && nf < filas && nc >= 0 && nc < cols && tablero[nf][nc]) {
                    vivas++;
                }
            }
        }
        return vivas;
    }

    public static boolean[][] siguienteGeneracion(boolean[][] tablero) {
        validar(tablero);
        int filas = tablero.length;
        int cols = tablero[0].length;
        boolean[][] sig = new boolean[filas][cols];
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < cols; c++) {
                int v = contarVecinasVivas(tablero, f, c);
                if (tablero[f][c]) {
                    sig[f][c] = (v == 2 || v == 3);
                } else {
                    sig[f][c] = (v == 3);
                }
            }
        }
        return sig;
    }
}
