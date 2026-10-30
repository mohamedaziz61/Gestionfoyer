package tn.esprim.gestionfoyer.services;

import java.util.List;
import java.util.Optional;

public interface IService<T, ID> {
    List<T> getAll();
    Optional<T> getById(ID id);
    T add(T entity);
    T update(T entity);
    void delete(ID id);
}
