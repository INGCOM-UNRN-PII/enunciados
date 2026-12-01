package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;

public class VentanaDeslizante {
    private static void validar(int[] datos, int k) {
        if (datos == null || datos.length == 0 || k < 1 || k > datos.length) {
            throw new IllegalArgumentException("Datos o tamaño de ventana inválidos");
        }
    }

    public static int[] maximoPorVentana(int[] datos, int k) {
        validar(datos, k);
        int n = datos.length;
        int[] res = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }
            while (!dq.isEmpty() && datos[dq.peekLast()] <= datos[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);
            if (i >= k - 1) {
                res[i - k + 1] = datos[dq.peekFirst()];
            }
        }
        return res;
    }

    public static int sumaMaximaVentana(int[] datos, int k) {
        validar(datos, k);
        int sumaActual = 0;
        for (int i = 0; i < k; i++) {
            sumaActual += datos[i];
        }
        int maxSuma = sumaActual;
        for (int i = k; i < datos.length; i++) {
            sumaActual += datos[i] - datos[i - k];
            if (sumaActual > maxSuma) {
                maxSuma = sumaActual;
            }
        }
        return maxSuma;
    }
}
