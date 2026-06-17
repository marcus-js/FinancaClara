package com.financaclara.service;

import com.financaclara.dto.GastoRequest;
import com.financaclara.dto.GastoResponse;
import com.financaclara.model.Gasto;
import com.financaclara.model.Usuario;
import com.financaclara.repository.GastoRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class GastoService {

    private final GastoRepository gastoRepository;
    private final CurrentUserService currentUserService;

    public GastoService(GastoRepository gastoRepository, CurrentUserService currentUserService) {
        this.gastoRepository = gastoRepository;
        this.currentUserService = currentUserService;
    }

    public List<GastoResponse> listar(Integer mes, Integer ano) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        return gastoRepository.findByUsuarioAndMesAndAno(usuario, mes, ano)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public GastoResponse criar(GastoRequest request) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        Gasto gasto = Gasto.builder()
                .usuario(usuario)
                .descricao(request.descricao())
                .valor(request.valor())
                .categoria(request.categoria())
                .mes(request.mes())
                .ano(request.ano())
                .build();

        return toResponse(gastoRepository.save(gasto));
    }

    public GastoResponse atualizar(Long id, GastoRequest request) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        Gasto gasto = gastoRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Gasto nao encontrado"));

        gasto.setDescricao(request.descricao());
        gasto.setValor(request.valor());
        gasto.setCategoria(request.categoria());
        gasto.setMes(request.mes());
        gasto.setAno(request.ano());

        return toResponse(gastoRepository.save(gasto));
    }

    public void deletar(Long id) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        Gasto gasto = gastoRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Gasto nao encontrado"));
        gastoRepository.delete(gasto);
    }

    private GastoResponse toResponse(Gasto gasto) {
        return new GastoResponse(
                gasto.getId(),
                gasto.getDescricao(),
                gasto.getValor(),
                gasto.getCategoria(),
                gasto.getMes(),
                gasto.getAno(),
                gasto.getCriadoEm()
        );
    }
}
