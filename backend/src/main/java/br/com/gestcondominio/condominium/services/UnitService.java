package br.com.gestcondominio.condominium.services;

import br.com.gestcondominio.condominium.dto.UnitRequest;
import br.com.gestcondominio.condominium.dto.UnitResponse;
import br.com.gestcondominio.condominium.entities.Condominium;
import br.com.gestcondominio.condominium.entities.Unit;
import br.com.gestcondominio.condominium.enums.UnitType;
import br.com.gestcondominio.condominium.repository.UnitRepository;
import br.com.gestcondominio.core.enums.BlockUnit;
import br.com.gestcondominio.core.enums.SituationUnit;
import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.people.entities.Resident;
import br.com.gestcondominio.people.services.ResidentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class UnitService {
    private final UnitRepository unitRepository;
    private final CondominiumService condominiumService;
    private final ResidentService residentService;

    public UnitService(UnitRepository unitRepository, CondominiumService condominiumService, ResidentService residentService) {
        this.unitRepository = unitRepository;
        this.condominiumService = condominiumService;
        this.residentService = residentService;
    }

    @Transactional
    public UnitResponse create(UnitRequest request) {
        Condominium condominium = condominiumService.getById(request.condominiumId());
        Resident resident = residentService.getById(request.residentId());
        Unit entity = new Unit();
        applyRequest(entity, request);
        entity.setCondominium(condominium);
        entity.setResident(resident);
        return toResponse(unitRepository.save(entity));
    }

    @Transactional
    public UnitResponse update(Long id, UnitRequest request) {
        Unit entity = getById(id);
        Condominium condominium = condominiumService.getById(request.condominiumId());
        Resident resident = residentService.getById(request.residentId());
        applyRequest(entity, request);
        entity.setCondominium(condominium);
        entity.setResident(resident);
        return toResponse(unitRepository.save(entity));
    }

    public List<UnitResponse> findAll() {
        return unitRepository.findAll().stream().map(this::toResponse).toList();
    }

    public List<Unit> findActiveUnits() { return unitRepository.findByActiveTrue(); }

    public List<UnitResponse> findActiveUnitResponses() {
        return findActiveUnits().stream().map(this::toResponse).toList();
    }

    public UnitResponse getByCodeResponse(String code) {
        return toResponse(getByCode(code));
    }

    public UnitResponse findById(Long id) {
        return toResponse(getById(id));
    }

    public Unit getByCode(String code) { return unitRepository.findByCode(code).orElseThrow(() -> new DomainException("Unit not found")); }

    public Unit getById(Long id) { return unitRepository.findById(id).orElseThrow(() -> new DomainException("Unit not found")); }

    @Transactional
    public void delete(Long id) {
        unitRepository.delete(getById(id));
    }

    public void validatePermillage() {
        BigDecimal total = unitRepository.findByActiveTrue().stream()
                .map(Unit::getPermillage)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        if (total.compareTo(new BigDecimal("1000.0000")) != 0 && total.compareTo(new BigDecimal("1000")) != 0) {
            throw new DomainException("Active unit permillage must total exactly 1000. Current total: " + total);
        }
    }

    private void applyRequest(Unit entity, UnitRequest request) {
        entity.setCode(request.code());
        entity.setNum(request.num());
        entity.setStreet(request.street());
        if (request.block() != null) entity.setBlock(BlockUnit.valueOf(request.block()));
        if (request.situation() != null) entity.setSituation(SituationUnit.valueOf(request.situation()));
        entity.setPermillage(request.permillage());
        entity.setActive(request.active());
        entity.setType(UnitType.valueOf(request.type()));
    }

    private UnitResponse toResponse(Unit entity) {
        String residentName = null;
        String residentCpf = null;
        String email = null;
        if (entity.getResident() != null && entity.getResident().getPerson() != null) {
            residentName = entity.getResident().getPerson().getName();
            residentCpf = entity.getResident().getPerson().getCpf();
            email = entity.getResident().getPerson().getEmail();
        }
        String block = entity.getBlock() != null ? entity.getBlock().name() : null;
        String situation = entity.getSituation() != null ? entity.getSituation().name() : null;
        Long residentId = entity.getResident() != null ? entity.getResident().getId() : null;
        return new UnitResponse(
                entity.getId(), entity.getCode(), entity.getNum(), entity.getStreet(),
                block, situation,
                entity.getPermillage(), entity.isActive(),
                entity.getType().name(), entity.getCondominium().getId(),
                entity.getCondominium().getName(),
                residentId, residentName, residentCpf, email);
    }
}
