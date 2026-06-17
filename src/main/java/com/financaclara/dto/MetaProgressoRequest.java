package com.financaclara.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record MetaProgressoRequest(@NotNull @PositiveOrZero BigDecimal valorGuardado) {
}
