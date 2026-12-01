package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class LoggerMemoria implements LoggerSistema {
    private final List<String> logs = new ArrayList<>();

    @Override public void info(String mensaje) { logs.add("INFO: " + mensaje); }
    @Override public void error(String mensaje) { logs.add("ERROR: " + mensaje); }
    public List<String> registros() { return List.copyOf(logs); }
}
