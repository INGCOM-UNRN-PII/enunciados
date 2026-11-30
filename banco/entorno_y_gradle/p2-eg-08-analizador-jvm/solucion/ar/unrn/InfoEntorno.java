package ar.unrn;

public class InfoEntorno {
    public static String clasificarSistemaOperativo(String osName) {
        if (osName == null) {
            return "OTRO";
        }
        String lower = osName.toLowerCase();
        if (lower.contains("win")) {
            return "WINDOWS";
        }
        if (lower.contains("mac") || lower.contains("darwin")) {
            return "MACOS";
        }
        if (lower.contains("linux") || lower.contains("nux") || lower.contains("nix")) {
            return "LINUX";
        }
        return "OTRO";
    }

    public static int porcentajeMemoriaUsada(long bytesLibres, long bytesTotales) {
        if (bytesTotales <= 0 || bytesLibres < 0 || bytesLibres > bytesTotales) {
            throw new IllegalArgumentException("Valores de memoria inválidos");
        }
        long usados = bytesTotales - bytesLibres;
        return (int) ((usados * 100L) / bytesTotales);
    }
}
