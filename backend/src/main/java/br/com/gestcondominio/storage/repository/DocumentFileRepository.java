package br.com.gestcondominio.storage.repository;

import br.com.gestcondominio.storage.entities.DocumentFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentFileRepository extends JpaRepository<DocumentFile, Long> {
    List<DocumentFile> findByUnitCodeOrderByCreationDateDesc(String unitCode);
}