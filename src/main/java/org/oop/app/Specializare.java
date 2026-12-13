package org.oop.app;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor @RequiredArgsConstructor
public class Specializare {
    @Id @EqualsAndHashCode.Include
    @Positive(message = "Id-ul specializarii trebuie sa fie o valoare pozitiva!")
    @NonNull private Integer idSpecializare;

    @NotBlank(message = "Denumirea specializarii trebuie sa fie specificata!")
    @NonNull private String denumire;

    @PositiveOrZero(message = "Tariful consultatiei nu poate fi negativ!")
    @NonNull private Double tarifConsultatie;
}
