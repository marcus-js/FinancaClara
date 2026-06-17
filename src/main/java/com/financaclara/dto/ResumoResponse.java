package com.financaclara.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public record ResumoResponse(
        BigDecimal salario,
        BigDecimal totalGastos,
        BigDecimal saldoDisponivel,
        Map<String, BigDecimal> gastosPorCategoria,
        List<ResumoMetaResponse> metas
) {
}
