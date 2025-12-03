package fr.eni.gestionfilms.service;

import fr.eni.gestionfilms.bo.Avis;
import fr.eni.gestionfilms.bo.Film;

import java.util.List;

public interface AvisService {
    List<Avis> listAvis(Long idFilm);
    List<Avis> searchAvis(Long idFilm, String search);
    Avis addAvis(Long idFilm, Avis avis);
    void saveAvis(Avis avis);
    void deleteAvis(Long id);
}