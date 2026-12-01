package ar.unrn;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class VerificadorBipartito {
    private final int vertices;
    private final List<List<Integer>> ady;

    public VerificadorBipartito(int vertices) {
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
        if (u < 0 || u >= vertices || v < 0 || v >= vertices) {
            throw new IllegalArgumentException("Vértice fuera de rango");
        }
        ady.get(u).add(v);
        if (u != v) {
            ady.get(v).add(u);
        }
    }

    public boolean esBipartito() {
        int[] color = new int[vertices];
        Arrays.fill(color, -1);
        Deque<Integer> cola = new ArrayDeque<>();

        for (int inicio = 0; inicio < vertices; inicio++) {
            if (color[inicio] != -1) continue;
            color[inicio] = 0;
            cola.addLast(inicio);
            while (!cola.isEmpty()) {
                int u = cola.pollFirst();
                for (int v : ady.get(u)) {
                    if (color[v] == -1) {
                        color[v] = 1 - color[u];
                        cola.addLast(v);
                    } else if (color[v] == color[u]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
