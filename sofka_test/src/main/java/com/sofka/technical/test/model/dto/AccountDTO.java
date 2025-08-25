package com.sofka.technical.test.model.dto;

import com.sofka.technical.test.model.types.AccountType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author David Mogrovejo
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class AccountDTO {
    private String numeroCuenta;
    private AccountType tipo;
    private BigDecimal saldoInicial;
    private String  cliente;
    @Builder.Default
    private boolean estado =  true;

    @Override
    public String toString() {
        return "AccountDTO{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", tipo=" + tipo +
                ", saldoInicial=" + saldoInicial +
                ", cliente='" + cliente + '\'' +
                ", estado=" + estado +
                '}';
    }
}