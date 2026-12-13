package org.oop.app;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor @RequiredArgsConstructor
public class Tratament {
    @Id @EqualsAndHashCode.Include
    @Positive(message = "Id-ul tratamentului trebuie sa fie o valoare pozitiva!")
    @NonNull private Integer idTratament;

    @NotBlank(message = "Denumirea tratamentului trebuie sa fie specificata!")
    @NonNull private String denumire;

    @Positive(message = "Pretul tratamentului trebuie sa fie o valoare pozitiva!")
    @Max(value = 50000, message = "Pretul tratamentului nu trebuie sa depaseasca 50000 de lei!")
    @NonNull private Double pret;

    @NotNull(message = "Specializarea tratamentului trebuie sa fie specificata!")
    @ManyToOne
    @NonNull private Specializare specializare;
}
