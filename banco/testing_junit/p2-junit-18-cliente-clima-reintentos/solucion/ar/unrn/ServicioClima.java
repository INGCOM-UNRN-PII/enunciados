package ar.unrn;

import java.io.IOException;

public class ServicioClima {
    private final ClienteHttp http;
    private final int maxReintentos;

    public ServicioClima(ClienteHttp http, int maxReintentos) {
        if (http == null) {
            throw new IllegalArgumentException("El cliente HTTP no puede ser nulo");
        }
        if (maxReintentos < 1) {
            throw new IllegalArgumentException("maxReintentos debe ser al menos 1");
        }
        this.http = http;
        this.maxReintentos = maxReintentos;
    }

    public double obtenerTemperatura(String ciudad) throws ClimaException {
        if (ciudad == null || ciudad.isBlank()) {
            throw new IllegalArgumentException("La ciudad es obligatoria");
        }
        String url = "https://api.clima.local/" + ciudad.trim();
        IOException ultimoError = null;
        String respuesta = null;
        for (int intento = 0; intento < maxReintentos; intento++) {
            try {
                respuesta = http.get(url);
                ultimoError = null;
                break;
            } catch (IOException e) {
                ultimoError = e;
            }
        }
        if (ultimoError != null) {
            throw new ClimaException("Error de red consultando clima para " + ciudad, ultimoError);
        }
        if (respuesta == null || !respuesta.startsWith("TEMP:")) {
            throw new ClimaException("Respuesta inválida: " + respuesta);
        }
        try {
            return Double.parseDouble(respuesta.substring(5).trim());
        } catch (NumberFormatException e) {
            throw new ClimaException("Temperatura no numérica en respuesta: " + respuesta, e);
        }
    }
}
