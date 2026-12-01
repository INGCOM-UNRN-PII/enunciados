package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuditoriaTest {
    @Test
    @DisplayName("Registra eventos y filtra por usuario")
    void filtraPorUsuario() {
        var repo = new RepositorioAuditoriaMemoria();
        var reg = new RegistradorAuditoria(repo);
        var bus = new BuscadorAuditoria(repo);
        reg.registrar("ana", "LOGIN", "portal", 100);
        reg.registrar("luis", "DELETE", "doc-1", 200);
        reg.registrar("ana", "LOGOUT", "portal", 300);
        assertEquals(2, bus.porUsuario("ana").size());
    }

    @Test
    @DisplayName("Filtra eventos por rango temporal inclusive")
    void filtraPorRango() {
        var repo = new RepositorioAuditoriaMemoria();
        var reg = new RegistradorAuditoria(repo);
        var bus = new BuscadorAuditoria(repo);
        reg.registrar("ana", "A", "R", 100);
        reg.registrar("ana", "B", "R", 200);
        reg.registrar("ana", "C", "R", 300);
        assertEquals(2, bus.porRangoTiempo(100, 200).size());
    }

    @Test
    @DisplayName("Rechaza evento con usuario en blanco")
    void rechazaUsuarioBlanco() {
        assertThrows(IllegalArgumentException.class, () -> new EventoAuditoria(" ", "LOGIN", "portal", 1));
    }

    @Test
    @DisplayName("Repositorio devuelve copia inmutable")
    void copiaInmutable() {
        var repo = new RepositorioAuditoriaMemoria();
        assertThrows(UnsupportedOperationException.class, () -> repo.todos().add(new EventoAuditoria("u", "a", "r", 1)));
    }
}
