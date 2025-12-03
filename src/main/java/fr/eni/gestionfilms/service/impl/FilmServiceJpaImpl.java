package fr.eni.gestionfilms.service.impl;


import fr.eni.gestionfilms.bo.Avis;
import fr.eni.gestionfilms.bo.Film;
import fr.eni.gestionfilms.repository.AvisRepository;
import fr.eni.gestionfilms.repository.FilmRepository;
import fr.eni.gestionfilms.service.FilmService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation "bouchon" du  ServiceFilmService en attendant d'avoir la base de donnée (on gère la liste de tâches en mémoire)
 */
@Profile("prod")
@AllArgsConstructor
@Service
public class FilmServiceJpaImpl implements FilmService {
    private FilmRepository filmRepository;

    @Override
    public List<Film> listFilms() {
        return filmRepository.findAll();
    }

    @Override
    public List<Film> searchFilms(String search) {
        //return filmRepository.findByTitreContainsIgnoreCase(search);
        return filmRepository.search(search);
    }

    @Override
    public Film addFilm(Film film) {
        filmRepository.save(film);
        return film;
    }

    @Override
    public void saveFilm(Film film) {
        filmRepository.save(film);
    }

    @Override
    public void deleteFilm(Long id) {
        filmRepository.deleteById(id);
    }
}