package ar.unrn;

import java.util.Objects;

public final class Coordenada {
    private static final double RADIO_TIERRA_KM = 6371.0;
    private final double latitud;
    private final double longitud;

    public Coordenada(double latitud, double longitud) {
        if (Double.isNaN(latitud) || latitud < -90.0 || latitud > 90.0) {
            throw new IllegalArgumentException("Latitud fuera de [-90, 90]");
        }
        if (Double.isNaN(longitud) || longitud < -180.0 || longitud > 180.0) {
            throw new IllegalArgumentException("Longitud fuera de [-180, 180]");
        }
        this.latitud = latitud == 0.0 ? 0.0 : latitud;
        this.longitud = longitud == 0.0 ? 0.0 : longitud;
    }

    public double latitud() { return latitud; }
    public double longitud() { return longitud; }

    public double distanciaKmHasta(Coordenada destino) {
        if (destino == null) throw new IllegalArgumentException("Destino obligatorio");
        double dLat = Math.toRadians(destino.latitud - this.latitud);
        double dLon = Math.toRadians(destino.longitud - this.longitud);
        double lat1 = Math.toRadians(this.latitud);
        double lat2 = Math.toRadians(destino.latitud);

        double a = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(lat1) * Math.cos(lat2) * Math.pow(Math.sin(dLon / 2), 2);
        return 2 * RADIO_TIERRA_KM * Math.asin(Math.sqrt(a));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coordenada that)) return false;
        return Double.compare(that.latitud, latitud) == 0 && Double.compare(that.longitud, longitud) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(latitud, longitud);
    }
}
