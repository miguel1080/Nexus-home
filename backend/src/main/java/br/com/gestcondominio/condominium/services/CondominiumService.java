package br.com.gestcondominio.condominium.services;

import br.com.gestcondominio.condominium.dto.CondominiumRequest;
import br.com.gestcondominio.condominium.dto.CondominiumResponse;
import br.com.gestcondominio.condominium.entities.Condominium;
import br.com.gestcondominio.condominium.repository.CondominiumRepository;
import br.com.gestcondominio.core.exceptions.DomainException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CondominiumService {
    private final CondominiumRepository condominiumRepository;

    public CondominiumService(CondominiumRepository condominiumRepository) {
        this.condominiumRepository = condominiumRepository;
    }

    @Transactional
    public CondominiumResponse create(CondominiumRequest request) {
        Condominium entity = new Condominium();
        entity.setName(request.name());
        entity.setAddress(request.address());
        entity.setPostalCode(request.postalCode());
        entity.setCity(request.city());
        entity.setPhone(request.phone());
        entity.setMobile(request.mobile());
        entity.setEmail(request.email());
        entity.setTaxNumber(request.taxNumber());
        return toResponse(condominiumRepository.save(entity));
    }

    @Transactional
    public CondominiumResponse update(Long id, CondominiumRequest request) {
        Condominium entity = getById(id);
        entity.setName(request.name());
        entity.setAddress(request.address());
        entity.setPostalCode(request.postalCode());
        entity.setCity(request.city());
        entity.setPhone(request.phone());
        entity.setMobile(request.mobile());
        entity.setEmail(request.email());
        entity.setTaxNumber(request.taxNumber());
        return toResponse(condominiumRepository.save(entity));
    }

    public List<CondominiumResponse> findAll() {
        return condominiumRepository.findAll().stream().map(this::toResponse).toList();
    }

    public CondominiumResponse findById(Long id) {
        return toResponse(getById(id));
    }

    @Transactional
    public void delete(Long id) {
        condominiumRepository.delete(getById(id));
    }

    public Condominium getById(Long id) {
        return condominiumRepository.findById(id).orElseThrow(() -> new DomainException("Condominium not found"));
    }

    private CondominiumResponse toResponse(Condominium entity) {
        return new CondominiumResponse(
                entity.getId(), entity.getName(), entity.getAddress(),
                entity.getPostalCode(), entity.getCity(), entity.getPhone(),
                entity.getMobile(), entity.getEmail(), entity.getTaxNumber());
    }
}
