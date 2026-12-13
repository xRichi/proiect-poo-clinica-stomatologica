package org.oop.app;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor @RequiredArgsConstructor
public class Medic {
    @Id @EqualsAndHashCode.Include
    @Positive(message = "Id-ul medicului trebuie sa fie o valoare pozitiva!")
    @NonNull private Integer idMedic;

    @NotBlank(message = "Numele medicului trebuie sa fie specificat!")
    @NonNull private String nume;

    @NotNull(message = "Specializarea medicului trebuie sa fie specificata!")
    @ManyToOne
    @NonNull private Specializare specializare;
}
