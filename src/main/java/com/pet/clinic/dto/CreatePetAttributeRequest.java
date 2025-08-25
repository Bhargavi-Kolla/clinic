package com.pet.clinic.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/** Incoming payload for create/replace attributes for a given pet type. */
@Getter @Setter
public class CreatePetAttributeRequest {

    /** Example: CALM, ACTIVE, FRIENDLY */
    @NotBlank
    @Size(max = 50)
    private String temperament;

    @NotNull @DecimalMin("0.1") @DecimalMax("999999.99")
    private BigDecimal lengthCm;

    @NotNull @DecimalMin("0.1") @DecimalMax("999999.99")
    private BigDecimal weightKg;

    @Size(max = 255)
    private String notes;
}
