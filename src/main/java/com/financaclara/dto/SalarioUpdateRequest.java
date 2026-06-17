package com.financaclara.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record SalarioUpdateRequest(@NotNull @Positive BigDecimal valor) {
}
