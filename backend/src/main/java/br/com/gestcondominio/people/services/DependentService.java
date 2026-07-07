package br.com.gestcondominio.people.services;

import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.people.dto.DependentRequest;
import br.com.gestcondominio.people.dto.DependentResponse;
import br.com.gestcondominio.people.entities.Dependent;
import br.com.gestcondominio.people.entities.Person;
import br.com.gestcondominio.people.entities.Resident;
import br.com.gestcondominio.people.enums.ClassificationDependent;
import br.com.gestcondominio.people.repository.DependentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DependentService {

    private final DependentRepository repository;
    private final ResidentService residentService;
    private final PersonService personService;

    public DependentService(DependentRepository repository, ResidentService residentService, PersonService personService) {
        this.repository = repository;
        this.residentService = residentService;
        this.personService = personService;
    }

    @Transactional
    public DependentResponse create(DependentRequest request) {
        Resident resident = residentService.getById(request.residentId());
        Person person = personService.getById(request.personId());
        Dependent entity = new Dependent();
        entity.setResident(resident);
        entity.setPerson(person);
        entity.setClassification(ClassificationDependent.valueOf(request.classification()));
        return toResponse(repository.save(entity));
    }

    @Transactional
    public DependentResponse update(Long id, DependentRequest request) {
        Dependent entity = getById(id);
        entity.setResident(residentService.getById(request.residentId()));
        entity.setPerson(personService.getById(request.personId()));
        entity.setClassification(ClassificationDependent.valueOf(request.classification()));
        return toResponse(repository.save(entity));
    }

    public DependentResponse findById(Long id) { return toResponse(getById(id)); }

    public List<DependentResponse> findAll() { return repository.findAll().stream().map(this::toResponse).toList(); }

    @Transactional
    public void delete(Long id) { repository.delete(getById(id)); }

    public Dependent getById(Long id) { return repository.findById(id).orElseThrow(() -> new DomainException("Dependent not found")); }

    private DependentResponse toResponse(Dependent entity) {
        return new DependentResponse(
                entity.getId(), entity.getResident().getId(),
                entity.getPerson().getId(), entity.getPerson().getName(),
                entity.getClassification().name());
    }
}