package com.financaclara.controller;

import com.financaclara.dto.MetaProgressoRequest;
import com.financaclara.dto.MetaRequest;
import com.financaclara.dto.MetaResponse;
import com.financaclara.service.MetaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/metas")
public class MetaController {

    private final MetaService metaService;

    public MetaController(MetaService metaService) {
        this.metaService = metaService;
    }

    @GetMapping
    public List<MetaResponse> listar() {
        return metaService.listar();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MetaResponse criar(@Valid @RequestBody MetaRequest request) {
        return metaService.criar(request);
    }

    @PutMapping("/{id}/progresso")
    public MetaResponse atualizarProgresso(
            @PathVariable Long id,
            @Valid @RequestBody MetaProgressoRequest request
    ) {
        return metaService.atualizarProgresso(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        metaService.deletar(id);
    }
}
