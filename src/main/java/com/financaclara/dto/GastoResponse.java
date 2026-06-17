package com.financaclara.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record GastoResponse(
        Long id,
        String descricao,
        BigDecimal valor,
        String categoria,
        Integer mes,
        Integer ano,
        LocalDateTime criadoEm
) {
}
