package fr.eni.gestionfilms.service.impl;


import fr.eni.gestionfilms.bo.Film;
import fr.eni.gestionfilms.service.FilmService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation "bouchon" du  ServiceFilmService en attendant d'avoir la base de donnée (on gère la liste de tâches en mémoire)
 */
@Profile("dev")
@Service
public class FilmServiceDevImpl implements FilmService {
    // Dans cette implémentation c'est dans cette liste qu'on gère nos tâches
    List<Film> listeFilm = new ArrayList<>();

    public FilmServiceDevImpl() {
        listeFilm.add(new Film(1L, "faire les courses"));
        listeFilm.add(new Film(2L, "suivre cours ENI"));
    }

    @Override
    public List<Film> listFilms() {
        return listeFilm;
    }

    @Override
    public List<Film> searchFilms(String search) {
        List<Film> listeFiltree = new ArrayList<>();
        for (Film film : listeFilm)
        {
            if (film.getName().contains(search)) {
                listeFiltree.add(film);
            }
        }
        return listeFiltree;
    }

    @Override
    public Film addFilm(Film film) {

        if (listeFilm.isEmpty()){
            // je définit l'id de ma tâche à 1
            film.setId(1L);
        }
        else{
            // je définit l'id de ma tâche comme celui de ma dernière tâche + 1
            int lastIndex = listeFilm.size() -1;
            film.setId(listeFilm.get(lastIndex).getId() + 1);
        }

        listeFilm.add(film);
        return film;
    }

    @Override
    public void saveFilm(Film film) {
        for (int i = 0; i < listeFilm.size(); i++) {
            if (listeFilm.get(i).getId().equals(film.getId())) {
                listeFilm.set(i, film);
            }
        }
    }

    @Override
    public void deleteFilm(Long id) {
        for (int i = 0; i < listeFilm.size(); i++) {
            if (listeFilm.get(i).getId().equals(id)) {
                listeFilm.remove(i);
            }
        }
    }
}