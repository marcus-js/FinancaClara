package com.financaclara.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record MetaRequest(
        @NotBlank String nome,
        @NotNull @Positive BigDecimal valorAlvo,
        @NotNull @Min(1) Integer prazoMeses
) {
}
