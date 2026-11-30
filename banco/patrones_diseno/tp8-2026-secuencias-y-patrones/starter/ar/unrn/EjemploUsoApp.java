package ar.unrn;

import ar.unrn.secuencias.excepciones.ElementoNuloException;
import ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException;
import ar.unrn.secuencias.interfaces.Expandable;
import ar.unrn.secuencias.interfaces.Indexable;

import java.util.ArrayList;
import java.util.List;

/**
 * Ejemplo de uso de las interfaces de secuencias para elementos de tipo Integer.
 * <p>
 * Este ejemplo muestra cómo un cliente interactúa con la abstracción Expandable
 * sin conocer la implementación interna (motor).
 * </p>
 */
public class EjemploUsoApp {

    public static void main(String[] args) {
        System.out.println("=== Ejemplo de Uso: Secuencia de Integer ===");

        // Simulamos una implementación de Expandable utilizando una lista interna
        Expandable<Integer> miSecuencia = new MockExpandable<>();

        try {
            System.out.println("1. Agregando elementos...");
            miSecuencia.agregar(10);
            miSecuencia.agregar(20);
            miSecuencia.agregar(30);
            imprimirSecuencia(miSecuencia);

            System.out.println("2. Modificando el elemento en el índice 1 (20 -> 25)...");
            miSecuencia.modificar(1, 25);
            imprimirSecuencia(miSecuencia);

            System.out.println("3. Intentando agregar un elemento nulo (debe fallar)...");
            miSecuencia.agregar(null);

        } catch (ElementoNuloException e) {
            System.err.println("Error esperado: " + e.getMessage());
        } catch (IndiceFueraDeRangoException e) {
            System.err.println("Error de índice: " + e.getMessage());
        }

        try {
            System.out.println("\n4. Accediendo a un índice fuera de rango...");
            miSecuencia.obtener(10);
        } catch (IndiceFueraDeRangoException e) {
            System.err.println("Error esperado: " + e.getMessage());
        }

        System.out.println("\n=== Fin del Ejemplo ===");
    }

    private static void imprimirSecuencia(Indexable<Integer> seq) {
        System.out.print("Contenido: [");
        for (int i = 0; i < seq.largo(); i++) {
            System.out.print(seq.obtener(i) + (i < seq.largo() - 1 ? ", " : ""));
        }
        System.out.println("] | Largo: " + seq.largo());
    }

    /**
     * Implementación mínima para demostración (Mock).
     */
    public static class MockExpandable<T> implements Expandable<T> {
        private final List<T> storage = new ArrayList<>();

        @Override
        public void agregar(T valor) {
            if (valor == null) {
                throw new ElementoNuloException("No se permiten nulos en esta implementación.");
            }
            storage.add(valor);
        }

        @Override
        public T remover(int indice) {
            validarIndice(indice);
            return storage.remove(indice);
        }

        @Override
        public void modificar(int indice, T valor) {
            validarIndice(indice);
            storage.set(indice, valor);
        }

        @Override
        public T obtener(int indice) {
            validarIndice(indice);
            return storage.get(indice);
        }

        @Override
        public int largo() {
            return storage.size();
        }

        private void validarIndice(int indice) {
            if (indice < 0 || indice >= storage.size()) {
                throw new IndiceFueraDeRangoException("Índice " + indice +
                        " fuera de los límites [0, " + (storage.size() - 1) + "]");
            }
        }
    }
}
