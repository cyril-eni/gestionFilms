package fr.eni.gestionfilms.service;

import fr.eni.gestionfilms.bo.Avis;
import fr.eni.gestionfilms.bo.Film;
import jakarta.validation.Valid;

import java.util.List;

public interface FilmService {
    List<Film> listFilms();
    List<Film> searchFilms(String search);
    Film addFilm(Film todo);
    void saveFilm(Film todo);
    void deleteFilm(Long id);
}