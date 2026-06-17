package com.financaclara.controller;

import com.financaclara.dto.ResumoResponse;
import com.financaclara.service.ResumoService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/resumo")
public class ResumoController {

    private final ResumoService resumoService;

    public ResumoController(ResumoService resumoService) {
        this.resumoService = resumoService;
    }

    @GetMapping
    public ResumoResponse gerar(
            @RequestParam @Min(1) @Max(12) Integer mes,
            @RequestParam @Min(1900) Integer ano
    ) {
        return resumoService.gerar(mes, ano);
    }
}
