package tn.esprim.gestionfoyer.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.Bloc;
import tn.esprim.gestionfoyer.repositories.BlocRepository;
import tn.esprim.gestionfoyer.services.IBlocService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BlocServiceImpl implements IBlocService {
    private final BlocRepository blocRepository;

    public BlocServiceImpl(BlocRepository blocRepository) {
        this.blocRepository = blocRepository;
    }

    @Override
    public List<Bloc> getAll() {
        return blocRepository.findAll();
    }

    @Override
    public Optional<Bloc> getById(Long id) {
        return blocRepository.findById(id);
    }

    @Override
    public Bloc add(Bloc entity) {
        return blocRepository.save(entity);
    }

    @Override
    public Bloc update(Bloc entity) {
        return blocRepository.save(entity);
    }

    @Override
    public void delete(Long id) {
        blocRepository.deleteById(id);
    }

    @Override
    public List<Bloc> findByNomBloc(String nomBloc) {
        return blocRepository.findByNomBloc(nomBloc);
    }

    @Override
    public List<Bloc> retrieveAllBlocs() {
        return getAll();
    }

    @Override
    public Bloc retrieveBloc(Long blocId) {
        return getById(blocId).orElse(null);
    }

    @Override
    public Bloc addBloc(Bloc b) {
        return add(b);
    }

    @Override
    public void removeBloc(Long blocId) {
        delete(blocId);
    }

    @Override
    public Bloc modifyBloc(Bloc bloc) {
        return update(bloc);
    }
}
