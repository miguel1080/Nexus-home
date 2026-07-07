package br.com.gestcondominio.people.repository;

import br.com.gestcondominio.people.entities.Resident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResidentRepository extends JpaRepository<Resident, Long> {}