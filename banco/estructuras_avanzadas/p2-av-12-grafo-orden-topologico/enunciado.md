# Ordenamiento topológico de dependencias (Kahn)

Implementá en el paquete `ar.unrn` la clase `OrdenTopologico<T>` utilizando el algoritmo de Kahn (grados de entrada y cola).

## Requisitos

- `public void agregarVertice(T v)`
- `public void agregarDependencia(T requisito, T dependiente)`: agrega la arista dirigida `requisito -> dependiente` (es decir, `requisito` debe aparecer antes que `dependiente` en el orden). Lanza `IllegalArgumentException` si alguno es `null`.
- `public java.util.List<T> ordenar()`: devuelve una lista con un ordenamiento topológico válido de todos los vértices. Si el grafo contiene algún ciclo, lanza `IllegalStateException`.
