package br.com.gestcondominio.people.repository;

import br.com.gestcondominio.people.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {}