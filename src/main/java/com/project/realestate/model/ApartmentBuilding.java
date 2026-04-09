package com.project.realestate.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "apartment_building")
@Getter
@Setter
@NoArgsConstructor
public class ApartmentBuilding {
    /**
     * Идентификатор дома.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long buildingId;

    /**
     * Улица дома.
     */
    @Column(name = "street", nullable = false)
    @NotBlank(message = "Улица дома не должна быть пустой")
    @Size(max = 50, message = "Улица дома не должна превышать 50 символов")
    private String street;

    /**
     * Номер дома.
     */
    @Column(name = "number", nullable = false)
    @Min(value = 1, message = "Номер дома должен быть не меньше 1")
    private int number;

    /**
     * Корпус или крыло дома.
     */
    @Column(name = "wing")
    @Size(max = 50, message = "Корпус дома не должен превышать 50 символов")
    private String wing;

    /**
     * Список квартир в доме.
     */
    @OneToMany(mappedBy = "building", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Apartment> apartments = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ApartmentBuilding that)) {
            return false;
        }
        return buildingId != null && Objects.equals(buildingId, that.buildingId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(buildingId);
    }
}
