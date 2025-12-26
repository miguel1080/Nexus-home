package br.com.GCprot.services; 

import java.util.List;

import br.com.GCprot.entities.Occurrence;
import br.com.GCprot.repository.OccurrenceRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; 

@Service
public class OccurrenceService {

    @Autowired
    private OccurrenceRepository occurrenceRepository;

    public Occurrence createOccurrence(Occurrence occurrence) {
        return occurrenceRepository.save(occurrence);
    }

   @Transactional
    public Occurrence updateOccurrence(Occurrence occurrenceUpdated) {
        Occurrence occurrence = occurrenceRepository.findById(occurrenceUpdated.getId())
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar ocorrência para atualizar"));
        
        
        occurrence.setDescription(occurrenceUpdated.getDescription());
        occurrence.setType(occurrenceUpdated.getType());
        occurrence.setName(occurrenceUpdated.getName());
        
       
        occurrence.setVality(occurrenceUpdated.getVality()); 

        return occurrenceRepository.save(occurrence);
    }

    @Transactional
    public boolean deleteOccurrence(int occurrenceId) {
        Occurrence occurrence = occurrenceRepository.findById(occurrenceId)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar usuário para deletar"));
        occurrenceRepository.delete(occurrence);
        return true;
    }

    public Occurrence readOccurrence(int occurrenceId) {
        Occurrence occurrence = occurrenceRepository.findById(occurrenceId)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar usuário para ler"));
        return occurrence;
    }

    public List<Occurrence> readOccurrenceAll() {
        return occurrenceRepository.findAll();
    }
}