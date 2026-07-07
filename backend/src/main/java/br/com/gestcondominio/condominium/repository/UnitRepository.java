package br.com.gestcondominio.condominium.repository;

import br.com.gestcondominio.condominium.entities.Unit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface UnitRepository extends JpaRepository<Unit, Long> {
    Optional<Unit> findByCode(String code);
    List<Unit> findByActiveTrue();
}
