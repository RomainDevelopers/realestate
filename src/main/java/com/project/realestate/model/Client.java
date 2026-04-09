package com.project.realestate.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "client")
@Getter
@Setter
@NoArgsConstructor
public class Client {
    /**
     * Идентификатор клиента.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    /**
     * Имя клиента.
     */
    @Column(name = "firstName", nullable = false)
    @NotBlank(message = "Имя не должно быть пустым")
    @Size(min = 2, max = 20, message = "Имя должно содержать от 2 до 20 символов")
    @Pattern(
            regexp = "^[A-Za-zА-Яа-яЁё]+(?:[ -][A-Za-zА-Яа-яЁё]+)*$",
            message = "Имя может содержать только буквы, одиночные пробелы и дефисы внутри слова"
    )
    private String firstName;

    /**
     * Фамилия клиента.
     */
    @Column(name = "lastName", nullable = false)
    @NotBlank(message = "Фамилия не должна быть пустой")
    @Size(min = 2, max = 20, message = "Фамилия должна содержать от 2 до 20 символов")
    @Pattern(
            regexp = "^[A-Za-zА-Яа-яЁё]+(?:[ -][A-Za-zА-Яа-яЁё]+)*$",
            message = "Фамилия может содержать только буквы, одиночные пробелы и дефисы внутри слова"
    )
    private String lastName;

    /**
     * Электронная почта клиента.
     */
    @Column(name = "email", unique = true, nullable = false)
    @NotBlank(message = "Email не должен быть пустым")
    @Email(message = "Email должен быть в корректном формате")
    private String email;

    /**
     * Телефон клиента.
     */
    @Column(name = "telephone", unique = true, nullable = false)
    @NotBlank(message = "Телефон не должен быть пустым")
    @Pattern(
            regexp = "^(\\+7|7|8)\\d{10}$",
            message = "Телефон должен быть в формате российского номера"
    )
    private String telephone;

    /**
     * Список заявок клиента.
     */
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Application> applications = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Client client)) {
            return false;
        }
        return clientId != null && Objects.equals(clientId, client.clientId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(clientId);
    }
}
