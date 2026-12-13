package org.oop.app;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter @Setter @ToString(callSuper = true)
@NoArgsConstructor
public class PacientMinor extends Pacient {
    @NotBlank(message = "Numele reprezentantului legal trebuie sa fie specificat!")
    private String numeTutore;

    @Pattern(regexp = "07\\d{8}", message = "Telefonul reprezentantului legal trebuie sa aiba 10 cifre si sa inceapa cu 07!")
    private String telefonTutore;

    public PacientMinor(Integer idPacient, String nume, String telefon, Integer varsta,
                        String numeTutore, String telefonTutore) {
        super(idPacient, nume, telefon, varsta);
        this.numeTutore = numeTutore;
        this.telefonTutore = telefonTutore;
    }

    @Override
    public String getDateFacturare() {
        return "Pacient minor: " + getNume() + " (" + getVarsta() + " ani), reprezentant legal: "
                + numeTutore + ", tel. " + telefonTutore;
    }

    @AssertTrue(message = "Pacientul minor trebuie sa aiba sub 18 ani!")
    public boolean isVarstaMinora() {
        return getVarsta() != null && getVarsta() < 18;
    }
}
