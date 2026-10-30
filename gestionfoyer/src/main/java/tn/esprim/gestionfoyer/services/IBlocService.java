package tn.esprim.gestionfoyer.services;

import tn.esprim.gestionfoyer.entities.Bloc;

import java.util.List;

public interface IBlocService extends IService<Bloc, Long> {
    List<Bloc> retrieveAllBlocs();
    Bloc retrieveBloc(Long blocId);
    Bloc addBloc(Bloc b);
    void removeBloc(Long blocId);
    Bloc modifyBloc(Bloc bloc);
    List<Bloc> findByNomBloc(String nomBloc);
}
