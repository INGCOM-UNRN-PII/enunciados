package ar.unrn;

public class ImpresoraBasica implements Imprimible {
    @Override
    public String imprimir(String documento) {
        if (documento == null || documento.isBlank()) {
            throw new IllegalArgumentException("Documento vacío");
        }
        return "[IMPRESO] " + documento;
    }
}
