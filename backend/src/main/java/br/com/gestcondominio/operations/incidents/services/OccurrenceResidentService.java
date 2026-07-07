package br.com.gestcondominio.operations.incidents.services;

import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.operations.incidents.dto.OccurrenceResidentRequest;
import br.com.gestcondominio.operations.incidents.dto.OccurrenceResidentResponse;
import br.com.gestcondominio.operations.incidents.entities.Occurrence;
import br.com.gestcondominio.operations.incidents.entities.OccurrenceResident;
import br.com.gestcondominio.operations.incidents.repository.OccurrenceResidentRepository;
import br.com.gestcondominio.people.entities.Resident;
import br.com.gestcondominio.people.services.ResidentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OccurrenceResidentService {

    private final OccurrenceResidentRepository repository;
    private final OccurrenceService occurrenceService;
    private final ResidentService residentService;

    public OccurrenceResidentService(OccurrenceResidentRepository repository,
                                     OccurrenceService occurrenceService,
                                     ResidentService residentService) {
        this.repository = repository;
        this.occurrenceService = occurrenceService;
        this.residentService = residentService;
    }

    @Transactional
    public OccurrenceResidentResponse create(OccurrenceResidentRequest request) {
        Occurrence occurrence = occurrenceService.getById(request.occurrenceId());
        Resident resident = residentService.getById(request.residentId());
        OccurrenceResident entity = new OccurrenceResident();
        entity.setOccurrence(occurrence);
        entity.setResident(resident);
        return toResponse(repository.save(entity));
    }

    public OccurrenceResidentResponse findById(Long id) {
        return toResponse(getById(id));
    }

    public List<OccurrenceResidentResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(getById(id));
    }

    public OccurrenceResident getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new DomainException("OccurrenceResident not found"));
    }

    private OccurrenceResidentResponse toResponse(OccurrenceResident entity) {
        return new OccurrenceResidentResponse(
                entity.getId(),
                entity.getOccurrence().getId(),
                entity.getOccurrence().getName(),
                entity.getResident().getId(),
                entity.getResident().getPerson().getName());
    }
}