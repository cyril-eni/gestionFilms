package fr.eni.gestionfilms.service;

import fr.eni.gestionfilms.bo.Avis;

import java.util.List;

public interface AvisService {
    List<Avis> listAvis(Long idFilm);
    List<Avis> searchAvis(Long idFilm, String search);
    Avis saveAvis(Long idFilm, Avis avis);
    void deleteAvis(Long id);
}