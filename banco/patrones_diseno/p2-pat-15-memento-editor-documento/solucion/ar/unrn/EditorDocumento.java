package ar.unrn;

import java.util.Objects;

public class EditorDocumento {
    private String contenido = "";
    private int cursor = 0;

    public void escribir(String texto) {
        Objects.requireNonNull(texto);
        contenido += texto;
        cursor = contenido.length();
    }

    public void moverCursor(int posicion) {
        if (posicion < 0 || posicion > contenido.length()) {
            throw new IllegalArgumentException("Posición de cursor fuera de rango");
        }
        this.cursor = posicion;
    }

    public MementoDocumento guardar() {
        return new MementoDocumento(contenido, cursor);
    }

    public void restaurar(MementoDocumento memento) {
        Objects.requireNonNull(memento);
        this.contenido = memento.contenido();
        this.cursor = memento.cursor();
    }

    public String contenido() { return contenido; }
    public int cursor() { return cursor; }
}
