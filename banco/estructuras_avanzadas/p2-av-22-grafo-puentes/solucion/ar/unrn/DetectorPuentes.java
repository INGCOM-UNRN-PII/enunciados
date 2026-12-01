package ar.unrn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class DetectorPuentes {
    private final int vertices;
    private final List<List<Integer>> ady;
    private int tiempo;

    public DetectorPuentes(int vertices) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("Cantidad de vértices inválida");
        }
        this.vertices = vertices;
        this.ady = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) {
            ady.add(new ArrayList<>());
        }
    }

    public void agregarArista(int u, int v) {
        if (u < 0 || u >= vertices || v < 0 || v >= vertices || u == v) {
            throw new IllegalArgumentException("Arista inválida");
        }
        ady.get(u).add(v);
        ady.get(v).add(u);
    }

    public List<int[]> encontrarPuentes() {
        int[] tin = new int[vertices];
        int[] low = new int[vertices];
        Arrays.fill(tin, -1);
        tiempo = 0;
        List<int[]> puentes = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            if (tin[i] == -1) {
                dfs(i, -1, tin, low, puentes);
            }
        }
        puentes.sort(Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));
        return List.copyOf(puentes);
    }

    private void dfs(int u, int padre, int[] tin, int[] low, List<int[]> puentes) {
        tin[u] = low[u] = tiempo++;
        for (int v : ady.get(u)) {
            if (v == padre) continue;
            if (tin[v] != -1) {
                low[u] = Math.min(low[u], tin[v]);
            } else {
                dfs(v, u, tin, low, puentes);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > tin[u]) {
                    puentes.add(new int[]{Math.min(u, v), Math.max(u, v)});
                }
            }
        }
    }
}
