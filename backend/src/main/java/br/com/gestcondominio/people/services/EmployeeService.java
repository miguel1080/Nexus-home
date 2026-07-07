package br.com.gestcondominio.people.services;

import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.people.dto.EmployeeRequest;
import br.com.gestcondominio.people.dto.EmployeeResponse;
import br.com.gestcondominio.people.entities.Employee;
import br.com.gestcondominio.people.entities.Person;
import br.com.gestcondominio.people.enums.Function;
import br.com.gestcondominio.people.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final PersonService personService;

    public EmployeeService(EmployeeRepository repository, PersonService personService) {
        this.repository = repository;
        this.personService = personService;
    }

    @Transactional
    public EmployeeResponse create(EmployeeRequest request) {
        Person person = personService.getById(request.personId());
        Employee entity = new Employee();
        applyRequest(entity, request);
        entity.setPerson(person);
        return toResponse(repository.save(entity));
    }

    @Transactional
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee entity = getById(id);
        entity.setPerson(personService.getById(request.personId()));
        applyRequest(entity, request);
        return toResponse(repository.save(entity));
    }

    public EmployeeResponse findById(Long id) { return toResponse(getById(id)); }

    public List<EmployeeResponse> findAll() { return repository.findAll().stream().map(this::toResponse).toList(); }

    @Transactional
    public void delete(Long id) { repository.delete(getById(id)); }

    public Employee getById(Long id) { return repository.findById(id).orElseThrow(() -> new DomainException("Employee not found")); }

    private void applyRequest(Employee entity, EmployeeRequest request) {
        entity.setFunction(Function.valueOf(request.function()));
        entity.setWage(request.wage());
        entity.setDescription(request.description());
    }

    private EmployeeResponse toResponse(Employee entity) {
        return new EmployeeResponse(
                entity.getId(), entity.getPerson().getId(),
                entity.getPerson().getName(), entity.getFunction().name(),
                entity.getWage(), entity.getDescription());
    }
}