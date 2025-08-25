package com.pet.clinic.dto;
import com.pet.clinic.entity.PetTypeKind;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class PetAttributeResponse {
    private Integer id;
    private Integer typeId;            // original numeric id
    private PetTypeKind petTypeKind;   // NEW: derived from typeId
    private String temperament;
    private BigDecimal lengthCm;
    private BigDecimal weightKg;
    private String notes;
}

