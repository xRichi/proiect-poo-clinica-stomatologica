package org.oop.app;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor @RequiredArgsConstructor
public class Factura {
    @NotBlank(message = "Seria facturii trebuie sa fie specificata!")
    @NonNull private String serie;

    @Id @EqualsAndHashCode.Include
    @Positive(message = "Numarul facturii trebuie sa fie o valoare pozitiva!")
    @NonNull private Integer numar;

    @NotNull(message = "Programarea facturata trebuie sa fie specificata!")
    @OneToOne
    @NonNull private Programare programare;
    private boolean achitata = false;

    public Double getTotal() {
        return programare.getValoareTotala();
    }

    public void achita() {
        achitata = true;
    }

    public String getDetalii() {
        return String.format("Factura %s %d - %s | total: %.2f lei | %s | scutit TVA",
                serie, numar, programare.getPacient().getDateFacturare(),
                getTotal(), achitata ? "achitata" : "neachitata");
    }
}
