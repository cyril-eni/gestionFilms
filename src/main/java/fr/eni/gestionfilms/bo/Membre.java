package fr.eni.gestionfilms.bo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Membre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    private String nom;
    private String prenom;
    private String username;
    @JsonIgnore // je ne veux pas que le mot de passe s'affiche dans le JSON
    private String password;
    private boolean admin;

    public Membre(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
