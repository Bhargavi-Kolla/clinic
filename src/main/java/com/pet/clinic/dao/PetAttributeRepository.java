package com.pet.clinic.dao;

import com.pet.clinic.entity.PetAttribute;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PetAttributeRepository extends JpaRepository<PetAttribute, Integer> {
    Optional<PetAttribute> findByTypeId(Integer typeId);
    boolean existsByTypeId(Integer typeId);
}
