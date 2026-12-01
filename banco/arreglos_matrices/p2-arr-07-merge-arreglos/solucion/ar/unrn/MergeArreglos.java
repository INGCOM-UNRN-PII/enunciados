package ar.unrn;

import java.util.Arrays;

public class MergeArreglos {
    private static void validarOrdenado(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Arreglo nulo");
        }
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                throw new IllegalArgumentException("Arreglo desordenado");
            }
        }
    }

    public static int[] combinarOrdenados(int[] a, int[] b) {
        validarOrdenado(a);
        validarOrdenado(b);
        int[] res = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) res[k++] = a[i++];
            else res[k++] = b[j++];
        }
        while (i < a.length) res[k++] = a[i++];
        while (j < b.length) res[k++] = b[j++];
        return res;
    }

    public static int[] combinarSinDuplicados(int[] a, int[] b) {
        int[] todos = combinarOrdenados(a, b);
        if (todos.length == 0) {
            return todos;
        }
        int[] temp = new int[todos.length];
        int k = 0;
        temp[k++] = todos[0];
        for (int i = 1; i < todos.length; i++) {
            if (todos[i] != todos[i - 1]) {
                temp[k++] = todos[i];
            }
        }
        return Arrays.copyOf(temp, k);
    }
}
