package com.financaclara.repository;

import com.financaclara.model.Meta;
import com.financaclara.model.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MetaRepository extends JpaRepository<Meta, Long> {

    List<Meta> findByUsuario(Usuario usuario);

    Optional<Meta> findByIdAndUsuario(Long id, Usuario usuario);
}
