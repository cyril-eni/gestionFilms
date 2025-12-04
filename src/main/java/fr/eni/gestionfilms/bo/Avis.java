package fr.eni.gestionfilms.bo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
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
    @Min(0) @Max(value = 5, message = "la note maximale est 5")
    Integer note;
    @Column(length=500) // je veux avoir un varchar(500) en base pour le synopsis (par défaut SQL Server met 255)
    String commentaire;
    LocalDate dateAvis;

    @ManyToOne
    @JsonIgnore // pour éviter le JSON infini lors de l'affichage d'un Avis
    Film film;

    @ManyToOne
    Membre membre;
}