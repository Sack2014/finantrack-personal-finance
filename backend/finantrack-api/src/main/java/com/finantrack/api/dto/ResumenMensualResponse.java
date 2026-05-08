package com.finantrack.api.dto;

import java.math.BigDecimal;

public class ResumenMensualResponse {

    private int mes;
    private int anio;
    private BigDecimal totalIngresos;
    private BigDecimal totalGastos;
    private BigDecimal balance;

    public ResumenMensualResponse(int mes, int anio, BigDecimal totalIngresos, BigDecimal totalGastos) {
        this.mes = mes;
        this.anio = anio;
        this.totalIngresos = totalIngresos;
        this.totalGastos = totalGastos;
        this.balance = totalIngresos.subtract(totalGastos);
    }

    public int getMes() {
        return mes;
    }

    public int getAnio() {
        return anio;
    }

    public BigDecimal getTotalIngresos() {
        return totalIngresos;
    }

    public BigDecimal getTotalGastos() {
        return totalGastos;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
