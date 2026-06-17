package com.financaclara.controller;

import com.financaclara.dto.SalarioRequest;
import com.financaclara.dto.SalarioResponse;
import com.financaclara.dto.SalarioUpdateRequest;
import com.financaclara.service.SalarioService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/salario")
public class SalarioController {

    private final SalarioService salarioService;

    public SalarioController(SalarioService salarioService) {
        this.salarioService = salarioService;
    }

    @GetMapping
    public List<SalarioResponse> listar(
            @RequestParam @Min(1) @Max(12) Integer mes,
            @RequestParam @Min(1900) Integer ano
    ) {
        return salarioService.listar(mes, ano);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SalarioResponse criar(@Valid @RequestBody SalarioRequest request) {
        return salarioService.criar(request);
    }

    @PutMapping("/{id}")
    public SalarioResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody SalarioUpdateRequest request
    ) {
        return salarioService.atualizar(id, request);
    }
}
