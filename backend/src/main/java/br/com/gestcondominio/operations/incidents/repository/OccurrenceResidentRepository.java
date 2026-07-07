package br.com.gestcondominio.operations.incidents.repository;

import br.com.gestcondominio.operations.incidents.entities.OccurrenceResident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OccurrenceResidentRepository extends JpaRepository<OccurrenceResident, Long> {}