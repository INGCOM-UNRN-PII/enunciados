package ar.unrn;

public class Cafetera {
    private final int capacidadAguaMl;
    private final int capacidadGranosG;
    private int aguaActualMl;
    private int granosActualG;
    private int tazasServidas;

    public Cafetera(int capacidadAguaMl, int capacidadGranosG) {
        if (capacidadAguaMl <= 0 || capacidadGranosG <= 0) {
            throw new IllegalArgumentException("Las capacidades deben ser positivas");
        }
        this.capacidadAguaMl = capacidadAguaMl;
        this.capacidadGranosG = capacidadGranosG;
    }

    public void cargarAgua(int ml) {
        if (ml <= 0) {
            throw new IllegalArgumentException("La cantidad de agua debe ser positiva");
        }
        if (aguaActualMl + ml > capacidadAguaMl) {
            throw new IllegalStateException("Excede la capacidad de agua");
        }
        aguaActualMl += ml;
    }

    public void cargarGranos(int gramos) {
        if (gramos <= 0) {
            throw new IllegalArgumentException("La cantidad de granos debe ser positiva");
        }
        if (granosActualG + gramos > capacidadGranosG) {
            throw new IllegalStateException("Excede la capacidad de granos");
        }
        granosActualG += gramos;
    }

    public void servirEspresso() {
        servir(50, 10);
    }

    public void servirLungo() {
        servir(120, 15);
    }

    private void servir(int aguaNecesaria, int granosNecesarios) {
        if (aguaActualMl < aguaNecesaria || granosActualG < granosNecesarios) {
            throw new IllegalStateException("Recursos insuficientes para preparar café");
        }
        aguaActualMl -= aguaNecesaria;
        granosActualG -= granosNecesarios;
        tazasServidas++;
    }

    public void vaciar() {
        aguaActualMl = 0;
        granosActualG = 0;
    }

    public int aguaDisponibleMl() {
        return aguaActualMl;
    }

    public int granosDisponiblesG() {
        return granosActualG;
    }

    public int tazasServidas() {
        return tazasServidas;
    }
}
