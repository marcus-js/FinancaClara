package com.financaclara.repository;

import com.financaclara.model.Salario;
import com.financaclara.model.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalarioRepository extends JpaRepository<Salario, Long> {

    List<Salario> findByUsuarioAndMesAndAno(Usuario usuario, Integer mes, Integer ano);

    Optional<Salario> findByIdAndUsuario(Long id, Usuario usuario);
}
