package org.oop.app;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor @RequiredArgsConstructor
public class Pacient {
    @Id @EqualsAndHashCode.Include
    @Positive(message = "Id-ul pacientului trebuie sa fie o valoare pozitiva!")
    @NonNull private Integer idPacient;

    @NotBlank(message = "Numele pacientului trebuie sa fie specificat!")
    @NonNull private String nume;

    @Pattern(regexp = "07\\d{8}", message = "Telefonul trebuie sa aiba 10 cifre si sa inceapa cu 07!")
    @NonNull private String telefon;

    @Min(value = 0, message = "Varsta nu poate fi negativa!")
    @NonNull private Integer varsta;

    @Email(message = "Adresa de email nu este valida!")
    private String email;

    public String getDateFacturare() {
        return "Pacient: " + nume + ", tel. " + telefon;
    }
}
