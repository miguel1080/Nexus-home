package br.com.GCprot.services; 

import java.util.List;

import br.com.GCprot.entities.Unit;
import br.com.GCprot.repository.UnitRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UnitService {

    @Autowired
    private UnitRepository unitRepository;


    @Transactional
    public Unit createUnit(Unit unit) {
        return unitRepository.save(unit);
    }

    @Transactional
    public Unit updateUnit(int id, Unit unitUpdated) {
        Unit unitBank = unitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar unidade para atualizar"));
        
       
        unitBank.setStreet(unitUpdated.getStreet());
        unitBank.setSituation(unitUpdated.getSituation());
        unitBank.setBlock(unitUpdated.getBlock());
        unitBank.setNum(unitUpdated.getNum());
        unitBank.setResident(unitUpdated.getResident());

        return unitRepository.save(unitBank);
    }



    @Transactional
    public boolean deleteUnit(int unitId) {
        Unit unit = unitRepository.findById(unitId)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar usuário para deletar"));
        unitRepository.delete(unit);
        return true;
    }

    public Unit readUnit(int unitId) {
        Unit unit = unitRepository.findById(unitId)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar usuário para ler"));
        return unit;
    }

    public List<Unit> readUnitAll() {
        return unitRepository.findAll();
    }
}
