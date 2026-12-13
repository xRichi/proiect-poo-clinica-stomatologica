package org.oop.app;

import java.util.List;

public interface IRepositoryPacienti {
    void add(Pacient pacient);
    void remove(Pacient pacient);
    Pacient getPacientDupaId(Integer id);
    List<Pacient> getAll();
    List<PacientMinor> getPacientiMinori();
    Long getNumarPacienti();
}
