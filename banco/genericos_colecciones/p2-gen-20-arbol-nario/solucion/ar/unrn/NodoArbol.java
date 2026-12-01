package ar.unrn;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NodoArbol<T> {
    private final T valor;
    private final List<NodoArbol<T>> hijos = new ArrayList<>();

    public NodoArbol(T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El valor del nodo no puede ser nulo");
        }
        this.valor = valor;
    }

    public T valor() {
        return valor;
    }

    public List<NodoArbol<T>> hijos() {
        return Collections.unmodifiableList(hijos);
    }

    public NodoArbol<T> agregarHijo(T valorHijo) {
        NodoArbol<T> hijo = new NodoArbol<>(valorHijo);
        hijos.add(hijo);
        return hijo;
    }
}
