package tn.esprim.gestionfoyer.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.Foyer;
import tn.esprim.gestionfoyer.repositories.FoyerRepository;
import tn.esprim.gestionfoyer.services.IFoyerService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FoyerServiceImpl implements IFoyerService {
    private final FoyerRepository foyerRepository;

    public FoyerServiceImpl(FoyerRepository foyerRepository) {
        this.foyerRepository = foyerRepository;
    }

    @Override
    public List<Foyer> getAll() {
        return foyerRepository.findAll();
    }

    @Override
    public Optional<Foyer> getById(Long id) {
        return foyerRepository.findById(id);
    }

    @Override
    public Foyer add(Foyer entity) {
        return foyerRepository.save(entity);
    }

    @Override
    public Foyer update(Foyer entity) {
        return foyerRepository.save(entity);
    }

    @Override
    public void delete(Long id) {
        foyerRepository.deleteById(id);
    }

    @Override
    public List<Foyer> findByNomFoyer(String nomFoyer) {
        return foyerRepository.findByNomFoyer(nomFoyer);
    }

    @Override
    public List<Foyer> retrieveAllFoyers() {
        return getAll();
    }

    @Override
    public Foyer retrieveFoyer(Long foyerId) {
        return getById(foyerId).orElse(null);
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return add(f);
    }

    @Override
    public void removeFoyer(Long foyerId) {
        delete(foyerId);
    }

    @Override
    public Foyer modifyFoyer(Foyer foyer) {
        return update(foyer);
    }
}
