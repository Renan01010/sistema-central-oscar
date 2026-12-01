package br.com.oscar.sistemacentral.repository;

import br.com.oscar.sistemacentral.entity.Voto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VotoRepository extends JpaRepository<Voto, Long> {
    boolean existsByUsuarioId(Long usuarioId);
}
