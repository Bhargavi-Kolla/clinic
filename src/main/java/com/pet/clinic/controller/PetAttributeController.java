package com.pet.clinic.controller;


import com.pet.clinic.dto.CreatePetAttributeRequest;
import com.pet.clinic.dto.PetAttributeResponse;
import com.pet.clinic.service.PetAttributeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PetAttributeController {

    private final PetAttributeService service;

    public PetAttributeController(PetAttributeService service) {
        this.service = service;
    }

    // Create or replace attributes for a given Pet Type (idempotent by typeId)
    @PostMapping("/pet-types/{typeId}/attributes")
    public ResponseEntity<PetAttributeResponse> createOrReplace(
            @PathVariable Integer typeId,
            @Valid @RequestBody CreatePetAttributeRequest req
    ) {
        return ResponseEntity.ok(service.createOrReplace(typeId, req));
    }

    // Fetch attributes for a given Pet Type
    @GetMapping("/pet-types/{typeId}/attributes")
    public ResponseEntity<PetAttributeResponse> getByType(@PathVariable Integer typeId) {
        return ResponseEntity.ok(service.getByType(typeId));
    }

    // (Optional) Fetch single attributes row by its id
    @GetMapping("/pet-attributes/{id}")
    public ResponseEntity<PetAttributeResponse> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }
}
