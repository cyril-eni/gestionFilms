package fr.eni.gestionfilms.repository;

import fr.eni.gestionfilms.bo.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface FilmRepository extends JpaRepository<Film,Long> {

    /**
     * JPA Query Methods
     * EN utilisant la nomenclacture findByAttributmethodXXXXXX
     * On peut avoir à disposition des méthodes qui effectuent des recherches filtrées par attributs
     * Possibilité de combiner des critères de recherches (And/Or/etc...)
     *
      */
    // recherche parmis le titre d'un film
    List<Film> findByTitreContainsIgnoreCase(String titre);

    // recherche de duree entre 2 valeurs
    List<Film> findByDureeBetween(Integer duree1, Integer duree2);

    // recherche entre 2 dates de sortie
    List<Film> findByDateSortieBetween(LocalDate date1, LocalDate date2);

    // recherche entre 2 durées et un avis qui contient le terme de recherche
    List<Film> findByDureeBetweenAndAvisCommentaireContaining(Integer dureeAfter, Integer dureeBefore, String avisCommentaire);


    /**
     * Named @Query
     * Permet de faire du JPQL
     * Ressemble à SQL avec les noms des classes + jointures différentes  (left join f.avis a)
     */
    // recherche d'un terme de recherche dans le titre ou dans le synopsis ou dans les commentaires des avis
    @Query("select f from Film f left join f.avis a " +
            "where f.titre like %:search% " +
            "or f.synopsis like %:search% " +
            "or a.commentaire like %:search% ")
    List<Film> search(String search);
}
