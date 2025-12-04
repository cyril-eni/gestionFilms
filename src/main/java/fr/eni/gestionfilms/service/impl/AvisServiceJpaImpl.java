package fr.eni.gestionfilms.service.impl;


import fr.eni.gestionfilms.bo.Avis;
import fr.eni.gestionfilms.bo.Film;
import fr.eni.gestionfilms.repository.AvisRepository;
import fr.eni.gestionfilms.repository.FilmRepository;
import fr.eni.gestionfilms.security.UtilisateurSpringSecurity;
import fr.eni.gestionfilms.service.AvisService;
import fr.eni.gestionfilms.service.FilmService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Implémentation "bouchon" du  ServiceFilmService en attendant d'avoir la base de donnée (on gère la liste de tâches en mémoire)
 */
@Profile("prod")
@AllArgsConstructor
@Service
public class AvisServiceJpaImpl implements AvisService {
    private FilmRepository filmRepository;
    private AvisRepository avisRepository;

    @Override
    public List<Avis> listAvis(Long idFilm) {
        return avisRepository.findAllByFilmId(idFilm);
    }

    @Override
    public List<Avis> searchAvis(Long idFilm, String search) {
        return avisRepository.findAllByFilmIdAndCommentaireContains(idFilm, search);
    }

    @Override
    public Avis saveAvis(Long idFilm, Avis avis) {
        avis.setDateAvis(LocalDate.now());
        Film film = filmRepository.findById(idFilm).orElseThrow();
        avis.setFilm(film);
        avisRepository.save(avis);
        /**
         * On aurait aussi pu écrire :
         * Film film = filmRepository.findById(idFilm).orElseThrow();
         * film.getAvis().add(avis);
         * filmRepository.save(film);
         */
        return avis;
    }

    @Override
    public void deleteAvis(Long id) {
        avisRepository.deleteById(id);
    }
}