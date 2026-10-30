package tn.esprim.gestionfoyer.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.TypeChambre;
import tn.esprim.gestionfoyer.repositories.ChambreRepository;
import tn.esprim.gestionfoyer.services.IChambreService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ChambreServiceImpl implements IChambreService {
    private final ChambreRepository chambreRepository;

    public ChambreServiceImpl(ChambreRepository chambreRepository) {
        this.chambreRepository = chambreRepository;
    }

    @Override
    public List<Chambre> getAll() {
        return chambreRepository.findAll();
    }

    @Override
    public Optional<Chambre> getById(Long id) {
        return chambreRepository.findById(id);
    }

    @Override
    public Chambre add(Chambre entity) {
        return chambreRepository.save(entity);
    }

    @Override
    public Chambre update(Chambre entity) {
        return chambreRepository.save(entity);
    }

    @Override
    public void delete(Long id) {
        chambreRepository.deleteById(id);
    }

    @Override
    public List<Chambre> findByTypeC(TypeChambre typeC) {
        return chambreRepository.findByTypeC(typeC);
    }

    @Override
    public List<Chambre> retrieveAllChambres() {
        return getAll();
    }

    @Override
    public Chambre retrieveChambre(Long chambreId) {
        return getById(chambreId).orElse(null);
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return add(c);
    }

    @Override
    public void removeChambre(Long chambreId) {
        delete(chambreId);
    }

    @Override
    public Chambre modifyChambre(Chambre chambre) {
        return update(chambre);
    }
}