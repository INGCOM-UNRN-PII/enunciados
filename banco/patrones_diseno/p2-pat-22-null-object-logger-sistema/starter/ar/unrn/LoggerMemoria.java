package ar.unrn;

import java.util.List;

public class LoggerMemoria implements LoggerSistema {
    @Override public void info(String mensaje) { throw new UnsupportedOperationException("Completar"); }
    @Override public void error(String mensaje) { throw new UnsupportedOperationException("Completar"); }
    public List<String> registros() { throw new UnsupportedOperationException("Completar"); }
}
