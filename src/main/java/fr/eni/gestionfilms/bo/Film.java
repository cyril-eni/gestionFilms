package fr.eni.gestionfilms.bo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String titre;
    String genre;
    Integer duree;
    LocalDate dateSortie;
    @Column(length=500)
    String synopsis;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "film_id")
    List<Avis> avis = new ArrayList<>();
}