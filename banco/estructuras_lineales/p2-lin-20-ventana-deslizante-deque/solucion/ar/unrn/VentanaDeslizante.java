package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;

public class VentanaDeslizante {
    public static int[] maximosEnVentana(int[] datos, int k) {
        if (datos == null || k <= 0) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        if (datos.length == 0) {
            return new int[0];
        }
        if (k > datos.length) {
            throw new IllegalArgumentException("La ventana excede el tamaño del arreglo");
        }

        int n = datos.length;
        int[] resultado = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() && datos[deque.peekLast()] <= datos[i]) {
                deque.pollLast();
            }
            deque.addLast(i);
            if (i >= k - 1) {
                resultado[i - k + 1] = datos[deque.peekFirst()];
            }
        }
        return resultado;
    }
}
