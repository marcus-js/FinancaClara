package com.financaclara.dto;

import java.math.BigDecimal;

public record ResumoMetaResponse(
        Long id,
        String nome,
        BigDecimal valorAlvo,
        BigDecimal valorGuardado,
        BigDecimal guardadoPorMesNecessario,
        Boolean viavel,
        Integer mesesNecessarios
) {
}
