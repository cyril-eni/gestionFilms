package fr.eni.gestionfilms.repository;

import fr.eni.gestionfilms.bo.Film;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FilmRepository extends JpaRepository<Film,Long> {
    List<Film> findByTitreContainsIgnoreCase(String titre);
}
