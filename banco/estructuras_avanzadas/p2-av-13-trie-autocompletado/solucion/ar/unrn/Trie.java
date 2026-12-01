package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Trie {

    private static final class Nodo {
        final Map<Character, Nodo> hijos = new TreeMap<>();
        boolean finPalabra;
    }

    private final Nodo raiz = new Nodo();
    private int tamanio;

    public void insertar(String palabra) {
        if (palabra == null || palabra.isEmpty()) {
            throw new IllegalArgumentException("La palabra no puede ser nula ni vacía");
        }
        Nodo actual = raiz;
        for (int i = 0; i < palabra.length(); i++) {
            actual = actual.hijos.computeIfAbsent(palabra.charAt(i), c -> new Nodo());
        }
        if (!actual.finPalabra) {
            actual.finPalabra = true;
            tamanio++;
        }
    }

    public boolean contiene(String palabra) {
        if (palabra == null || palabra.isEmpty()) {
            return false;
        }
        Nodo nodo = buscarNodo(palabra);
        return nodo != null && nodo.finPalabra;
    }

    public boolean empiezaCon(String prefijo) {
        if (prefijo == null) {
            return false;
        }
        return buscarNodo(prefijo) != null;
    }

    public List<String> autocompletar(String prefijo) {
        if (prefijo == null) {
            throw new IllegalArgumentException("El prefijo no puede ser nulo");
        }
        List<String> resultado = new ArrayList<>();
        Nodo inicio = buscarNodo(prefijo);
        if (inicio != null) {
            recolectar(inicio, new StringBuilder(prefijo), resultado);
        }
        return List.copyOf(resultado);
    }

    public boolean eliminar(String palabra) {
        if (palabra == null || palabra.isEmpty() || !contiene(palabra)) {
            return false;
        }
        eliminarRec(raiz, palabra, 0);
        tamanio--;
        return true;
    }

    public int tamanio() {
        return tamanio;
    }

    private Nodo buscarNodo(String texto) {
        Nodo actual = raiz;
        for (int i = 0; i < texto.length(); i++) {
            actual = actual.hijos.get(texto.charAt(i));
            if (actual == null) {
                return null;
            }
        }
        return actual;
    }

    private void recolectar(Nodo nodo, StringBuilder sb, List<String> res) {
        if (nodo.finPalabra) {
            res.add(sb.toString());
        }
        for (var entry : nodo.hijos.entrySet()) {
            sb.append(entry.getKey());
            recolectar(entry.getValue(), sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    private boolean eliminarRec(Nodo actual, String palabra, int idx) {
        if (idx == palabra.length()) {
            actual.finPalabra = false;
            return actual.hijos.isEmpty();
        }
        char c = palabra.charAt(idx);
        Nodo hijo = actual.hijos.get(c);
        if (hijo == null) {
            return false;
        }
        boolean borrarHijo = eliminarRec(hijo, palabra, idx + 1);
        if (borrarHijo) {
            actual.hijos.remove(c);
            return !actual.finPalabra && actual.hijos.isEmpty();
        }
        return false;
    }
}
