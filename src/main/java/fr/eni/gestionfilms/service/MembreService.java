package fr.eni.gestionfilms.service;

import fr.eni.gestionfilms.bo.Membre;

import java.util.List;

public interface MembreService {
    List<Membre> listMembre();
    Membre saveMembre(Membre membre);
    void deleteMembre(Long id);
}