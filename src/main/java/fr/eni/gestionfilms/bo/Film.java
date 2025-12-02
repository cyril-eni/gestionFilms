package fr.eni.gestionfilms.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Film {
    Long id;
    String titre;
    String genre;
    Integer duree;
    LocalDate dateSortie;
    String synopsis;
}