package ar.unrn;

public class DocumentoTexto {
    private final StringBuilder sb = new StringBuilder();

    public void append(String texto) {
        if (texto == null) throw new IllegalArgumentException("Texto nulo");
        sb.append(texto);
    }

    public String borrarUltimos(int cantidad) {
        if (cantidad < 0) throw new IllegalArgumentException("Cantidad negativa");
        int n = Math.min(cantidad, sb.length());
        int inicio = sb.length() - n;
        String borrado = sb.substring(inicio);
        sb.delete(inicio, sb.length());
        return borrado;
    }

    public String contenido() {
        return sb.toString();
    }
}
