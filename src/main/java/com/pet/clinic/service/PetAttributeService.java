package com.pet.clinic.service;


import com.pet.clinic.dao.PetAttributeRepository;
import com.pet.clinic.dto.CreatePetAttributeRequest;
import com.pet.clinic.dto.PetAttributeResponse;
import com.pet.clinic.entity.PetAttribute;
import com.pet.clinic.entity.PetTypeKind;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PetAttributeService {

    private final PetAttributeRepository repo;

    public PetAttributeService(PetAttributeRepository repo) {
        this.repo = repo;
    }

    /** Create new or replace existing attributes for a given Pet Type. */
    @Transactional
    public PetAttributeResponse createOrReplace(Integer typeId, CreatePetAttributeRequest req) {
        PetAttribute entity = repo.findByTypeId(typeId).orElseGet(PetAttribute::new);
        entity.setTypeId(typeId);
        entity.setTemperament(req.getTemperament());
        entity.setLengthCm(req.getLengthCm());
        entity.setWeightKg(req.getWeightKg());
        entity.setNotes(req.getNotes());

        PetAttribute saved = repo.save(entity);
        return toDto(saved);
    }

    /** Read attributes by Pet Type id. */
    @Transactional(readOnly = true)
    public PetAttributeResponse getByType(Integer typeId) {
        PetAttribute pa = repo.findByTypeId(typeId)
                .orElseThrow(() -> new IllegalArgumentException("No attributes found for typeId=" + typeId));
        return toDto(pa);
    }

    /** Optional: read by attributes id. */
    @Transactional(readOnly = true)
    public PetAttributeResponse getById(Integer id) {
        PetAttribute pa = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Attributes not found id=" + id));
        return toDto(pa);
    }

    private PetAttributeResponse toDto(PetAttribute e) {
        return new PetAttributeResponse(
                e.getId(),
                e.getTypeId(),
                PetTypeKind.fromCodeOrDefault(e.getTypeId()),
                e.getTemperament(),
                e.getLengthCm(),
                e.getWeightKg(),
                e.getNotes()
        );
    }
}
