package com.financaclara.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SalarioResponse(
        Long id,
        BigDecimal valor,
        Integer mes,
        Integer ano,
        LocalDateTime criadoEm
) {
}
