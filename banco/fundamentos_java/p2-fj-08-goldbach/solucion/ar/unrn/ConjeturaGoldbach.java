package ar.unrn;

public class ConjeturaGoldbach {
    private static boolean esPrimo(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static int[] descomponer(int par) {
        if (par <= 2 || par % 2 != 0) {
            throw new IllegalArgumentException("Debe ser un número par mayor que 2");
        }
        for (int p = 2; p <= par / 2; p++) {
            if (esPrimo(p) && esPrimo(par - p)) {
                return new int[]{p, par - p};
            }
        }
        throw new IllegalStateException("No se encontró descomposición para " + par);
    }
}
