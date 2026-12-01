package ar.unrn;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class VerificadorDependencias {
    private static int[] parseVersion(String v) {
        String[] p = v.split("\\.", -1);
        if (p.length != 3) {
            throw new IllegalArgumentException("Versión inválida: " + v);
        }
        int[] nums = new int[3];
        for (int i = 0; i < 3; i++) {
            try {
                nums[i] = Integer.parseInt(p[i]);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Versión inválida: " + v, e);
            }
            if (nums[i] < 0) {
                throw new IllegalArgumentException("Versión negativa: " + v);
            }
        }
        return nums;
    }

    private static int compararVersiones(String a, String b) {
        int[] va = parseVersion(a);
        int[] vb = parseVersion(b);
        for (int i = 0; i < 3; i++) {
            if (va[i] != vb[i]) {
                return Integer.compare(va[i], vb[i]);
            }
        }
        return 0;
    }

    private static String[] dividir(String coord) {
        if (coord == null || coord.isBlank()) {
            throw new IllegalArgumentException("Coordenada vacía");
        }
        String[] partes = coord.split(":", -1);
        if (partes.length != 3 || partes[0].isBlank() || partes[1].isBlank()) {
            throw new IllegalArgumentException("Coordenada inválida: " + coord);
        }
        parseVersion(partes[2]);
        return new String[]{partes[0] + ":" + partes[1], partes[2]};
    }

    public static Map<String, String> resolverConflictos(List<String> coordenadas) {
        if (coordenadas == null) {
            throw new IllegalArgumentException("Lista nula");
        }
        Map<String, String> resueltas = new LinkedHashMap<>();
        for (String c : coordenadas) {
            String[] par = dividir(c);
            String mod = par[0];
            String ver = par[1];
            String actual = resueltas.get(mod);
            if (actual == null || compararVersiones(ver, actual) > 0) {
                resueltas.put(mod, ver);
            }
        }
        return Map.copyOf(resueltas);
    }

    public static Set<String> modulosEnConflicto(List<String> coordenadas) {
        if (coordenadas == null) {
            throw new IllegalArgumentException("Lista nula");
        }
        Map<String, Set<String>> vistas = new HashMap<>();
        for (String c : coordenadas) {
            String[] par = dividir(c);
            vistas.computeIfAbsent(par[0], k -> new HashSet<>()).add(par[1]);
        }
        Set<String> conflictos = new HashSet<>();
        for (Map.Entry<String, Set<String>> e : vistas.entrySet()) {
            if (e.getValue().size() > 1) {
                conflictos.add(e.getKey());
            }
        }
        return Set.copyOf(conflictos);
    }
}
