package com.financaclara.repository;

import com.financaclara.model.Gasto;
import com.financaclara.model.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GastoRepository extends JpaRepository<Gasto, Long> {

    List<Gasto> findByUsuarioAndMesAndAno(Usuario usuario, Integer mes, Integer ano);

    Optional<Gasto> findByIdAndUsuario(Long id, Usuario usuario);
}
