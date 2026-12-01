package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Poligono {
    private final List<Punto2D> vertices;

    public Poligono(List<Punto2D> vertices) {
        if (vertices == null || vertices.size() < 3) {
            throw new IllegalArgumentException("Un polígono requiere al menos 3 vértices");
        }
        List<Punto2D> copia = new ArrayList<>(vertices.size());
        for (Punto2D v : vertices) {
            if (v == null) {
                throw new IllegalArgumentException("Ningún vértice puede ser nulo");
            }
            copia.add(v);
        }
        this.vertices = List.copyOf(copia);
    }

    public List<Punto2D> vertices() {
        return vertices;
    }

    public int cantidadVertices() {
        return vertices.size();
    }

    public double perimetro() {
        double suma = 0.0;
        for (int i = 0; i < vertices.size(); i++) {
            Punto2D actual = vertices.get(i);
            Punto2D siguiente = vertices.get((i + 1) % vertices.size());
            suma += actual.distanciaA(siguiente);
        }
        return suma;
    }

    public Poligono trasladar(double dx, double dy) {
        List<Punto2D> nuevos = new ArrayList<>(vertices.size());
        for (Punto2D v : vertices) {
            nuevos.add(v.trasladar(dx, dy));
        }
        return new Poligono(nuevos);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Poligono poligono)) return false;
        return vertices.equals(poligono.vertices);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vertices);
    }
}
