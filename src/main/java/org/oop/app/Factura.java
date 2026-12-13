package org.oop.app;

import lombok.*;

@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor @RequiredArgsConstructor
public class Factura {
    @EqualsAndHashCode.Include
    @NonNull private String serie;
    @EqualsAndHashCode.Include
    @NonNull private Integer numar;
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
