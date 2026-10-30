package tn.esprim.gestionfoyer.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.Universite;
import tn.esprim.gestionfoyer.repositories.UniversiteRepository;
import tn.esprim.gestionfoyer.services.IUniversiteService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UniversiteServiceImpl implements IUniversiteService {
    private final UniversiteRepository universiteRepository;

    public UniversiteServiceImpl(UniversiteRepository universiteRepository) {
        this.universiteRepository = universiteRepository;
    }

    @Override
    public List<Universite> getAll() {
        return universiteRepository.findAll();
    }

    @Override
    public Optional<Universite> getById(Long id) {
        return universiteRepository.findById(id);
    }

    @Override
    public Universite add(Universite entity) {
        return universiteRepository.save(entity);
    }

    @Override
    public Universite update(Universite entity) {
        return universiteRepository.save(entity);
    }

    @Override
    public void delete(Long id) {
        universiteRepository.deleteById(id);
    }

    @Override
    public List<Universite> findByNomUniversite(String nomUniversite) {
        return universiteRepository.findByNomUniversite(nomUniversite);
    }

    @Override
    public List<Universite> retrieveAllUniversites() {
        return getAll();
    }

    @Override
    public Universite retrieveUniversite(Long universiteId) {
        return getById(universiteId).orElse(null);
    }

    @Override
    public Universite addUniversite(Universite u) {
        return add(u);
    }

    @Override
    public void removeUniversite(Long universiteId) {
        delete(universiteId);
    }

    @Override
    public Universite modifyUniversite(Universite universite) {
        return update(universite);
    }
}
