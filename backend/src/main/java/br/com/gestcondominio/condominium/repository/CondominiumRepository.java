package br.com.gestcondominio.condominium.repository;

import br.com.gestcondominio.condominium.entities.Condominium;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CondominiumRepository extends JpaRepository<Condominium, Long> {}
