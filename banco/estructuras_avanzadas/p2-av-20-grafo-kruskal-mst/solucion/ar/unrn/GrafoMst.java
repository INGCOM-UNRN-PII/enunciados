package ar.unrn;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GrafoMst {

    private static final class Arista {
        final int u;
        final int v;
        final int peso;

        Arista(int u, int v, int peso) {
            this.u = u;
            this.v = v;
            this.peso = peso;
        }
    }

    private final int vertices;
    private final List<Arista> aristas = new ArrayList<>();

    public GrafoMst(int vertices) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("Cantidad de vértices inválida");
        }
        this.vertices = vertices;
    }

    public void agregarArista(int u, int v, int peso) {
        if (u < 0 || u >= vertices || v < 0 || v >= vertices) {
            throw new IllegalArgumentException("Vértice fuera de rango");
        }
        aristas.add(new Arista(u, v, peso));
    }

    public int costoMst() {
        return calcularKruskal()[0];
    }

    public int cantidadAristasMst() {
        return calcularKruskal()[1];
    }

    private int[] calcularKruskal() {
        List<Arista> ordenadas = new ArrayList<>(aristas);
        ordenadas.sort(Comparator.comparingInt(a -> a.peso));

        int[] padre = new int[vertices];
        for (int i = 0; i < vertices; i++) padre[i] = i;

        int costo = 0;
        int usadas = 0;
        for (Arista a : ordenadas) {
            int ru = encontrar(padre, a.u);
            int rv = encontrar(padre, a.v);
            if (ru != rv) {
                padre[ru] = rv;
                costo += a.peso;
                usadas++;
            }
        }
        if (usadas != vertices - 1) {
            throw new IllegalStateException("El grafo no es conexo");
        }
        return new int[]{costo, usadas};
    }

    private int encontrar(int[] padre, int x) {
        if (padre[x] != x) {
            padre[x] = encontrar(padre, padre[x]);
        }
        return padre[x];
    }
}
