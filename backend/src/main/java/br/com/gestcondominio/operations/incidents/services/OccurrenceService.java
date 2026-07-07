package br.com.gestcondominio.operations.incidents.services;

import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.operations.incidents.dto.OccurrenceRequest;
import br.com.gestcondominio.operations.incidents.dto.OccurrenceResponse;
import br.com.gestcondominio.operations.incidents.entities.Occurrence;
import br.com.gestcondominio.operations.incidents.enums.TypeOccurrance;
import br.com.gestcondominio.operations.incidents.repository.OccurrenceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OccurrenceService {

    private final OccurrenceRepository repository;

    public OccurrenceService(OccurrenceRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public OccurrenceResponse create(OccurrenceRequest request) {
        Occurrence entity = new Occurrence();
        applyRequest(entity, request);
        return toResponse(repository.save(entity));
    }

    @Transactional
    public OccurrenceResponse update(Long id, OccurrenceRequest request) {
        Occurrence entity = getById(id);
        applyRequest(entity, request);
        return toResponse(repository.save(entity));
    }

    public OccurrenceResponse findById(Long id) {
        return toResponse(getById(id));
    }

    public List<OccurrenceResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(getById(id));
    }

    public Occurrence getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new DomainException("Occurrence not found"));
    }

    private void applyRequest(Occurrence entity, OccurrenceRequest request) {
        entity.setName(request.name());
        entity.setDescription(request.description());
        entity.setVality(request.vality());
        entity.setType(TypeOccurrance.valueOf(request.type()));
    }

    private OccurrenceResponse toResponse(Occurrence entity) {
        return new OccurrenceResponse(
                entity.getId(), entity.getName(), entity.getDescription(),
                entity.getVality(), entity.getType().name());
    }
}