package ar.unrn;

public class CoordenadaGradle {
    private final String group;
    private final String artifact;
    private final String version;

    public CoordenadaGradle(String group, String artifact, String version) {
        this.group = validar(group, "group");
        this.artifact = validar(artifact, "artifact");
        this.version = validar(version, "version");
    }

    private static String validar(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Campo inválido: " + campo);
        }
        return valor.trim();
    }

    public String group() { return group; }
    public String artifact() { return artifact; }
    public String version() { return version; }

    public String comoNotacion() {
        return group + ":" + artifact + ":" + version;
    }

    public static CoordenadaGradle parsear(String notacion) {
        if (notacion == null) {
            throw new IllegalArgumentException("Notación nula");
        }
        String[] partes = notacion.split(":", -1);
        if (partes.length != 3) {
            throw new IllegalArgumentException("Se esperaban 3 componentes separados por ':'");
        }
        return new CoordenadaGradle(partes[0], partes[1], partes[2]);
    }
}
