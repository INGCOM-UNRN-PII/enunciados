package ar.unrn;

public class Archivo implements ElementoSistema {
    private final String nombre;
    private final long tamanioBytes;

    public Archivo(String nombre, long tamanioBytes) {
        if (nombre == null || nombre.isBlank() || tamanioBytes < 0) {
            throw new IllegalArgumentException("Datos de archivo inválidos");
        }
        this.nombre = nombre;
        this.tamanioBytes = tamanioBytes;
    }

    @Override public String nombre() { return nombre; }
    @Override public long tamanioBytes() { return tamanioBytes; }
    @Override public int cantidadArchivos() { return 1; }
}
