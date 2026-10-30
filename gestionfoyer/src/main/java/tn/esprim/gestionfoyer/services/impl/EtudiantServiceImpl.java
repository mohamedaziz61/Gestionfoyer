package tn.esprim.gestionfoyer.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.Etudiant;
import tn.esprim.gestionfoyer.repositories.EtudiantRepository;
import tn.esprim.gestionfoyer.services.IEtudiantService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EtudiantServiceImpl implements IEtudiantService {
    private final EtudiantRepository etudiantRepository;

    public EtudiantServiceImpl(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    @Override
    public List<Etudiant> getAll() {
        return etudiantRepository.findAll();
    }

    @Override
    public Optional<Etudiant> getById(Integer id) {
        return etudiantRepository.findById(id);
    }

    @Override
    public Etudiant add(Etudiant entity) {
        return etudiantRepository.save(entity);
    }

    @Override
    public Etudiant update(Etudiant entity) {
        return etudiantRepository.save(entity);
    }

    @Override
    public void delete(Integer id) {
        etudiantRepository.deleteById(id);
    }

    @Override
    public List<Etudiant> findByCin(long cin) {
        return etudiantRepository.findByCin(cin);
    }

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return getAll();
    }

    @Override
    public Etudiant retrieveEtudiant(Integer etudiantId) {
        return getById(etudiantId).orElse(null);
    }

    @Override
    public Etudiant addEtudiant(Etudiant e) {
        return add(e);
    }

    @Override
    public void removeEtudiant(Integer etudiantId) {
        delete(etudiantId);
    }

    @Override
    public Etudiant modifyEtudiant(Etudiant etudiant) {
        return update(etudiant);
    }
}
