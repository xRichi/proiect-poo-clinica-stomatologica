package org.oop.app;

import java.util.List;

public interface IRepositoryProgramari {
    void add(Programare programare);
    void remove(Programare programare);
    Programare getProgramareDupaId(Integer id);
    List<Programare> getAll();
    List<Programare> getProgramariMedic(Medic medic);
    Long getNumarProgramari();
}
