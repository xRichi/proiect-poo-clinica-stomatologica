package org.oop.app;

import lombok.*;

@Getter @Setter @ToString(callSuper = true)
@NoArgsConstructor
public class PacientMinor extends Pacient {
    private String numeTutore;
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
}
