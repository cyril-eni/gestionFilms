package fr.eni.gestionfilms.security;

import fr.eni.gestionfilms.bo.Membre;
import fr.eni.gestionfilms.service.MembreService;
import lombok.AllArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

/**
 * Composant qui sert à lancer un script pour créer le prmeier utilisateur "admin" de ma base de données
 */
@Component
public class AdminCreation implements CommandLineRunner {
    @Value("${security.admin.username}")
    private String username;
    @Value("${security.admin.password}")
    private String password;

    @Autowired
    private MembreService membreService;


    @Override
    public void run(String... args) throws Exception {
        // si jamais pas de membre en base de donnée, on ajoute un utilisateur admin (afin de pouvoir créer d'autres utilisateurs via l'API)
        if (membreService.listMembre().isEmpty()){
            Membre admin = new Membre(username, password);
            membreService.saveMembre(admin);
            System.out.println("Pas encore de membre, création de l'admin : " + admin);
        }
    }
}
