package org.oop.app;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor @RequiredArgsConstructor
public class Programare {
    @Id @EqualsAndHashCode.Include
    @Positive(message = "Id-ul programarii trebuie sa fie o valoare pozitiva!")
    @NonNull private Integer idProgramare;

    @NotNull(message = "Pacientul trebuie sa fie specificat!")
    @ManyToOne
    @NonNull private Pacient pacient;

    @NotNull(message = "Medicul trebuie sa fie specificat!")
    @ManyToOne
    @NonNull private Medic medic;

    @NotNull(message = "Data programarii trebuie sa fie specificata!")
    @NonNull private LocalDate data;

    @Pattern(regexp = "([01]\\d|2[0-3]):[0-5]\\d", message = "Ora trebuie sa fie in formatul HH:mm!")
    @NonNull private String ora;

    @NotEmpty(message = "Programarea trebuie sa aiba cel putin un tratament!")
    @ManyToMany
    private List<Tratament> tratamente = new ArrayList<>();

    public boolean adaugaTratament(Tratament tratament) {
        if (!tratament.getSpecializare().equals(medic.getSpecializare())) {
            System.out.println(medic.getNume() + " (" + medic.getSpecializare().getDenumire()
                    + ") nu poate efectua: " + tratament.getDenumire());
            return false;
        }
        if (tratamente.contains(tratament)) {
            System.out.println(tratament.getDenumire() + " este deja adaugat la programarea #" + idProgramare);
            return false;
        }
        tratamente.add(tratament);
        return true;
    }

    public Double getTarifConsultatie() {
        return medic.getSpecializare().getTarifConsultatie();
    }

    public Double getValoareTratamente() {
        Double total = 0.0;
        for (Tratament tratament : tratamente)
            total += tratament.getPret();
        return total;
    }

    public Double getValoareTotala() {
        return getTarifConsultatie() + getValoareTratamente();
    }

    public String getDetalii() {
        String text = "Programarea #" + idProgramare + " din " + data + " ora " + ora + " - "
                + pacient.getNume() + " la " + medic.getNume() + " (" + medic.getSpecializare().getDenumire() + ")\n";
        text += String.format("   Consultatie = %.2f lei%n", getTarifConsultatie());
        for (Tratament tratament : tratamente)
            text += String.format("   %s = %.2f lei%n", tratament.getDenumire(), tratament.getPret());
        text += String.format("   TOTAL: %.2f lei", getValoareTotala());
        return text;
    }
}
