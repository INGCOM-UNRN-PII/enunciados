package ar.unrn;

import java.util.List;

public class GeneradorBuildGradle {
    public static boolean esCoordenadaValida(String coordenada) {
        if (coordenada == null || coordenada.isBlank() || coordenada.contains(" ")) {
            return false;
        }
        String[] partes = coordenada.split(":", -1);
        if (partes.length != 3) {
            return false;
        }
        for (String p : partes) {
            if (p.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public static String generar(String group, String version, String mainClass, int javaVersion, List<String> dependencias) {
        if (group == null || group.isBlank() || version == null || version.isBlank() || mainClass == null || mainClass.isBlank()) {
            throw new IllegalArgumentException("group, version y mainClass son obligatorios");
        }
        if (javaVersion < 17) {
            throw new IllegalArgumentException("javaVersion debe ser >= 17");
        }
        if (dependencias == null) {
            throw new IllegalArgumentException("dependencias no puede ser nula");
        }
        StringBuilder deps = new StringBuilder();
        for (String dep : dependencias) {
            if (!esCoordenadaValida(dep)) {
                throw new IllegalArgumentException("Coordenada inválida: " + dep);
            }
            deps.append("    implementation '").append(dep).append("'\n");
        }
        return (
            "plugins {\n"
            + "    id 'application'\n"
            + "}\n\n"
            + "group = '" + group + "'\n"
            + "version = '" + version + "'\n\n"
            + "java {\n"
            + "    toolchain {\n"
            + "        languageVersion = JavaLanguageVersion.of(" + javaVersion + ")\n"
            + "    }\n"
            + "}\n\n"
            + "application {\n"
            + "    mainClass = '" + mainClass + "'\n"
            + "}\n\n"
            + "dependencies {\n"
            + deps
            + "}\n"
        );
    }
}
