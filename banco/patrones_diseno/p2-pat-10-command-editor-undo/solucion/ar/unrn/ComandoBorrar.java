package ar.unrn;

import java.util.Objects;

public class ComandoBorrar implements Comando {
    private final DocumentoTexto doc;
    private final int cantidad;
    private String borrado = "";

    public ComandoBorrar(DocumentoTexto doc, int cantidad) {
        if (cantidad < 0) throw new IllegalArgumentException("Cantidad negativa");
        this.doc = Objects.requireNonNull(doc);
        this.cantidad = cantidad;
    }

    @Override public void ejecutar() { borrado = doc.borrarUltimos(cantidad); }
    @Override public void deshacer() { doc.append(borrado); }
}
