package com.financaclara.controller;

import com.financaclara.dto.GastoRequest;
import com.financaclara.dto.GastoResponse;
import com.financaclara.service.GastoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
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
@RequestMapping("/api/gastos")
public class GastoController {

    private final GastoService gastoService;

    public GastoController(GastoService gastoService) {
        this.gastoService = gastoService;
    }

    @GetMapping
    public List<GastoResponse> listar(
            @RequestParam @Min(1) @Max(12) Integer mes,
            @RequestParam @Min(1900) Integer ano
    ) {
        return gastoService.listar(mes, ano);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GastoResponse criar(@Valid @RequestBody GastoRequest request) {
        return gastoService.criar(request);
    }

    @PutMapping("/{id}")
    public GastoResponse atualizar(@PathVariable Long id, @Valid @RequestBody GastoRequest request) {
        return gastoService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        gastoService.deletar(id);
    }
}
