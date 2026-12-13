package org.oop.app;

import java.util.List;

public interface IRepositoryTratamente {
    void add(Tratament tratament);
    void remove(Tratament tratament);
    Tratament getTratamentDupaId(Integer id);
    List<Tratament> getAll();
    List<Tratament> getTratamenteSubPret(Double pretMaxim);
}
