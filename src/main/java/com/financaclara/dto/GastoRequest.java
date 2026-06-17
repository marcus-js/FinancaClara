package com.financaclara.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record GastoRequest(
        @NotBlank String descricao,
        @NotNull @Positive BigDecimal valor,
        @NotBlank String categoria,
        @NotNull @Min(1) @Max(12) Integer mes,
        @NotNull @Min(1900) Integer ano
) {
}
