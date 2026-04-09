package com.project.realestate.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(
        name = "application",
        uniqueConstraints = @UniqueConstraint(columnNames = {"client_id", "apartment_id"})
)
@Getter
@Setter
@NoArgsConstructor
public class Application {

    public enum Status { NEW, CONFIRMED, CANCELLED, COMPLETED }

    /**
     * Идентификатор заявки.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long applicationId;

    /**
     * Клиент, создавший заявку.
     */
    @NotNull(message = "Для заявки должен быть указан клиент")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    /**
     * Квартира, по которой создана заявка.
     */
    @NotNull(message = "Для заявки должна быть указана квартира")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "apartment_id", nullable = false)
    private Apartment apartment;

    /**
     * Текущий статус заявки.
     */
    @NotNull(message = "Статус заявки обязателен")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status = Status.NEW;

    /**
     * Предпочтительная дата и время просмотра.
     */
    @FutureOrPresent(message = "Дата просмотра не может быть в прошлом")
    @Column(name = "preferred_viewing_at")
    private LocalDateTime preferredViewingAt;

    /**
     * Комментарий клиента к заявке.
     */
    @Size(max = 500, message = "Комментарий не должен превышать 500 символов")
    @Column(name = "comment", columnDefinition = "text")
    private String comment;

    /**
     * Дата и время создания заявки.
     */
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /**
     * Дата и время последнего обновления заявки.
     */
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        var now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Application that)) {
            return false;
        }
        return applicationId != null && Objects.equals(applicationId, that.applicationId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(applicationId);
    }
}
