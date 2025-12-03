package fr.eni.gestionfilms.bo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Avis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    Integer note;
    @Column(length=500)
    String commentaire;
    LocalDate dateAvis;

    @ManyToOne
    @JsonIgnore // pour éviter le JSON infini lors de l'affichage d'un Avis
    Film film;
}