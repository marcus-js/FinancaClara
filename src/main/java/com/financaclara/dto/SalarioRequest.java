package com.financaclara.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record SalarioRequest(
        @NotNull @Positive BigDecimal valor,
        @NotNull @Min(1) @Max(12) Integer mes,
        @NotNull @Min(1900) Integer ano
) {
}
