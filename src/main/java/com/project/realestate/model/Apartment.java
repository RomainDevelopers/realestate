package com.project.realestate.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(
        name = "apartment",
        uniqueConstraints = @UniqueConstraint(columnNames = {"building_id", "apartment_number"})
)
@Getter
@Setter
@NoArgsConstructor
public class Apartment {
    /**
     * Идентификатор квартиры.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long apartmentId;

    /**
     * Номер квартиры.
     */
    @Column(nullable = false)
    @Min(value = 1, message = "Номер квартиры должен быть не меньше 1")
    private int apartmentNumber;

    /**
     * Номер подъезда.
     */
    @Column(name = "entrance_number", nullable = false)
    @Min(value = 1, message = "Номер подъезда должен быть не меньше 1")
    private int entranceNumber;

    /**
     * Этаж квартиры.
     */
    @Column(nullable = false)
    @Min(value = 1, message = "Этаж должен быть не меньше 1")
    private int floor;

    /**
     * Количество комнат в квартире.
     */
    @Column(nullable = false)
    @Min(value = 1, message = "Количество комнат должно быть не меньше 1")
    private int roomsCount;

    /**
     * Площадь квартиры.
     */
    @Column(nullable = false, precision = 10, scale = 2)
    @NotNull(message = "Площадь квартиры обязательна")
    @DecimalMin(value = "1.0", message = "Площадь квартиры должна быть больше 1.0")
    private BigDecimal area;

    /**
     * Цена квартиры.
     */
    @Column(nullable = false, precision = 14, scale = 2)
    @NotNull(message = "Цена квартиры обязательна")
    @DecimalMin(value = "0.0", inclusive = false, message = "Цена квартиры должна быть больше 0")
    private BigDecimal price;

    /**
     * Дом, в которой находиться квартира.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id", nullable = false)
    private ApartmentBuilding building;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Apartment apartment)) {
            return false;
        }
        return apartmentId != null && Objects.equals(apartmentId, apartment.apartmentId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(apartmentId);
    }
}
