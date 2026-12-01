package ar.unrn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class GrafoDijkstra {

    private static final class Arista {
        final int destino;
        final int peso;

        Arista(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    private final int vertices;
    private final List<List<Arista>> ady;

    public GrafoDijkstra(int vertices) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("Cantidad de vértices inválida");
        }
        this.vertices = vertices;
        this.ady = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) {
            ady.add(new ArrayList<>());
        }
    }

    public void agregarArista(int origen, int destino, int peso) {
        validarVertice(origen);
        validarVertice(destino);
        if (peso < 0) {
            throw new IllegalArgumentException("El peso no puede ser negativo");
        }
        ady.get(origen).add(new Arista(destino, peso));
    }

    public int[] distanciasDesde(int origen) {
        validarVertice(origen);
        int[] dist = new int[vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        ejecutar(origen, dist, new int[vertices]);
        return dist;
    }

    public List<Integer> caminoMinimo(int origen, int destino) {
        validarVertice(origen);
        validarVertice(destino);
        int[] dist = new int[vertices];
        int[] previo = new int[vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(previo, -1);
        ejecutar(origen, dist, previo);
        if (dist[destino] == Integer.MAX_VALUE) {
            return List.of();
        }
        List<Integer> camino = new ArrayList<>();
        for (int v = destino; v != -1; v = previo[v]) {
            camino.add(v);
            if (v == origen) break;
        }
        Collections.reverse(camino);
        return List.copyOf(camino);
    }

    private void ejecutar(int origen, int[] dist, int[] previo) {
        dist[origen] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{origen, 0});
        while (!pq.isEmpty()) {
            int[] actual = pq.poll();
            int u = actual[0];
            int d = actual[1];
            if (d > dist[u]) continue;
            for (Arista a : ady.get(u)) {
                if (dist[u] + a.peso < dist[a.destino]) {
                    dist[a.destino] = dist[u] + a.peso;
                    previo[a.destino] = u;
                    pq.add(new int[]{a.destino, dist[a.destino]});
                }
            }
        }
    }

    private void validarVertice(int v) {
        if (v < 0 || v >= vertices) {
            throw new IllegalArgumentException("Vértice fuera de rango: " + v);
        }
    }
}
