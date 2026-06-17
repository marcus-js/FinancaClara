package com.financaclara.service;

import com.financaclara.dto.ResumoMetaResponse;
import com.financaclara.dto.ResumoResponse;
import com.financaclara.model.Gasto;
import com.financaclara.model.Meta;
import com.financaclara.model.Salario;
import com.financaclara.model.Usuario;
import com.financaclara.repository.GastoRepository;
import com.financaclara.repository.MetaRepository;
import com.financaclara.repository.SalarioRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ResumoService {

    private static final int MONEY_SCALE = 2;

    private final SalarioRepository salarioRepository;
    private final GastoRepository gastoRepository;
    private final MetaRepository metaRepository;
    private final CurrentUserService currentUserService;

    public ResumoService(
            SalarioRepository salarioRepository,
            GastoRepository gastoRepository,
            MetaRepository metaRepository,
            CurrentUserService currentUserService
    ) {
        this.salarioRepository = salarioRepository;
        this.gastoRepository = gastoRepository;
        this.metaRepository = metaRepository;
        this.currentUserService = currentUserService;
    }

    public ResumoResponse gerar(Integer mes, Integer ano) {
        Usuario usuario = currentUserService.getUsuarioAutenticado();
        List<Salario> salarios = salarioRepository.findByUsuarioAndMesAndAno(usuario, mes, ano);
        List<Gasto> gastos = gastoRepository.findByUsuarioAndMesAndAno(usuario, mes, ano);
        List<Meta> metas = metaRepository.findByUsuario(usuario);

        BigDecimal salario = salarios.stream()
                .map(Salario::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalGastos = gastos.stream()
                .map(Gasto::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal saldoDisponivel = salario.subtract(totalGastos);

        Map<String, BigDecimal> gastosPorCategoria = gastos.stream()
                .collect(Collectors.groupingBy(
                        Gasto::getCategoria,
                        Collectors.reducing(BigDecimal.ZERO, Gasto::getValor, BigDecimal::add)
                ));

        List<ResumoMetaResponse> metasResumo = metas.stream()
                .filter(meta -> Boolean.TRUE.equals(meta.getAtiva()))
                .map(meta -> toResumoMeta(meta, saldoDisponivel))
                .toList();

        return new ResumoResponse(salario, totalGastos, saldoDisponivel, gastosPorCategoria, metasResumo);
    }

    private ResumoMetaResponse toResumoMeta(Meta meta, BigDecimal saldoDisponivel) {
        BigDecimal restante = meta.getValorAlvo().subtract(meta.getValorGuardado()).max(BigDecimal.ZERO);
        BigDecimal guardadoPorMesNecessario = dividirCeiling(restante, BigDecimal.valueOf(meta.getPrazoMeses()));
        boolean viavel = saldoDisponivel.compareTo(guardadoPorMesNecessario) >= 0;
        Integer mesesNecessarios = saldoDisponivel.compareTo(BigDecimal.ZERO) > 0
                ? dividirCeilingInteiro(restante, saldoDisponivel)
                : null;

        return new ResumoMetaResponse(
                meta.getId(),
                meta.getNome(),
                meta.getValorAlvo(),
                meta.getValorGuardado(),
                guardadoPorMesNecessario,
                viavel,
                mesesNecessarios
        );
    }

    private BigDecimal dividirCeiling(BigDecimal dividendo, BigDecimal divisor) {
        if (divisor.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return dividendo.divide(divisor, MONEY_SCALE, RoundingMode.CEILING);
    }

    private int dividirCeilingInteiro(BigDecimal dividendo, BigDecimal divisor) {
        if (divisor.compareTo(BigDecimal.ZERO) == 0) {
            return 0;
        }
        return dividendo.divide(divisor, 0, RoundingMode.CEILING).intValue();
    }
}
