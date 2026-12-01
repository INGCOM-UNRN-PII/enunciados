package ar.unrn;

import java.util.List;

public class PlantillaContrato implements Clonable<PlantillaContrato> {
    public PlantillaContrato(String titulo, List<String> clausulas) { throw new UnsupportedOperationException("Completar"); }
    public String titulo() { throw new UnsupportedOperationException("Completar"); }
    public void cambiarTitulo(String nuevoTitulo) { throw new UnsupportedOperationException("Completar"); }
    public List<String> clausulas() { throw new UnsupportedOperationException("Completar"); }
    public void agregarClausula(String clausula) { throw new UnsupportedOperationException("Completar"); }
    @Override public PlantillaContrato clonar() { throw new UnsupportedOperationException("Completar"); }
}
