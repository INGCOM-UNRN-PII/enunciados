package ar.unrn;

public record DesgloseTarifa(
    double costoBase,
    double costoPeso,
    double costoDistancia,
    double recargoExpress,
    double total
) {}
