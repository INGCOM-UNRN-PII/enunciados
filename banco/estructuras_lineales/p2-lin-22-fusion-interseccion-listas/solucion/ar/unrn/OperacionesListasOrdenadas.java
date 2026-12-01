package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class OperacionesListasOrdenadas {

    public static <T extends Comparable<T>> List<T> fusionarSinDuplicados(List<T> a, List<T> b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Las listas no pueden ser nulas");
        }
        List<T> res = new ArrayList<>(a.size() + b.size());
        int i = 0, j = 0;
        while (i < a.size() && j < b.size()) {
            int cmp = a.get(i).compareTo(b.get(j));
            if (cmp < 0) {
                agregarSiNoRepite(res, a.get(i++));
            } else if (cmp > 0) {
                agregarSiNoRepite(res, b.get(j++));
            } else {
                agregarSiNoRepite(res, a.get(i++));
                j++;
            }
        }
        while (i < a.size()) agregarSiNoRepite(res, a.get(i++));
        while (j < b.size()) agregarSiNoRepite(res, b.get(j++));
        return List.copyOf(res);
    }

    public static <T extends Comparable<T>> List<T> interseccion(List<T> a, List<T> b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Las listas no pueden ser nulas");
        }
        List<T> res = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.size() && j < b.size()) {
            int cmp = a.get(i).compareTo(b.get(j));
            if (cmp < 0) {
                i++;
            } else if (cmp > 0) {
                j++;
            } else {
                agregarSiNoRepite(res, a.get(i));
                i++;
                j++;
            }
        }
        return List.copyOf(res);
    }

    private static <T> void agregarSiNoRepite(List<T> res, T val) {
        if (res.isEmpty() || !res.get(res.size() - 1).equals(val)) {
            res.add(val);
        }
    }
}
