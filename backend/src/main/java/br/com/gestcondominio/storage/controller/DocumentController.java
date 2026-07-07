package br.com.gestcondominio.storage.controller;

import br.com.gestcondominio.storage.entities.DocumentFile;
import br.com.gestcondominio.storage.repository.DocumentFileRepository;
import br.com.gestcondominio.storage.services.FileSystemStorageService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentFileRepository documentFileRepository;
    private final FileSystemStorageService fileSystemStorageService;

    public DocumentController(DocumentFileRepository documentFileRepository,
                               FileSystemStorageService fileSystemStorageService) {
        this.documentFileRepository = documentFileRepository;
        this.fileSystemStorageService = fileSystemStorageService;
    }

    @GetMapping("/history")
    public List<DocumentFile> getHistory(@RequestParam String unitCode) {
        return documentFileRepository.findByUnitCodeOrderByCreationDateDesc(unitCode);
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> download(@PathVariable Long id) {
        DocumentFile doc = documentFileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found: " + id));
        byte[] content = fileSystemStorageService.loadFile(doc.getFilePath());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + doc.getFileName() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(content);
    }
}