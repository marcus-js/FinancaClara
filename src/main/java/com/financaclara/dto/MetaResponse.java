package com.financaclara.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MetaResponse(
        Long id,
        String nome,
        BigDecimal valorAlvo,
        Integer prazoMeses,
        BigDecimal valorGuardado,
        Boolean ativa,
        LocalDateTime criadoEm
) {
}
