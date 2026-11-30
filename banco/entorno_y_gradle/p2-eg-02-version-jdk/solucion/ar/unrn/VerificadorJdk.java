package ar.unrn;

public class VerificadorJdk {
    public static int extraerVersionMayor(String javaVersion) {
        if (javaVersion == null || javaVersion.isBlank()) {
            throw new IllegalArgumentException("Versión inválida");
        }
        String limpia = javaVersion.trim();
        String[] partes = limpia.split("[.-]");
        try {
            int primera = Integer.parseInt(partes[0]);
            if (primera == 1 && partes.length > 1) {
                int segunda = Integer.parseInt(partes[1]);
                if (segunda <= 0) {
                    throw new IllegalArgumentException("Versión inválida");
                }
                return segunda;
            }
            if (primera <= 0) {
                throw new IllegalArgumentException("Versión inválida");
            }
            return primera;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Formato de versión inválido: " + javaVersion, e);
        }
    }

    public static boolean cumpleMinimo(String javaVersion, int minimoRequerido) {
        if (minimoRequerido <= 0) {
            throw new IllegalArgumentException("Mínimo inválido");
        }
        return extraerVersionMayor(javaVersion) >= minimoRequerido;
    }
}
