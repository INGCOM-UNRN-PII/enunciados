package ar.unrn;

public class LectorFlags {
    public static boolean tieneSwitch(String[] args, String nombreSwitch) {
        if (nombreSwitch == null || nombreSwitch.isBlank()) {
            throw new IllegalArgumentException("Nombre de switch inválido");
        }
        if (args == null) {
            return false;
        }
        for (String arg : args) {
            if (nombreSwitch.equals(arg)) {
                return true;
            }
        }
        return false;
    }

    public static String buscarFlag(String[] args, String nombreFlag) {
        if (nombreFlag == null || nombreFlag.isBlank()) {
            throw new IllegalArgumentException("Nombre de flag inválido");
        }
        if (args == null) {
            return null;
        }
        String prefijo = nombreFlag + "=";
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if (arg == null) {
                continue;
            }
            if (arg.startsWith(prefijo)) {
                return arg.substring(prefijo.length());
            }
            if (nombreFlag.equals(arg) && i + 1 < args.length) {
                return args[i + 1];
            }
        }
        return null;
    }
}
