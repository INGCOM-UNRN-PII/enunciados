package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FiltroLogsTest {

    private FiltroLogs filtro;
    private List<RegistroLog> logs;
    private LocalDateTime base;

    @BeforeEach
    void setUp() {
        filtro = new FiltroLogs();
        base = LocalDateTime.of(2026, 6, 1, 10, 0);
        logs = List.of(
            new RegistroLog(base, NivelLog.INFO, "Inicio"),
            new RegistroLog(base.plusMinutes(5), NivelLog.WARN, "Memoria alta"),
            new RegistroLog(base.plusMinutes(10), NivelLog.ERROR, "Fallo DB"),
            new RegistroLog(base.plusMinutes(20), NivelLog.ERROR, "Timeout")
        );
    }

    @Test
    @DisplayName("Filtra por nivel mínimo WARN e incluye extremos del rango")
    void filtraNivelYRangoInclusivo() {
        List<RegistroLog> res = filtro.filtrar(logs, NivelLog.WARN, base.plusMinutes(5), base.plusMinutes(10));
        assertIterableEquals(List.of(logs.get(1), logs.get(2)), res);
    }

    @Test
    @DisplayName("Devuelve lista vacía si ningún registro cumple")
    void sinCoincidencias() {
        assertTrue(filtro.filtrar(logs, NivelLog.ERROR, base, base.plusMinutes(5)).isEmpty());
    }

    @Test
    @DisplayName("Lanza excepción si el rango está invertido")
    void rangoInvertido() {
        assertThrows(IllegalArgumentException.class,
            () -> filtro.filtrar(logs, NivelLog.INFO, base.plusMinutes(10), base));
    }

    @Test
    @DisplayName("Filtra solo ERROR cuando nivelMinimo es ERROR")
    void soloError() {
        List<RegistroLog> res = filtro.filtrar(logs, NivelLog.ERROR, base, base.plusMinutes(30));
        assertEquals(2, res.size());
    }
}
