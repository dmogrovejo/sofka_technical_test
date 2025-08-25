package com.sofka.technical.test.model.dto;

import com.sofka.technical.test.model.types.AccountType;
import com.sofka.technical.test.model.types.MovementType;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class ReportDTO {
    private String fecha;
    private String cliente;
    private String numeroCuenta;
    private AccountType tipoCuenta;
    private BigDecimal saldoInicial;
    private boolean estado;
    private MovementType tipoMovimiento;
    private BigDecimal movimiento;
    private BigDecimal saldoDisponible;

    public ReportDTO(String fecha, String cliente, String numeroCuenta, AccountType tipoCuenta, BigDecimal saldoInicial, boolean estado, MovementType tipoMovimiento, BigDecimal movimiento, BigDecimal saldoDisponible) {
        this.fecha = fecha;
        this.cliente = cliente;
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.saldoInicial = saldoInicial;
        this.estado = estado;
        this.tipoMovimiento = tipoMovimiento;
        this.movimiento = movimiento;
        this.saldoDisponible = saldoDisponible;
    }
}