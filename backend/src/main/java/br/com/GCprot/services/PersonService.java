package br.com.GCprot.services; 

import java.util.List;

import br.com.GCprot.entities.Person;
import br.com.GCprot.repository.PersonRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    @Transactional
    public Person createPerson(Person newPerson) {
        return personRepository.save(newPerson);
    }
    
    @Transactional
    public Person updatePerson(Person personUpdated) {
        Person personBank = personRepository.findById(personUpdated.getId())
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar usuário para atualizar"));
        personBank.setName(personUpdated.getName());
        personBank.setCpf(personUpdated.getCpf());
        personBank.setDateOfBith(personUpdated.getDateOfBith());
        personBank.setEmail(personUpdated.getEmail());

        return personRepository.save(personBank);
    }

    @Transactional
    public boolean deletePerson(int personId) {
        Person person = personRepository.findById(personId)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar usuário para deletar"));
        personRepository.delete(person);
        return true;
    }

    public Person readPerson(int personId) {
        Person person = personRepository.findById(personId)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar usuário para ler"));
        return person;
    }

    public List<Person> readPersonAll() {
        return personRepository.findAll();
    }
}
