package br.com.gestcondominio.people.services;

import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.people.dto.ResidentRequest;
import br.com.gestcondominio.people.dto.ResidentResponse;
import br.com.gestcondominio.people.entities.Person;
import br.com.gestcondominio.people.entities.Resident;
import br.com.gestcondominio.people.repository.ResidentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ResidentService {

    private final ResidentRepository repository;
    private final PersonService personService;

    public ResidentService(ResidentRepository repository, PersonService personService) {
        this.repository = repository;
        this.personService = personService;
    }

    @Transactional
    public ResidentResponse create(ResidentRequest request) {
        Person person = personService.getById(request.personId());
        Resident entity = new Resident();
        entity.setPerson(person);
        return toResponse(repository.save(entity));
    }

    public ResidentResponse findById(Long id) { return toResponse(getById(id)); }

    public List<ResidentResponse> findAll() { return repository.findAll().stream().map(this::toResponse).toList(); }

    @Transactional
    public void delete(Long id) { repository.delete(getById(id)); }

    public Resident getById(Long id) { return repository.findById(id).orElseThrow(() -> new DomainException("Resident not found")); }

    private ResidentResponse toResponse(Resident entity) {
        return new ResidentResponse(
                entity.getId(), entity.getPerson().getId(),
                entity.getPerson().getName(), entity.getPerson().getCpf(),
                entity.getPerson().getEmail());
    }
}