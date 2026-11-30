package ar.unrn;

import java.util.Objects;

public class ComandoEscribir implements Comando {
    private final DocumentoTexto doc;
    private final String texto;

    public ComandoEscribir(DocumentoTexto doc, String texto) {
        this.doc = Objects.requireNonNull(doc);
        this.texto = Objects.requireNonNull(texto);
    }

    @Override public void ejecutar() { doc.append(texto); }
    @Override public void deshacer() { doc.borrarUltimos(texto.length()); }
}
