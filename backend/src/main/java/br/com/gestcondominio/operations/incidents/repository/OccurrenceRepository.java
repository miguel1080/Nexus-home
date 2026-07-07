package br.com.gestcondominio.operations.incidents.repository;

import br.com.gestcondominio.operations.incidents.entities.Occurrence;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OccurrenceRepository extends JpaRepository<Occurrence, Long> {}