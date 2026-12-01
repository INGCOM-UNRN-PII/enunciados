package ar.unrn;

public class LoggerNulo implements LoggerSistema {
    @Override public void info(String mensaje) { }
    @Override public void error(String mensaje) { }
}
