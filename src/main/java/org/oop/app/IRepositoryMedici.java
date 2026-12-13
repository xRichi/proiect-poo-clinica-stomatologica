package org.oop.app;

import java.util.List;

public interface IRepositoryMedici {
    void add(Medic medic);
    void remove(Medic medic);
    Medic getMedicDupaId(Integer id);
    List<Medic> getAll();
    List<Medic> getMediciDupaSpecializare(Specializare specializare);
}
