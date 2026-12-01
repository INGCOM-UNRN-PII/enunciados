package ar.unrn;

public class ResumenLimpieza {
    private final int archivosEliminados;
    private final long bytesLiberados;

    public ResumenLimpieza(int archivosEliminados, long bytesLiberados) {
        this.archivosEliminados = archivosEliminados;
        this.bytesLiberados = bytesLiberados;
    }

    public int archivosEliminados() {
        return archivosEliminados;
    }

    public long bytesLiberados() {
        return bytesLiberados;
    }
}
