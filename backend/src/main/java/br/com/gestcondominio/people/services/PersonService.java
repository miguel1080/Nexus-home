package br.com.gestcondominio.people.services;

import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.people.dto.PersonRequest;
import br.com.gestcondominio.people.dto.PersonResponse;
import br.com.gestcondominio.people.entities.Person;
import br.com.gestcondominio.people.repository.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PersonService {

    private final PersonRepository repository;

    public PersonService(PersonRepository repository) { this.repository = repository; }

    @Transactional
    public PersonResponse create(PersonRequest request) {
        Person entity = new Person();
        applyRequest(entity, request);
        return toResponse(repository.save(entity));
    }

    @Transactional
    public PersonResponse update(Long id, PersonRequest request) {
        Person entity = getById(id);
        applyRequest(entity, request);
        return toResponse(repository.save(entity));
    }

    public PersonResponse findById(Long id) { return toResponse(getById(id)); }

    public List<PersonResponse> findAll() { return repository.findAll().stream().map(this::toResponse).toList(); }

    @Transactional
    public void delete(Long id) { repository.delete(getById(id)); }

    public Person getById(Long id) { return repository.findById(id).orElseThrow(() -> new DomainException("Person not found")); }

    private void applyRequest(Person entity, PersonRequest request) {
        entity.setName(request.name());
        entity.setEmail(request.email());
        entity.setCpf(request.cpf());
        entity.setDateOfBirth(request.dateOfBirth());
    }

    private PersonResponse toResponse(Person entity) {
        return new PersonResponse(entity.getId(), entity.getName(), entity.getEmail(), entity.getCpf(), entity.getDateOfBirth());
    }
}