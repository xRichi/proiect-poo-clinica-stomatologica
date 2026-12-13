package org.oop.app;

import lombok.*;

@Getter @Setter @ToString(callSuper = true)
@NoArgsConstructor
public class PacientAdult extends Pacient {
    private String cnp;

    public PacientAdult(Integer idPacient, String nume, String telefon, Integer varsta, String cnp) {
        super(idPacient, nume, telefon, varsta);
        this.cnp = cnp;
    }

    @Override
    public String getDateFacturare() {
        return "Pacient: " + getNume() + ", CNP " + cnp + ", tel. " + getTelefon();
    }
}
