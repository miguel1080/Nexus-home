package br.com.gestcondominio.people.repository;

import br.com.gestcondominio.people.entities.Dependent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DependentRepository extends JpaRepository<Dependent, Long> {
    List<Dependent> findByResidentId(Long residentId);
}