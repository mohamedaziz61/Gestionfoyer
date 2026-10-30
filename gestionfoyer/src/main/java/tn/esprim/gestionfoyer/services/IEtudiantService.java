package tn.esprim.gestionfoyer.services;

import tn.esprim.gestionfoyer.entities.Etudiant;

import java.util.List;

public interface IEtudiantService extends IService<Etudiant, Integer> {
    List<Etudiant> retrieveAllEtudiants();
    Etudiant retrieveEtudiant(Integer etudiantId);
    Etudiant addEtudiant(Etudiant e);
    void removeEtudiant(Integer etudiantId);
    Etudiant modifyEtudiant(Etudiant etudiant);
    List<Etudiant> findByCin(long cin);
}
