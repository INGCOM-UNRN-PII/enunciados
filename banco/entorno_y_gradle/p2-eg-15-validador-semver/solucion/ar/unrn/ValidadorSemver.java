package ar.unrn;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidadorSemver {
    private static final Pattern SEMVER = Pattern.compile(
        "^(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)(?:-([0-9A-Za-z.-]+))?$"
    );

    private record Semver(int major, int minor, int patch, String pre) {}

    private static Semver parse(String version) {
        if (version == null) {
            throw new IllegalArgumentException("Versión nula");
        }
        Matcher m = SEMVER.matcher(version);
        if (!m.matches()) {
            throw new IllegalArgumentException("Versión SemVer inválida: " + version);
        }
        return new Semver(
            Integer.parseInt(m.group(1)),
            Integer.parseInt(m.group(2)),
            Integer.parseInt(m.group(3)),
            m.group(4)
        );
    }

    public static boolean esValida(String version) {
        return version != null && SEMVER.matcher(version).matches();
    }

    public static int comparar(String v1, String v2) {
        Semver a = parse(v1);
        Semver b = parse(v2);
        int cmp = Integer.compare(a.major(), b.major());
        if (cmp != 0) return cmp;
        cmp = Integer.compare(a.minor(), b.minor());
        if (cmp != 0) return cmp;
        cmp = Integer.compare(a.patch(), b.patch());
        if (cmp != 0) return cmp;
        if (a.pre() == null && b.pre() == null) return 0;
        if (a.pre() == null) return 1;
        if (b.pre() == null) return -1;
        return a.pre().compareTo(b.pre());
    }

    public static boolean esCompatible(String requerida, String actual) {
        Semver req = parse(requerida);
        Semver act = parse(actual);
        if (comparar(actual, requerida) < 0) {
            return false;
        }
        if (req.major() > 0) {
            return req.major() == act.major();
        }
        return act.major() == 0 && req.minor() == act.minor();
    }
}
