package fr.eni.gestionfilms.repository;

import fr.eni.gestionfilms.bo.Avis;
import fr.eni.gestionfilms.bo.Film;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvisRepository extends JpaRepository<Avis,Long> {
    List<Avis> findAllByFilmIdAndCommentaireContains(Long idFilm, String search);

    List<Avis> findAllByFilmId(Long idFilm);
}
