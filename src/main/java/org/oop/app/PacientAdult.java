package org.oop.app;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter @Setter @ToString(callSuper = true)
@NoArgsConstructor
public class PacientAdult extends Pacient {
    @Pattern(regexp = "\\d{13}", message = "CNP-ul trebuie sa fie format din 13 cifre!")
    private String cnp;

    public PacientAdult(Integer idPacient, String nume, String telefon, Integer varsta, String cnp) {
        super(idPacient, nume, telefon, varsta);
        this.cnp = cnp;
    }

    @Override
    public String getDateFacturare() {
        return "Pacient: " + getNume() + ", CNP " + cnp + ", tel. " + getTelefon();
    }

    @AssertTrue(message = "Pacientul adult trebuie sa aiba cel putin 18 ani!")
    public boolean isVarstaAdulta() {
        return getVarsta() != null && getVarsta() >= 18;
    }
}
