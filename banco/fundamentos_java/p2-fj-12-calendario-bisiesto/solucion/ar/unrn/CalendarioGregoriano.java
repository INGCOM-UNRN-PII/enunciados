package ar.unrn;

public class CalendarioGregoriano {
    public static boolean esBisiesto(int anio) {
        if (anio <= 0) {
            throw new IllegalArgumentException("El año debe ser positivo");
        }
        return (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
    }

    public static int diasDelMes(int mes, int anio) {
        if (anio <= 0 || mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mes o año inválido");
        }
        return switch (mes) {
            case 2 -> esBisiesto(anio) ? 29 : 28;
            case 4, 6, 9, 11 -> 30;
            default -> 31;
        };
    }

    public static boolean esFechaValida(int dia, int mes, int anio) {
        if (anio <= 0) {
            throw new IllegalArgumentException("El año debe ser positivo");
        }
        if (mes < 1 || mes > 12 || dia < 1) {
            return false;
        }
        return dia <= diasDelMes(mes, anio);
    }

    public static int diaDelAnio(int dia, int mes, int anio) {
        if (!esFechaValida(dia, mes, anio)) {
            throw new IllegalArgumentException("Fecha inválida");
        }
        int total = dia;
        for (int m = 1; m < mes; m++) {
            total += diasDelMes(m, anio);
        }
        return total;
    }
}
