package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ExpansorRangos {
    public static int[] expandir(String especificacion) {
        if (especificacion == null || especificacion.isBlank()) {
            throw new IllegalArgumentException("Especificación vacía");
        }
        List<Integer> lista = new ArrayList<>();
        String[] partes = especificacion.split(",", -1);
        for (String p : partes) {
            String tok = p.trim();
            if (tok.isEmpty()) {
                throw new IllegalArgumentException("Segmento vacío");
            }
            int guion = tok.indexOf('-', 1);
            if (guion < 0) {
                try {
                    lista.add(Integer.parseInt(tok));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Número inválido: " + tok, e);
                }
            } else {
                String aStr = tok.substring(0, guion).trim();
                String bStr = tok.substring(guion + 1).trim();
                int a, b;
                try {
                    a = Integer.parseInt(aStr);
                    b = Integer.parseInt(bStr);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Rango inválido: " + tok, e);
                }
                if (a > b) {
                    throw new IllegalArgumentException("Rango invertido: " + tok);
                }
                for (int v = a; v <= b; v++) {
                    lista.add(v);
                }
            }
        }
        return lista.stream().mapToInt(Integer::intValue).toArray();
    }

    public static String compactar(int[] numeros) {
        if (numeros == null) {
            throw new IllegalArgumentException("Arreglo nulo");
        }
        if (numeros.length == 0) {
            return "";
        }
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] <= numeros[i - 1]) {
                throw new IllegalArgumentException("Debe ser estrictamente creciente");
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < numeros.length) {
            int inicio = numeros[i];
            int j = i;
            while (j + 1 < numeros.length && numeros[j + 1] == numeros[j] + 1) {
                j++;
            }
            if (sb.length() > 0) sb.append(',');
            if (j == i) {
                sb.append(inicio);
            } else {
                sb.append(inicio).append('-').append(numeros[j]);
            }
            i = j + 1;
        }
        return sb.toString();
    }
}
