package ar.unrn;
import java.util.List;
public interface RepositorioPrestamos {
    void guardar(Prestamo prestamo);
    List<Prestamo> listarPorSocio(String socio);
}
