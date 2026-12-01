package ar.unrn;

public class BusquedaBinaria {
    private static void validarOrdenado(int[] a) {
        if (a == null) {
            throw new IllegalArgumentException("El arreglo no puede ser nulo");
        }
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) {
                throw new IllegalArgumentException("El arreglo no está ordenado");
            }
        }
    }

    public static int buscar(int[] ordenado, int objetivo) {
        validarOrdenado(ordenado);
        int lo = 0, hi = ordenado.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (ordenado[mid] == objetivo) return mid;
            if (ordenado[mid] < objetivo) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    public static int primerIndice(int[] ordenado, int objetivo) {
        validarOrdenado(ordenado);
        int lo = 0, hi = ordenado.length - 1;
        int res = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (ordenado[mid] == objetivo) {
                res = mid;
                hi = mid - 1;
            } else if (ordenado[mid] < objetivo) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return res;
    }
}
