package fr.eni.gestionfilms.dto;

import fr.eni.gestionfilms.bo.Film;
import lombok.Data;

/**
 * Design Pattern Dto
 * On utilise une classe de mapping pour recupérer les données en entrée.
 * Ca évite de faire correspondre directement
 * le format d'entrée de nos api avec le format de notre base de donnée
 */
@Data
public class FilmDto {
    // exemple : on peut récupérer l'entité métier avce une méthode getEntity()
    Film getEntity(){
        // TODO : à partir des données d'entrée créer une instance d'entité Métier
        return new Film();
    }
}
