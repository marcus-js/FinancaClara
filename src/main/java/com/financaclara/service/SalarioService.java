package com.financaclara.service;

import com.financaclara.dto.SalarioRequest;
import com.financaclara.dto.SalarioResponse;
import com.financaclara.dto.SalarioUpdateRequest;
import com.financaclara.model.Salario;
import com.financaclara.model.Usuario;
import com.financaclara.repository.SalarioRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SalarioService {

    private final SalarioRepository salarioRepository;
    private final CurrentUserService currentUserService;

    public SalarioService(SalarioRepository salarioRepository, CurrentUserService currentUserService) {
        this.salarioRepository = salarioRepository;
        this.currentUserService = currentUserService;
    }

    public List<SalarioResponse> listar(Integer mes, Integer ano) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        return salarioRepository.findByUsuarioAndMesAndAno(usuario, mes, ano)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public SalarioResponse criar(SalarioRequest request) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        Salario salario = Salario.builder()
                .usuario(usuario)
                .valor(request.valor())
                .mes(request.mes())
                .ano(request.ano())
                .build();

        return toResponse(salarioRepository.save(salario));
    }

    public SalarioResponse atualizar(Long id, SalarioUpdateRequest request) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        Salario salario = salarioRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Salario nao encontrado"));

        salario.setValor(request.valor());
        return toResponse(salarioRepository.save(salario));
    }

    private SalarioResponse toResponse(Salario salario) {
        return new SalarioResponse(
                salario.getId(),
                salario.getValor(),
                salario.getMes(),
                salario.getAno(),
                salario.getCriadoEm()
        );
    }
}
