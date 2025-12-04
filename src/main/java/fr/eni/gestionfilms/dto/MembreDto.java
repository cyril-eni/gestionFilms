package fr.eni.gestionfilms.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import fr.eni.gestionfilms.bo.Membre;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Classe utilisée pour "mapper" les données de connexion sur /login
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class MembreDto {
    Long id;
    private String nom;
    private String prenom;
    private String username;
    private String password;
    private boolean admin;

    /**
     * Etant donné qu'on ne veux pas afficher le mot de passe dans le JSON
     * On a rajouté un JSONIgnore sur l'attribut password de la classe métier Membre
     * => le problème : le password n'était plus initialisé lors du mapping JSON/Java
     * (JSONIgnore faisait que le Jackson Mapper ignorait cette propriété).
     * Une solution est de crééer une classe spécifique pour le transfer des données (pattern DTO)
     */
    public MembreDto(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public Membre getMembre() {
        Membre membre = new Membre();
        membre.setId(this.id);
        membre.setNom(this.nom);
        membre.setPrenom(this.prenom);
        membre.setUsername(this.username);
        membre.setPassword(this.password);
        membre.setAdmin(this.admin);
        return membre;
    }
}
