package com.pet.clinic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * Hibernate entity. Table will be auto-created/updated by Hibernate (ddl-auto=update).
 * Links logically to an existing Pet Type via typeId (FK optional; can be added later).
 */
@Entity
@Table(name = "pet_attributes")
@Data
@ToString
public class PetAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * ID of a Pet Type (e.g., Dog, Cat). Keep as simple FK-by-id to avoid coupling for now.
     * If you have a PetType entity, you can replace with @ManyToOne later.
     */
    @Column(name = "type_id", nullable = false)
    @NotNull
    private Integer typeId;

    @Column(name = "temperament", length = 50, nullable = false)
    @NotBlank
    @Size(max = 50)
    private String temperament;

    @Column(name = "length_cm", precision = 8, scale = 2, nullable = false)
    @NotNull
    @DecimalMin("0.1")
    @DecimalMax("999999.99")
    private BigDecimal lengthCm;

    @Column(name = "weight_kg", precision = 8, scale = 2, nullable = false)
    @NotNull
    @DecimalMin("0.1")
    @DecimalMax("999999.99")
    private BigDecimal weightKg;

    @Column(name = "notes", length = 255)
    @Size(max = 255)
    private String notes;

    @Column(name = "created_at", nullable = false, columnDefinition = "timestamp")
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", columnDefinition = "timestamp")
    private OffsetDateTime updatedAt;

    @PrePersist
    void onCreate() {
        this.createdAt = OffsetDateTime.now();
        this.updatedAt = OffsetDateTime.now();
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }
}
