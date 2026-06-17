package com.financaclara.service;

import com.financaclara.dto.MetaProgressoRequest;
import com.financaclara.dto.MetaRequest;
import com.financaclara.dto.MetaResponse;
import com.financaclara.model.Meta;
import com.financaclara.model.Usuario;
import com.financaclara.repository.MetaRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MetaService {

    private final MetaRepository metaRepository;
    private final CurrentUserService currentUserService;

    public MetaService(MetaRepository metaRepository, CurrentUserService currentUserService) {
        this.metaRepository = metaRepository;
        this.currentUserService = currentUserService;
    }

    public List<MetaResponse> listar() {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        return metaRepository.findByUsuario(usuario)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public MetaResponse criar(MetaRequest request) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        Meta meta = Meta.builder()
                .usuario(usuario)
                .nome(request.nome())
                .valorAlvo(request.valorAlvo())
                .prazoMeses(request.prazoMeses())
                .build();

        return toResponse(metaRepository.save(meta));
    }

    public MetaResponse atualizarProgresso(Long id, MetaProgressoRequest request) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        Meta meta = metaRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Meta nao encontrada"));

        meta.setValorGuardado(request.valorGuardado());
        return toResponse(metaRepository.save(meta));
    }

    public void deletar(Long id) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        Meta meta = metaRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Meta nao encontrada"));
        metaRepository.delete(meta);
    }

    private MetaResponse toResponse(Meta meta) {
        return new MetaResponse(
                meta.getId(),
                meta.getNome(),
                meta.getValorAlvo(),
                meta.getPrazoMeses(),
                meta.getValorGuardado(),
                meta.getAtiva(),
                meta.getCriadoEm()
        );
    }
}
