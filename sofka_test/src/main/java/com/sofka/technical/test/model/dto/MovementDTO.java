package com.sofka.technical.test.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class MovementDTO {

    @Builder.Default
    private BigDecimal valor =  BigDecimal.ZERO;
    private String numeroCuenta;
    private String descripcion;

}