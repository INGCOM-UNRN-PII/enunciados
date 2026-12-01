package ar.unrn;

public record PosicionEquipo(String nombre, int puntos, int partidosJugados, int golesFavor, int golesContra) {
    public int diferenciaGol() {
        return golesFavor - golesContra;
    }
}
